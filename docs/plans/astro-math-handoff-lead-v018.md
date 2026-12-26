# Lead handoff: Math Hyperdrive, v0.1.8 in flight (2026-12-26)

## Read first
- This file. Report to Skippy only. Public repo: repo-local git email is the GitHub no-reply.
- Signing recipe and ANU runner notes: `astro-math-handoff-lead-v014.md`.

## Shipped
- **v0.1.7 (visible missed shot + Locker version) is published, verified from the download and confirmed by the
  owner on their phone** ("Yes, I see it", Locker reads v0.1.7). dk-ac61970e and dk-e9befd93 are done.
  Release key `656fc72a…`, code 8. Head `af456c3`, run 51914103390.
- The extra signed-APK timing clip was not run; the owner's real phone superseded it.

## Next release: v0.1.8, background keeps moving during a miss (dk-cddaaf5d, P1)
- Owner: "the movement of the background animation stops when the shot misses and the asteroid comes at me".
- Branch `work/dk-cddaaf5d/ssky`, worktree `~/projects/.worktrees/astro-math/work/dk-cddaaf5d/ssky`: fix
  `5827e10`, version 0.1.8 (code 9) `1e375c8`. Node fast gate passed. No redesign code.
- ANU Gradle gates queued on `1e375c8`: fastCheck `j-my47lo2e5d2221b5`, androidDebug `j-my47lqlu9c71bfc5`.
  Results are not in at the time of writing.
- **Still owed:** a targeted emulator check of the moving background (wait for Skippy to say the AVD is free;
  validator lane; before = v0.1.7). Then sign-off, push, tag `v0.1.8`, send Skippy the CI run id to sign.
- **Skippy approved the review for this fix** once gates and the targeted check pass. Use
  `node ~/.claude/hooks/usage/cli.js review-launch codex-review …`; the plain Codex launcher records no
  sign-off receipt. Signing will prompt the owner once more (dk-95d11d28, fix pending in Command Deck).
- Skippy told the outgoing lead not to start this release in that session.

## Cockpit (dk-752c267f): redesign rejected, new consoles awaiting the owner's pick
- Owner: "Nope i don't like those at all"; then "The dashboard/console": "the asteroid look good, i want me mock
  ups of the console/dashboard. it needs to look less fake/childish more realistic".
- Asteroids and flight stay as designed; only the console is redone. **Build nothing until the owner picks.**
- New mockups A (avionics), B (panoramic glass), C (salvage deck): branch `work/dk-752c267f/smock2` (`6a302cd`),
  `docs/mockups/console/`, published by Skippy:
  https://dirtyredz.com/review/astro-math/20261226T092423187Z-review-console/
- The old full build is held on `work/dk-752c267f/scockpit` (worktree `.worktrees/astro-math/cockpit`, head
  `d716bdb`), not merged, keep it: arrival phase, console, borderless rocks, three planet views, background fix
  `852bf7a`. It numbers itself 0.1.8, so renumber it. Its plan (`astro-math-cockpit.md` on that branch) ends with
  the hold and a parked validation note (first validator run INCONCLUSIVE; no defect shown; emulator pacing
  target unreachable). The plan on `main` lacks those additions.
- `docs/mockups/flight.*` on `main` still shows the rejected console.

**Update 2026-12-26 03:30:** the owner rejected A/B/C: "None; redo", "more 3d deeper, like the original but modern
with stats inside the console", reference https://i0.wp.com/chalkdustmagazine.com/wp-content/uploads/2018/02/asteroids.png
(style and layout only; art stays original). A second round (D, E, plus `docs/mockups/console/redo.html`) is being
drawn on `smock2` (output `.tmp/mock6-report.md`); Skippy publishes the folder.

## Unpushed `main`
Ahead of `origin/main` (`af456c3`): docs and Docket only (tickets closed, background item filed, owner ask added
to dk-752c267f, this handoff). They ride the v0.1.8 review.

## After that
1. dk-6381d76f: settings page and in-app update buttons (copy Star Sling / Family HQ).
2. dk-f987fad0: ranks, per `astro-math-ranks.md`. One K-12 release, fractions later (dk-407e0957), 36 questions
   per rank. **Automated upper-grade testing from a seeded database is not owner-approved; ask first.**
- Small: dk-24c26531 (share the export.mjs playback loop).

## Jobs and leftovers
- A read-only watcher in the outgoing session is waiting on the two ANU jobs above.
- Validator evidence (not worktrees) under `.worktrees/astro-math/`: `validation-*`, `diagnosis-ac61970e/`.
  ANU scratch: `G:\astro-math-validate\`.
