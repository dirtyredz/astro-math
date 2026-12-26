## Status

Completed. The published 0.1.2 certificate check, `signing.lineage`, key provisioning and the removal of `project-debug.keystore` are done, and `scripts/owner/provision-signing.ps1` is deleted. Do not repeat those steps below. Release with the "Signing recipe" in [astro-math-handoff-lead-v014.md](astro-math-handoff-lead-v014.md).

## Chosen scope (overrides everything below)

Skippy, owner ruling 2026-11-25: no GitHub-hosted runners; copy star-sling's exact pattern. Trimmed 2026-12-25. Where the body below describes a hosted workflow, `workflow_dispatch`, an ANU-job handoff, `androidRelease`, or "no runner registration", it is stale.

Kept:
- **Identity:** `minSdk 28`; release ID `com.dirtyredz.astromath.debug`; debug builds get a `.dev` suffix; version **0.1.4, code 5** (0.1.3/4 is already published); packaging test asserts floor `> 4`, minSdk and both IDs.
- **Predecessor check:** published 0.1.2 APK's package and certificate match `project-debug.keystore`; a mismatch blocks.
- **Copy star-sling:** `src/android/releases/{contract,stage,draft-assets,publish}.mjs`, placeholder `signing-certificate.json`, `tests/releases/draft-assets.test.mjs`, `package.json`/`knip.json` entries.
- **publish.mjs deltas:** skip legacy tags `^v\d+\.\d+\.\d+-s\d+$`; sign with `--lineage`, `--rotation-min-sdk-version 28`, v3 only (v1/v2/v4 off); one assertion that the signed APK's lineage contains the predecessor certificate hash.
- **Workflow:** star-sling's `android-release.yml`, `push` of `v*` tags only, guarded to `dirtyredz/astro-math`, `runs-on: [self-hosted, windows, astro-math-ci]`; drop star-sling-only env and flags; keep fastCheck, staging, draft, cleanup.
- **Runner scripts:** star-sling's `scripts/ci-runner/{setup-runner,job-started}.ps1` with new account, root, service and label `astro-math-ci`.
- **Provisioning:** star-sling's `scripts/release/provision.ps1` as `scripts/owner/provision-signing.ps1`, plus `apksigner rotate` to `signing.lineage` (flags as in S3.1) before the temporary key is deleted.
- **Docs:** STRUCTURE, GOTCHAS, one DECISIONS entry, short ARCHITECTURE and README notes.
- **After the release key exists** (Skippy, 2026-12-25; follow-up commit): remove the debug keystore from the repo. Skippy accepted the public-debug-key risk (test builds are family-only).

Cut: `androidRelease` and the hosted handoff (ruling); a `contract.test.mjs` star-sling lacks; verified legacy-release inventory (tag skip instead); old-key rejection and second-upgrade tests; CLAUDE.md ANU release-gate paragraph.
Deferred: upgrade test on an API 28 emulator (none exists on ANU); owner-device upgrade is the rollout check. Owner ask 3 (public repo, self-hosted runner) is answered by the ruling: tag-only trigger plus the repo's fork-PR approval setting.

## Owner asks (verbatim)

| # | Owner's words (verbatim, with source) | Slice | Real-data acceptance check | Status |
|---|---|---|---|---|
| 1 | “Copy the sibling pattern in C:/Users/dirty/projects/star-sling (release workflow building an unsigned APK, publish script, vault signing profile used by the sign_android_release_profile tool; see star-sling docs/ARCHITECTURE.md and docs/plans/star-sling-android.md).” — brief | S2–S3 | Publish a real tagged APK through the registered profile and verify its downloaded signature and checksum. | kept |
| 2 | “State every step only the supervisor or owner-tier tooling can do (create keystore in 1Password, register the profile, any CI runner registration) as a separate short list with exact inputs.” — brief | S3 | Provision the identity, register the profile and complete a broker-signed release. | kept |
| 3 | “This repo is PUBLIC: assess whether a self-hosted ANU GitHub runner is safe for it and say what to use instead if not (ANU jobs via anu.commands.json may be enough to build the unsigned APK).” — brief | S2 | Trace the actual release to an ANU job and GitHub-hosted workflow without registering ANU as a runner. | kept |
| 4 | “Move from the committed debug key (published 0.1.2) to the release key with no second uninstall: APK v3 rotation lineage needs API 28+, supervisor accepts raising minSdk 26 to 28; check apksigner lineage details.” — brief | S1, S3 | Upgrade the published 0.1.2 APK in place on API 28 and the owner's devices. Retain the cadet and grade bests. | kept |

## Goal

Deliver a repeatable, vault-signed Math Hyperdrive APK release through ANU and GitHub Releases. Preserve existing 0.1.2 installations and saves through APK Signature Scheme v3 rotation.

Diagnosis: none (planned release infrastructure and signing migration).

## Placement

| Path | Responsibility |
|---|---|
| `src/android/app/build.gradle.kts`, `version.properties`, `packaging.test.mjs` | Package continuity, SDK floor, version advancement and packaging assertions. |
| `anu.commands.json` | Add unsigned release assembly and APK report capture. |
| `.github/workflows/android-release.yml` | GitHub-hosted, tag-specific artifact handoff and draft staging. |
| `src/android/releases/{contract,stage,draft-assets,publish}.mjs` | Adapt Star Sling's shared metadata, staging, recoverable draft replacement and broker-invoked publisher. |
| `src/android/releases/signing-certificate.json`, `signing.lineage` | Public release certificate fingerprint and permanent proof of rotation. |
| `scripts/owner/provision-signing.ps1` | Adapt sibling provisioning to the existing owner-run convention, including one-time lineage creation. |
| `tests/releases/{contract,draft-assets}.test.mjs`, `package.json`, `knip.json` | Release checks, explicit Node test discovery and executable entry points. |
| `STRUCTURE.md`, `CLAUDE.md`, `README.md`, `docs/{ARCHITECTURE,DECISIONS,GOTCHAS}.md` | Layout, operating procedure and migration constraints. |

Keep the sibling's responsibility split. No extraction from gameplay, changes to the script-run template, installer, updater or runner provisioning scripts.

## Sequence

### S1 — essential — Preserve the installation identity

1. Set `minSdk = 28` and retain the Kotlin namespace. Make the release application ID **`com.dirtyredz.astromath.debug`**. Give future debug builds a distinct `.dev` suffix on the existing base ID. Keep the committed keystore restricted to debug builds and one-time rotation.
2. Target `0.1.3`, code `4`, subject to checking the published version inventory. Raise the packaging test floor to `> 3`. Release assembly remains unsigned.
3. Obtain the published 0.1.2 APK and verify its package, code and signing certificate against `project-debug.keystore`. Record the predecessor **certificate** SHA-256. The existing packaging test hashes the keystore file, which is a different value.

Tradeoff: the historical `.debug` identifier becomes permanent for this distribution channel. API 26–27 installations cannot migrate through v3.

### S2 — essential — Build and stage without exposing ANU

**Do not register ANU as a self-hosted GitHub runner.** A public repository exposes persistent runners and their network to untrusted workflow execution. Tag filters alone provide insufficient isolation. [GitHub runner security guidance](https://docs.github.com/en/actions/reference/security/secure-use#hardening-for-self-hosted-runners).

1. Add `androidRelease` using `android36-jdk21`, `:app:assembleRelease` and the release APK report directory. Run against the exact reviewed main commit. Retain existing `fastCheck` and `androidDebug`.
2. Retrieve `app-release-unsigned.apk` through `anu_job` reports. The supervisor creates a draft for the verified main tag containing `math-hyperdrive-unsigned.apk` and dispatches the hosted workflow against that tag with the successful ANU job ID, revision and report SHA-256.
3. Adapt Star Sling's workflow to `workflow_dispatch` on a tag, `ubuntu-latest`, pinned actions and minimum required permissions. Validate repository, `refs/tags/vX.Y.Z`, main ancestry, checkout SHA, version and supplied ANU revision. Download the draft APK and verify its digest. Stage `unsigned.json` alongside it in both the draft and `unsigned-${tag}-${runId}-${attempt}` Actions artifact.
4. Include repository, tag, commit, version name/code, ANU job ID, Actions run ID, attempt and APK SHA-256 in provenance. Fail closed on unexpected draft assets or mismatches.

The hosted job performs no Gradle work and receives no signing credentials. ANU alone cannot satisfy the sibling publisher's Actions run verification. The extra supervisor handoff preserves the repo's ANU-only Android rule. The supervisor must independently match the ANU report before signing because the hosted job cannot authenticate ANU directly.

### S3 — essential — Rotate, sign and publish

1. Provision once using the owner steps below. Generate the lineage with `apksigner rotate --out signing.lineage`, using the committed PKCS12 `androiddebugkey` as `--old-signer` and the new vault identity as `--new-signer`. Set the predecessor's `--set-installed-data true`, `--set-shared-uid false`, `--set-permission false`, `--set-rollback false` and `--set-auth false`. Commit only public signing material. [AOSP rotation options](https://android.googlesource.com/platform/tools/apksig/+/refs/heads/main/src/apksigner/java/com/android/apksigner/help_rotate.txt).
2. Adapt `publish.mjs` to the broker's existing `node src/android/releases/publish.mjs <tag> <runId>` contract, using Node built-ins only. Verify clean tagged checkout, main ancestry, successful matching dispatch workflow, attempt, draft identity, provenance, matching downloaded bytes, unsigned status, package, SDK and increasing version.
3. Inventory existing releases and explicitly grandfather only the verified legacy debug releases through code 3. Star Sling's strict historical filename, tag and signer loop would reject them. Require the permanent release pin and increasing codes for every subsequent release.
4. Zipalign, then sign with the **release key only** and the committed lineage. Require `--rotation-min-sdk-version 28 --v1-signing-enabled false --v2-signing-enabled false --v3-signing-enabled true --v4-signing-enabled false` on every release. The default rotation threshold is API 33, and v1/v2 would require the oldest signer. [Android apksigner reference](https://developer.android.com/tools/apksigner) and [AOSP signing options](https://android.googlesource.com/platform/tools/apksig/+/refs/heads/main/src/apksigner/java/com/android/apksigner/help_sign.txt).
5. Verify alignment, active signer, exact two-certificate lineage, capabilities and package/version. Preserve Star Sling's retry-safe draft replacement, signed download verification and final source/run recheck. Publish only `math-hyperdrive.apk` and `SHA256SUMS`.

**Supervisor / owner-tier steps**

1. **Provision once.** Run `powershell -File scripts/owner/provision-signing.ps1 -Live` after dry-run. Use PKCS12, alias `astro-math`, RSA 4096, 10,000 days, `CN=Math Hyperdrive`, identical randomly generated 32-byte Base64 store/key password. Create Document `Math Hyperdrive signing key` and Password `Math Hyperdrive signing password` in 1Password `Agents`. Refuse existing identities, redact secrets and clean up temporary key material.
2. **Register once.** In `C:/Users/dirty/projects/mcp-servers/onepassword-vault-mcp/config/android-signing-profiles.json`, clone `star-sling` as `astro-math`. Retain `publish-script`, its exact tag pattern and script/certificate paths. Set `githubRepo` to `dirtyredz/astro-math`, branch `main`, `certificateSha256` to the generated lowercase 64-hex pin, references `op://Agents/Math Hyperdrive signing key/file` and `op://Agents/Math Hyperdrive signing password/password`, environment names `ASTRO_MATH_KEY_FILE` and `ASTRO_MATH_SIGN_PASSWORD`. Confirm general service-account read access, update the registry-key assertion in `signing-profiles.test.mjs`, run `node --test` and restart the broker.
3. **GitHub setup.** Enable the hosted workflow, protect reviewed main and release tags, and authorize draft writes. No ANU runner registration.
4. **Each release.** Push reviewed `v0.1.3` initially, complete S2 with the exact ANU evidence, inspect the tagged publisher and successful workflow, then invoke `sign_android_release_profile` with `profile=astro-math`, `tag=v0.1.3`, `runId=<successful numeric GitHub Actions run ID>`. Confirm the downloaded APK before device rollout.

## Tests

- `packaging.test.mjs` — SDK 28, distinct debug/release IDs, code floor, retained debug key and unsigned release configuration.
- `contract.test.mjs` — reject mismatched tag/SHA/job/digest, stale version, wrong package, unauthorized predecessor, wrong active signer and unexpected legacy releases.
- `draft-assets.test.mjs` — port sibling interrupted-upload/deletion retries, altered inputs and unexpected assets.
- Provisioning dry-run must leave the vault and committed signing files unchanged.

## Verification

Run the documented Node 22 fast gate from the repository root:

```powershell
npm ci
npm run lint
npm run format:check
npm run check:unused
npm test
dk check
powershell -File scripts/owner/owner-run.test.ps1
powershell -File scripts/owner/provision-signing.ps1 -DryRun
```

On ANU, `anu_sync` the reviewed revision, await success with `anu_job`, then run `fastCheck`, `androidDebug` and `androidRelease` serially through `anu_run`. Check revision, reports, omissions and actual APK contents. No local Gradle or emulator runs on Valhalla.

For the downloaded signed APK, check `SHA256SUMS`, `apksigner verify --verbose --print-certs --min-sdk-version 28`, and `apksigner lineage --in <apk> --print-certs`. Confirm v3, the pinned current signer and the expected predecessor capabilities.

On ANU API 28 and the owner's phone and board, start with published 0.1.2, save a distinctive cadet and grade best, then perform `adb -s <serial> install -r math-hyperdrive.apk`. Confirm one installation, retained settings and scores, new version and release signer. Verify a subsequent higher-code release upgrades in place and a higher-code old-key-only APK is rejected on an isolated test device.

Validation: none (release tooling).

## Docs

- `STRUCTURE.md` — declare release, workflow and test homes before adding files.
- `CLAUDE.md` — document the serial ANU release gate and owner-run verification.
- `README.md` — document trusted APK download, checksum and supported upgrade path.
- `docs/ARCHITECTURE.md` — describe ANU → hosted staging → vault publisher.
- `docs/DECISIONS.md` — record permanent package identity, API 28 floor and public-runner decision.
- `docs/GOTCHAS.md` — replace the existing instruction to preserve the debug variant's ID with release continuity, lineage retention and public-predecessor warnings.

## Open questions / assumptions

- **Public predecessor risk.** Anyone possessing the committed key can sign an alternative update or competing lineage for an unmigrated 0.1.2 installation. The official release cannot establish exclusive trust retroactively. Use verified distribution and minimize the migration window. Skippy should acknowledge this residual risk before first distribution.
- Android [cautions against rotation on API 31 and earlier](https://source.android.com/docs/security/features/apksigning/v3). Treat successful API 28 and physical-device migration checks as rollout gates.
- Assume `0.1.3`/code 4 is available and the published 0.1.2 certificate matches the committed key. Verify both against real releases before provisioning. A mismatch blocks the proposed migration.
- The MVP's dedicated ANU runner proposal is superseded for this public repository. The sibling's historical plan also differs from its implemented publisher. Follow the checked-in implementation with the adaptations above.

No builds, tests, provisioning or publication were performed during planning.