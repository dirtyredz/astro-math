import { spawnSync } from "node:child_process";
import { mkdirSync, mkdtempSync, readFileSync, writeFileSync } from "node:fs";
import { join } from "node:path";
import { isDeepStrictEqual } from "node:util";
import { repo, unsigned, signed, sha256, provenance } from "./contract.mjs";
import { checkDraftAssets, outputs, replaceAssets } from "./draft-assets.mjs";

function requireRelease(valid, message) {
  if (!valid) throw new Error(message);
}
const json = (file) =>
  JSON.parse(readFileSync(file, "utf8").replace(/^\uFEFF/, ""));
const pin = json(
  "src/android/releases/signing-certificate.json",
).certificateSha256;
requireRelease(
  /^[a-f0-9]{64}$/.test(pin) && !/^0+$/.test(pin),
  "Provision the signing certificate first",
);
const [tag, runId] = process.argv.slice(2);
requireRelease(
  /^v\d+\.\d+\.\d+$/.test(tag) && /^\d+$/.test(runId),
  "Expected tag and run ID",
);
const {
  ASTRO_MATH_KEY_FILE: key,
  ASTRO_MATH_SIGN_PASSWORD: password,
  ...env
} = process.env;
requireRelease(
  key && password && env.ANDROID_HOME,
  "Missing vault signing context or Android SDK",
);
const tools = join(env.ANDROID_HOME, "build-tools/35.0.0");
const signer = join(tools, "lib/apksigner.jar");
function execute(command, args, signing = false) {
  return spawnSync(command, args, {
    encoding: "utf8",
    windowsHide: true,
    env: signing ? { ...env, ASTRO_MATH_SIGN_PASSWORD: password } : env,
  });
}
function run(command, args, signing = false) {
  const result = execute(command, args, signing);
  requireRelease(result.status === 0, command + " failed during " + args[0]);
  return result.stdout.trim();
}
const gh = (...args) => run("gh", args);
const api = (path) => JSON.parse(gh("api", "repos/" + repo + path));
const release = (...args) => gh("release", ...args, "-R", repo);
const draft = () =>
  JSON.parse(
    release("view", tag, "--json", "databaseId,isDraft,tagName,assets"),
  );
const assetNames = (value) => value.assets.map((a) => a.name).sort();
function checkDraft(value, names) {
  requireRelease(
    value.isDraft &&
      value.tagName === tag &&
      isDeepStrictEqual(assetNames(value), [...names].sort()),
    "Unexpected draft or assets",
  );
}
function identity(file) {
  const output = run(join(tools, "aapt"), ["dump", "badging", file]);
  const match =
    /^package: name='com\.dirtyredz\.astromath\.debug' versionCode='(\d+)' versionName='([^']+)'/m.exec(
      output,
    );
  requireRelease(match, "Unexpected package");
  return { code: Number(match[1]), name: match[2] };
}
function verified(file) {
  const output = run("java", ["-jar", signer, "verify", "--print-certs", file]);
  const hashes = [
    ...output.matchAll(/Signer #\d+ certificate SHA-256 digest: ([a-f0-9]+)/gi),
  ];
  requireRelease(
    hashes.length === 1 && hashes[0][1].toLowerCase() === pin,
    "Signer mismatch",
  );
  return identity(file);
}

const commit = run("git", ["rev-parse", "HEAD"]);
requireRelease(!run("git", ["status", "--porcelain"]), "Dirty checkout");
function checkSource() {
  requireRelease(
    api("/commits/" + tag).sha === commit &&
      ["ahead", "identical"].includes(
        api("/compare/" + commit + "...main").status,
      ),
    "Main ancestry required",
  );
  const runInfo = api("/actions/runs/" + runId);
  requireRelease(
    runInfo.status === "completed" &&
      runInfo.conclusion === "success" &&
      runInfo.path === ".github/workflows/android-release.yml" &&
      runInfo.event === "push" &&
      runInfo.head_repository.full_name === repo &&
      runInfo.head_branch === tag &&
      runInfo.head_sha === commit &&
      String(runInfo.id) === runId,
    "Release workflow mismatch",
  );
  return String(runInfo.run_attempt);
}
const attempt = checkSource();
const original = draft();
const names = assetNames(original);
checkDraft(original, names);
mkdirSync(".tmp", { recursive: true });
const work = mkdtempSync(".tmp/release-");
const ci = join(work, "ci");
const staged = join(work, "draft");
const checked = join(work, "checked");
for (const path of [ci, staged, checked]) mkdirSync(path);
gh(
  "run",
  "download",
  runId,
  "-R",
  repo,
  "-n",
  `unsigned-${tag}-${runId}-${attempt}`,
  "-D",
  ci,
);
release("download", tag, "-D", staged);
const source = join(ci, unsigned);
const value = provenance(source, tag, commit, runId, attempt);
requireRelease(
  isDeepStrictEqual(json(join(ci, "unsigned.json")), value),
  "Draft or CI provenance mismatch",
);
checkDraftAssets(names, staged, ci);
const expected = { code: value.versionCode, name: value.versionName };
requireRelease(
  isDeepStrictEqual(identity(source), expected),
  "Unexpected APK version",
);
const unsignedCheck = execute("java", ["-jar", signer, "verify", source]);
requireRelease(
  unsignedCheck.status === 1 &&
    (unsignedCheck.stderr + unsignedCheck.stdout).includes("DOES NOT VERIFY"),
  "Expected unsigned APK",
);

const published = gh(
  "api",
  "--paginate",
  "repos/" + repo + "/releases?per_page=100",
  "--jq",
  ".[] | select(.draft == false) | .tag_name",
);
for (const prior of published ? published.split(/\r?\n/) : []) {
  if (/^v\d+\.\d+\.\d+-s\d+$/.test(prior)) continue;
  requireRelease(/^v\d+\.\d+\.\d+$/.test(prior), "Unexpected previous release");
  const directory = join(work, prior);
  mkdirSync(directory);
  release("download", prior, "-p", signed, "-D", directory);
  const previous = verified(join(directory, signed));
  requireRelease(
    previous.code < expected.code && "v" + previous.name === prior,
    "Increase versionCode",
  );
}

const target = join(work, signed);
const aligned = join(work, "aligned.apk");
run(join(tools, "zipalign"), ["-p", "4", source, aligned]);
run(
  "java",
  [
    "-jar",
    signer,
    "sign",
    "--ks",
    key,
    "--ks-key-alias",
    "astro-math",
    "--ks-pass",
    "env:ASTRO_MATH_SIGN_PASSWORD",
    "--key-pass",
    "env:ASTRO_MATH_SIGN_PASSWORD",
    "--lineage",
    "src/android/releases/signing.lineage",
    "--rotation-min-sdk-version",
    "28",
    "--v1-signing-enabled",
    "false",
    "--v2-signing-enabled",
    "false",
    "--v3-signing-enabled",
    "true",
    "--v4-signing-enabled",
    "false",
    "--out",
    target,
    aligned,
  ],
  true,
);
run(join(tools, "zipalign"), ["-c", "-p", "4", target]);
requireRelease(
  isDeepStrictEqual(verified(target), expected),
  "Signed identity changed",
);
const lineage = run("java", [
  "-jar",
  signer,
  "lineage",
  "--in",
  target,
  "--print-certs",
]);
requireRelease(
  lineage
    .toLowerCase()
    .includes(
      "8fa7ea2a18666f3eb362709ac4064a1d2ec79652d1944ad6205a4bc44506a8db",
    ),
  "Missing predecessor certificate",
);
const sums = join(work, "SHA256SUMS");
writeFileSync(sums, sha256(target) + "  " + signed + "\n");
const current = draft();
checkDraft(current, names);
requireRelease(
  original.databaseId &&
    current.databaseId === original.databaseId &&
    checkSource() === attempt,
  "Release changed",
);
replaceAssets({ tag, names, work, staged, checked, release });
const finalDraft = draft();
checkDraft(finalDraft, outputs);
requireRelease(
  finalDraft.databaseId === original.databaseId && checkSource() === attempt,
  "Release changed",
);
release(
  "edit",
  tag,
  "--title",
  "Math Hyperdrive " + tag,
  "--notes",
  "Signed Android APK from " + commit,
  "--draft=false",
  "--latest",
);
console.log("Published verified Math Hyperdrive " + tag);
