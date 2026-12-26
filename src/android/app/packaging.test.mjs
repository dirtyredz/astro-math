import assert from "node:assert/strict";
import { readFileSync } from "node:fs";
import test from "node:test";

const app = (name) => readFileSync(new URL(name, import.meta.url));
const gradle = app("build.gradle.kts").toString();

test("release updates advance beyond 0.1.6", () => {
  const version = app("version.properties").toString();
  const code = Number(/^versionCode=(\d+)$/m.exec(version)?.[1]);
  assert.ok(
    Number.isSafeInteger(code) && code > 8,
    "versionCode must exceed 8",
  );
  assert.match(
    gradle,
    /versionCode = appVersion\.getProperty\("versionCode"\)\.toInt\(\)/,
  );
});

test("Locker displays the version from the installed package", () => {
  assert.match(
    gradle,
    /versionName = appVersion\.getProperty\("versionName"\)/,
  );
  const locker = app(
    "src/main/kotlin/com/dirtyredz/astromath/players/Locker.kt",
  ).toString();
  assert.match(
    locker,
    /getPackageInfo\(context\.packageName, 0\)\.versionName/,
  );
  assert.match(locker, /label\("v\$version"/);
});

test("API 28 releases keep the published package and debug installs separately", () => {
  assert.match(gradle, /^\s*minSdk = 28\s*$/m);
  const base = /applicationId = "([^"]+)"/.exec(gradle)[1];
  for (const [variant, expected] of [
    ["release", "com.dirtyredz.astromath.debug"],
    ["debug", "com.dirtyredz.astromath.dev"],
  ]) {
    const block = new RegExp(variant + "\\s*\\{([^}]*)\\}").exec(gradle)[1];
    const suffix = /applicationIdSuffix = "([^"]+)"/.exec(block)[1];
    assert.equal(base + suffix, expected);
  }
});

test("no build type configures a committed signer", () => {
  assert.doesNotMatch(gradle, /signingConfig|storeFile/);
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
