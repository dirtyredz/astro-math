# v0.1.8: the background keeps moving during a missed shot (dk-cddaaf5d)

## Owner asks (verbatim)

| Words | Acceptance on the installed app |
|---|---|
| "the movement of the background animation stops when the shot misses and the asteroid comes at me" | Trails keep moving through the miss, the approach and the retry. Pause and Motion OFF still hold them. |

Scope: that freeze only. The JUMP transition renders as it did in v0.1.7.

## Validation

- Baseline: v0.1.7, `af456c3`.
- Method: emulator recordings of the installed debug APKs with the same scripted miss before and after.
- Metric: a freeze is the trails standing still while the rest of the screen changes, during miss or retry.
  **Amended after the first result** (lead, 2026-12-26; Skippy recorded OK). It replaced "motion in every
  250 ms window". The owner's bug is the background stopping while the asteroid moves; whole-screen emulator
  stalls of up to 383 ms are not that bug.
- Target: the baseline shows the freeze; the candidate shows none of 250 ms or longer.
- Result on `475877f`: old wording INCONCLUSIVE; new wording PASS, freeze in 3 of 3 baseline runs and
  0 of 3 candidate runs.
- Final SHA re-check on `139820a` (after the JUMP rendering restore): PASS. No freeze in the miss run and JUMP
  draws the tunnel only, as v0.1.7 (`~/projects/.worktrees/astro-math/validation-ssky-final/report.md`).
