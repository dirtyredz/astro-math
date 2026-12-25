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

test("both launcher entries use the adaptive icon", () => {
  const manifest = app("src/main/AndroidManifest.xml").toString();
  assert.ok(
    manifest.includes('android:icon="@mipmap/ic_launcher"'),
    "missing icon",
  );
  assert.ok(
    manifest.includes('android:roundIcon="@mipmap/ic_launcher"'),
    "missing round icon",
  );
  const icon = app("src/main/res/mipmap-anydpi/ic_launcher.xml").toString();
  for (const layer of ["background", "foreground", "monochrome"]) {
    assert.ok(
      icon.includes(`<${layer} android:drawable="@drawable/launcher_${layer}"`),
    );
    assert.match(
      app(`src/main/res/drawable/launcher_${layer}.xml`).toString(),
      /<vector /,
    );
  }
});
