# Lead handoff: Math Hyperdrive after v0.1.5 (2026-12-25)

## Read first
- This file, then `astro-math-missed-shot.md` (in the `smiss` worktree until merged) and `astro-math-ranks.md`.
- Report to Skippy only. The repo is public: repo-local git email is the GitHub no-reply.
- Signing recipe, ANU runner and validator notes: `astro-math-handoff-lead-v014.md`.

## Shipped
- **v0.1.5 is published and verified from the download:** checksum OK, APK v3 signature by the release
  key `656fc72a…`, lineage debug key then release key, `com.dirtyredz.astromath.debug`, code 6, minSdk 28.
  https://github.com/dirtyredz/astro-math/releases/tag/v0.1.5 (run 51888445677, commit `b5c8771`).
- Skippy holds the owner install entry `astro-math-install-0-1-5` (open). dk-a714e477 closes after the
  owner's playtest.
- The owner answered on v0.1.4: "Installed, plays well", "missing a settings page and update buttons".

## In progress 1: v0.1.6 missed shot (dk-ac61970e)
- Branch `work/dk-ac61970e/smiss`, worktree `~/projects/.worktrees/astro-math/smiss`, commits `a6684ff`
  and `6ae24d8` (Astra). Clean, not merged, not pushed.
- ANU `fastCheck` passed on `6ae24d8` (job `j-my3ugzta14551ba1`). `androidDebug` not run.
- Left: merge into `main`, bump `version.properties` to 0.1.6 / code 7, ANU `androidDebug`, validator
  compare per the plan's Validation section (baseline `b5c8771`; the diagnosis lane is Astra),
  structure review and sign-off (ask Skippy for the go-ahead: the earlier one covered v0.1.5),
  push, tag, Skippy signs, verify the download.

## In progress 2: ranks and grades (dk-f987fad0)
- Plan `docs/plans/astro-math-ranks.md`, commit `033315c` (local, unpushed), published to the Reports
  library. Waiting on the owner: Needs You `astro-math-ranks-plan`, three choices (stop at grade 5;
  18 questions per rank; everyone restarts at Cadet). No progression code until approved.
- **Mockups in flight:** Astra, Command Deck job `33f62890-d274-471e-a74a-869c5718b2fe`, worktree
  `~/projects/.worktrees/astro-math/rmock`, branch `work/dk-f987fad0/smock`. Report lands in
  `.tmp/rmock.md` (job files `.tmp/rmock.md.job.json`, `.events.jsonl`, `.stderr.log`; launcher log
  `.tmp/rmock.log`); it was still empty at handoff. When done: check the PNGs, merge, publish to the
  owner review page (`scripts/review/publish.ps1 -Project astro-math` in the dirtyredz.com repo), give
  Skippy the URL, and adjust once the owner answers.

## Owner answered the ranks choices (Mailbox, 2026-12-25, operation 5e5a93a2)
- How high: "Higher than grade 5", note "12th grade, you can also add faster astroids to increase difficulty".
- Promotion: "More (slower promotion)" than 18 questions; no number given.
- Existing players: "Yes, everyone starts at Cadet".
- So the plan must be revised before any build: K to 12 (grades 6 to 12 need new question types, answer
  formats and corrections), a higher per-rank threshold, and asteroid speed as a difficulty lever.
  The mockup job was briefed with K to 5 and 18; redraw ladder-dependent states after the revision.
- Fresh lead: amend `astro-math-ranks.md` (ranks K to 12, propose the new promotion count, asteroid
  speed as a difficulty lever) and get the mockups updated. The mockups from this job show the old
  grade-5 defaults.

## Mockups landed
- Commit `d41caab` on `work/dk-f987fad0/smock` (not merged, not pushed): 16 PNGs and HTML previews,
  gallery section `#s14`. They show the old grade-5, 18-question defaults.
- PNGs: `~/projects/.worktrees/astro-math/rmock/docs/mockups/{phone,board,compact}-ranks-*.png`.
- Upload folder ready for the review page: `.tmp/review-ranks/` (16 PNGs and `index.md`). Publish with
  `dirtyredz.com/docs/REVIEW.md` (`publish.ps1 -Project astro-math -Path <that folder> -Live` through
  `run_with_secrets`).

## Next after v0.1.6
- dk-6381d76f: settings page and in-app update buttons. Not a regression (no settings page ever
  existed). Copy the Star Sling / Family HQ in-app update pattern; mockups for new screens.
- S2-S companion shop, as before.

## Branches, worktrees, unpushed
- `main`: ahead of `origin/main` by `033315c` and this handoff (docs only).
- `work/dk-ac61970e/smiss` (in progress, above). `work/dk-f987fad0/smock` (in flight, above).
- No other branches. `validation-9ddceb7/` and `validation-b71750a/` under `.worktrees/astro-math/` are
  validator evidence, not worktrees; safe to delete once v0.1.5 is accepted. ANU scratch:
  `G:\astro-math-validate\`.

## Jobs
- No ANU jobs running. Only the Astra mockup job above.
