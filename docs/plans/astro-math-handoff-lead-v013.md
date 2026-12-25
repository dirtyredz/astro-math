# Lead handoff: Math Hyperdrive v0.1.3 (2026-12-25)

## Read first
- `astro-math-action.md` (game design), `astro-math-approach.md` (v0.1.3 asteroid approach), `astro-math-signing.md` (next slice).
- Report to Skippy only. Repo is public: repo-local git email is the GitHub no-reply; never add a personal one.

## State
- Published test builds: v0.1.2-s1 and v0.1.3-s1 (https://github.com/dirtyredz/astro-math/releases/download/v0.1.3-s1/math-hyperdrive-0.1.3-debug.apk). ANU: fastCheck 22 tests and androidDebug passed; sign-off PASS.
- One uninstall needed from 0.1.0/0.1.1; 0.1.2 onward update in place (committed debug keystore, cert SHA-256 8fa7ea2a...).
- Nothing has run on a device or emulator. Owner playtest pending for 0.1.2 and 0.1.3.
- Email history rewrite done 2026-12-25 (all old SHAs changed). About 55 other public repos still show the personal address: reported to Skippy, nothing changed.

## Next: release signing (dk-18199fe3)
- Plan `astro-math-signing.md`; its "Chosen scope" amendment wins: star-sling pattern (tag-push workflow on a self-hosted ANU runner, no hosted runners), minSdk 28, v3 rotation lineage. Plan not trimmed; no code written.
- Three setup steps waiting to be routed (when the release code is merged):
  1. Register an ANU self-hosted runner for dirtyredz/astro-math, label `astro-math-ci`, as star-sling's.
  2. 1Password vault `Agents`: Document "Math Hyperdrive signing key" (PKCS12, alias astro-math, RSA 4096, 10000 days, CN=Math Hyperdrive) and Password "Math Hyperdrive signing password" (`scripts/owner/provision-signing.ps1` creates them; not written yet).
  3. Profile `astro-math` in `mcp-servers/onepassword-vault-mcp/config/android-signing-profiles.json`, cloned from star-sling: repo dirtyredz/astro-math, branch main, env ASTRO_MATH_KEY_FILE / ASTRO_MATH_SIGN_PASSWORD, cert SHA-256 from step 2. May class as owner-tier (see star-sling dk-864296ea).

## Docket
- dk-9425576c main ticket (keep open; later slices: players, grades/adaptation, points shop, more stations, wall board, Family HQ tile). Build agents tend to close it: reopen.
- dk-18199fe3 signing. dk-3050ccd8 done. dk-52f7b516 patrol progress. dk-bf154ca2 shot timeline, early accessibility text, stale plan steps.
- dk-2dde3ea1 split SpaceArt. dk-55a7241f frame-rate measurement (S3; also holds the deferred allocation-free drawing). dk-7b293182 MVP trim leftovers. dk-fda71973 dodge mode. dk-f43ceb8d better music.

## Misc
- LAN gallery http://192.168.1.33:8765/ (node `.tmp/mockup-server.cjs`, hidden, PID 31152, now serving main docs/mockups, exits 48h after start); `/math-hyperdrive.apk` serves `.tmp/math-hyperdrive-debug.apk`.
- Review gate: sign-off must run through `cli.js review-launch codex-review` after `gate-cli take`; sign-off asks for independent before/after proof of any claimed fix.

## Branches and worktrees
- Landed on main and deleted: sapproach 3f1c64c, shands 8f0647e, splaytest 65d6e86, ss1 5462ca5, sv012 bce533f, smockups 9e0794d (merge c258732). Older SHAs in earlier handoffs predate the history rewrite.
- No open branches or worktrees. Three detached validator worktrees removed; their test commits (93c4cc2, 74711ab) are intentionally unreferenced.
- New mockup work: create a fresh worktree.

## Running jobs
- None (no ANU jobs, agents or Codex runs). Only the LAN gallery server above.

## Unpushed (read before the next push)
- Local main is ahead of origin: merge c258732 (approach mockups, docs/mockups/*.mjs) and this handoff. The push gate counts the three mockup scripts as unreviewed code, so they go out with the next reviewed slice (release signing). Nothing in the released builds depends on them.
- Published releases are on origin (v0.1.3-s1 targets 084e09f).
