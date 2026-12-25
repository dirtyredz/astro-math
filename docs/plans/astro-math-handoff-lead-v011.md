# Lead handoff: Math Hyperdrive v0.1.1 (2026-12-25)

## Read first
- `astro-math-action.md`: game design, Chosen scope, owner asks rows 1-23 (playtest changes win).
- `astro-math-mvp.md`: privacy, accounts, shared Star Sling Worker, release (S4 onwards).

## State
- Local `main` holds the app (0.1.1) and mockups. ANU project `astro-math`: `fastCheck`, `androidDebug`. No Gradle on Valhalla; nothing has run on an emulator. The owner playtests on their phone.
- GitHub `dirtyredz/astro-math` is **public**, no license (owner-facing note sent by Skippy). It holds a README and pre-releases only: **source not pushed**.
- Releases: `v0.1.0-s1` (debug APK). `v0.1.1-s1`: see "Running / pending".
- Its `main` has its own two README commits: before the first push, `git merge --allow-unrelated-histories origin/main` and keep the local README, mentioning Releases.

## Source push gate
- Review lenses: only P2s, all fixed or filed. Sign-off round 1 FAIL (Motion switch, validation). Round 2 FAIL: needs Skippy's recorded approval of the revised S1 validation gate (asked 3:21 PM CT). On approval: record it in the plan, `gate-cli.js retake`, one sign-off (`.tmp/signoff-prompt.md`), `clear`, merge origin/main, push.

## Running / pending
- ANU check of `0aeb87b` (0.1.1) by a watcher agent of the old lead; then publish `v0.1.1-s1` pre-release with the debug APK.
- LAN mockup gallery http://192.168.1.33:8765/ (node `.tmp/mockup-server.cjs`, hidden process, exits after 48h). Also serves `/math-hyperdrive.apk` (the old 0.1.0).

## Branches and worktrees (under `~/projects/.worktrees/astro-math/`)
- `s1` = `work/dk-9425576c/ss1`: landed in local main.
- `mockups` = `work/dk-9425576c/smockups`: landed in local main; still the place for new mockup work.

## Docket
- `dk-9425576c` main ticket (open).
- `dk-cbaf81c6` cockpit hands: owner picked **1 Twin handles** (hands.png). Next build after v0.1.1.
- `dk-18199fe3` push source after review, then signed releases (new signing profile, Skippy signs).
- `dk-2dde3ea1` split SpaceArt, group round packages.
- `dk-fda71973` asteroid dodge as a later mode with tutorial.
- `dk-55a7241f` Canvas frame-rate measurement (S3).
- `dk-7b293182` items deferred by the plan trim.

## Owner taste so far
- Wants the old edutainment arcade feel: cockpit, tap to shoot, simple and readable; no fast dodge; clear ON/OFF switches.
- Change only what is named (they rejected bodies added to all sidekicks). Zip is removed; Tempo starts; others unlock with points.
- Next slices: players, grades/adaptation, points shop (sidekicks, glasses, piercings, hats), more stations including Moon levels, wall board, signed release and Family HQ tile.
