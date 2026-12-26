# Lead handoff: Math Hyperdrive v0.1.4 (2026-12-25)

## Read first
- `astro-math-s2.md` (next work; "Chosen scope" and the owner approval note win), `astro-math-signing.md`.
- Report to Skippy only. The repo is public: repo-local git email is the GitHub no-reply.

## State
- **v0.1.4 is published and verified** from the download: checksum OK, APK v3 signature by the release key, lineage debug key then release key, `com.dirtyredz.astromath.debug`, code 5, minSdk 28 (Android 9+).
  https://github.com/dirtyredz/astro-math/releases/download/v0.1.4/math-hyperdrive.apk
- It adds local pilots (S2-P) and installs over 0.1.3. The independent validator passed the upgrade on ANU phone and board emulators.
- Skippy owns the owner install entry `astro-math-install-0-1-4` (open). The owner's device upgrade check (scores and cadet survive) is still pending.
- **Owner approved:** S2-P screens; streaks, assists and boss after the five games; six shields on 12-question missions; 1 point per score point, glasses 60, piercings 80, hat 100, companions 140 to 240; both animation mockups.

## Unpushed: local `main`, review pending
- `main` is ahead of `origin/main` (at `295db9d`, the v0.1.4 tag):
  - Animations, merge `44541f3` (branch head `b62df06`): ANU `fastCheck` passed on `b62df06`. `androidDebug` not run.
  - Debug keystore removal, merge `5fff8c6` (commit `dace9a9`): Node gate and `owner-run.test.ps1` passed. **No ANU run.**
  - This handoff.
- Next: ANU `fastCheck` + `androidDebug` on `main`, then the structure review (standing go-ahead from the lead brief; a third round goes to Skippy), then push. Gate: 21 code files, nothing claimed.
- The animations carry `Validation: none` (the owner's playtest is the check). dk-a714e477 stays open until then.
- After the keystore removal, an existing `.dev` test install must be uninstalled before a new debug build installs. The lineage can no longer be regenerated without the old key from git history.

## Next work
- Release the animations (bump version, tag `vX.Y.Z`, Skippy signs), then **S2-S companion shop** (mockups first, `decide visual`).

## Open Docket items
- dk-9425576c main ticket (later S2 slices; keep open). dk-18199fe3 signing: done in substance, close after the owner's upgrade check.
- dk-a714e477 animations. dk-a8b3df86 S2-P review notes (includes `PlayerStore` placement).
- dk-2dde3ea1, dk-55a7241f (S3 frame rate), dk-52f7b516, dk-bf154ca2, dk-7b293182, dk-fda71973, dk-f43ceb8d.
- dk-86b5d952 is referenced by the action plan and shares a rank with dk-55a7241f (old `dk check` warning).
- Outside this repo: dk-95d11d28 (astro-math signing still prompts the owner), mcp-servers dk-67a1bb83 (closes after first signing; told Skippy).

## Branches and worktrees
- Landed on `main` and deleted: `work/dk-18199fe3/s1`, `work/dk-18199fe3/skeystore`, `work/dk-9425576c/{smock,smotion,splayers}`, `work/dk-a714e477/sanim`.
- No open branches, no registered worktrees, nothing in flight, no running jobs.
- `~/projects/.worktrees/astro-math/validation-9ddceb7/` is not a worktree: validator evidence, safe to delete once v0.1.4 is accepted. ANU scratch: `G:\astro-math-validate\`.

## Signing recipe
- Bump `src/android/app/version.properties`, review, push `main`, push tag `vX.Y.Z`, wait for the green "Android release" run (draft with unsigned APK).
- Skippy runs `sign_android_release_profile` with `profile=astro-math`, `tag`, `runId`. The owner currently has to approve a Command Deck prompt within 10 minutes (dk-95d11d28).
- Pin `656fc72a0d5e15276c514fb986519ce691ee3d64aa2c2bc23ff6365a3a45e0e9`; 1Password vault `Agents` holds the key and password items.
- Verify the download: `SHA256SUMS`, `apksigner verify --print-certs --min-sdk-version 28`, `apksigner lineage` (build-tools 35.0.0 on Valhalla).

## ANU runner
- `anu-astro-math`, label `astro-math-ci`, account `am-ci`, root `G:\astro-math-runner`, service `actions.runner.dirtyredz-astro-math.anu-astro-math`. Online.
- Re-run setup (the ssh default shell is PowerShell; copy `scripts/ci-runner/*.ps1` to `stage\` first): the command in `setup-runner.ps1`'s header.
- Fork-PR workflow approval is set to `all_external_contributors`; keep it.
- Emulator upgrade tests: no anu-mcp command. The validator drives AVDs over ssh (recipe in its `commands.txt`); check no other emulator is running and ask the Star Sling lead.

## Misc
- LAN gallery http://192.168.1.33:8765/ (node `.tmp/mockup-server.cjs`, serves `main` docs/mockups, exits 48h after start).
- Owner-facing mockups now go to dirtyredz.com/review (`scripts/review/publish.ps1 -Project astro-math` in the dirtyredz.com repo); animated pages need the LAN link too.
