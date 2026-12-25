import assert from "node:assert/strict";
import { createHash } from "node:crypto";
import { readFileSync } from "node:fs";
import test from "node:test";

const app = (name) => readFileSync(new URL(name, import.meta.url));
const gradle = app("build.gradle.kts").toString();

test("debug updates advance beyond 0.1.1-s1", () => {
  const version = app("version.properties").toString();
  const code = Number(/^versionCode=(\d+)$/m.exec(version)?.[1]);
  assert.ok(
    Number.isSafeInteger(code) && code > 2,
    "versionCode must exceed 2",
  );
  assert.match(
    gradle,
    /versionCode = appVersion\.getProperty\("versionCode"\)\.toInt\(\)/,
  );
});

test("debug builds use the shared project signer", () => {
  const signing =
    /signingConfigs\s*\{\s*getByName\("debug"\)\s*\{([^}]*)\}/.exec(gradle);
  assert.ok(signing, "missing debug signing configuration");
  assert.match(
    signing[1],
    /^\s*storeFile = file\("project-debug\.keystore"\)\s*$/m,
  );
  assert.match(
    gradle,
    /buildTypes\s*\{\s*debug\s*\{[^}]*signingConfig = signingConfigs\.getByName\("debug"\)/,
  );
  assert.equal(
    createHash("sha256").update(app("project-debug.keystore")).digest("hex"),
    "e71713c05e9b7d1229eefc8a6ddb8398848b3ef815f13442cb6fc7a632f2c82a",
  );
});
