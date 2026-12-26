# Lead handoff: Math Hyperdrive after v0.1.6 (2026-12-25)

## Read first
- This file, then `astro-math-ranks.md` ("Chosen scope" wins) and `docs/items/dk-752c267f.md`.
- Report to Skippy only. The repo is public: repo-local git email is the GitHub no-reply.
- Signing recipe and ANU runner notes: `astro-math-handoff-lead-v014.md`.

## Shipped
- **v0.1.6 (missed shot) is published and verified from the download:** `SHA256SUMS` OK, APK v3 by the
  release key `656fc72a…`, lineage debug key then release key, `com.dirtyredz.astromath.debug`, code 7,
  minSdk 28. https://github.com/dirtyredz/astro-math/releases/tag/v0.1.6 (run 51896128656, commit `e7ed7c6`).
- Validator PASS (`~/projects/.worktrees/astro-math/validation-b3f91cb/report.md`), sign-off PASS.
- Skippy holds the owner install entry `astro-math-install-0-1-6` (open). dk-ac61970e closes after the
  owner's device check: a wrong answer shows the shot missing, then the hit, one shield lost.
- v0.1.5 was accepted ("Installed, looks good"); dk-a714e477 is done.

## Owner approval (Mailbox, 2026-12-25, operation 61194c7f, relayed by Skippy)
- "Does the new cockpit look right to build?": "Yes, build it". Build the cockpit as v0.1.7.
- "Release grades K–5 first, then 6–12 later?": "No, all at once". Ranks ship as one release.
- "Leave fraction answers out for now?": "Yes, later" (dk-407e0957).
- 36 questions per promotion was shown in the ask and not objected to. The mockups with no ENERGY meter and
  no handle grips were approved.
- **Not answered:** testing grades 6–12 from a seeded emulator database. Until the owner says yes, the
  earned-play checks in the ranks plan stand.
- Mockups: https://dirtyredz.com/review/astro-math/20261226T040809300Z-review-cockpit-ranks/ ; source branch
  `work/dk-f987fad0/smock` (`75956c1`), approved and merged into local `main`. The animated preview is
  `docs/mockups/flight.html`; its temporary LAN server is stopped.

## Build order (Large work: each slice gets its plan first)

**Superseded 2026-12-26:** v0.1.7 is the missed-shot fix (`astro-math-miss-visible.md`); the cockpit is v0.1.8
(`astro-math-cockpit.md`, Chosen scope).
1. Cockpit redesign, v0.1.7, dk-752c267f. It needs its own plan; the console's question area must hold a
   two-line prompt and the asteroid fly-in must finish before the answer timer starts. It reworks
   `cockpit/`, including the v0.1.6 missed shot.
2. Settings page and in-app update buttons, dk-6381d76f (copy Star Sling / Family HQ).
3. Ranks, dk-f987fad0, per `astro-math-ranks.md`.

## Carried forward
- `f45e4a6` raises the `packaging.test.mjs` version floor to 6; unpushed, rides the next release review.
  Raise it to 7 with the next version bump.

## Branches, worktrees, unpushed
- `main`: ahead of `origin/main`, unpushed: `f45e4a6` (floor fix), the merged mockups (`docs/mockups/`,
  including its `.mjs` sources) and handoff docs. They ride the next release review.
- No open branches or worktrees. `validation-9ddceb7/`, `validation-b71750a/` and `validation-b3f91cb/` under
  `.worktrees/astro-math/` are validator evidence, not worktrees. ANU scratch: `G:\astro-math-validate\`.

## Jobs
- No ANU jobs or agents running.
