# v0.1.8: the background keeps moving during a missed shot (dk-cddaaf5d)

## Owner asks (verbatim)

| Words | Acceptance on the installed app |
|---|---|
| "the movement of the background animation stops when the shot misses and the asteroid comes at me" | Trails keep moving through the miss, the approach and the retry. Pause and Motion OFF still hold them. |

Scope: that freeze only. The JUMP transition renders as it did in v0.1.7.

## Validation

- Baseline: v0.1.7, `af456c3`.
- Method: emulator recordings of the installed debug APKs with the same scripted miss before and after.
- Metric (lead amendment, 2026-12-26, reported to Skippy the same hour): a freeze is the trails standing
  still while other on-screen content keeps changing, during miss or retry. The first wording, motion in
  every 250 ms window, could not be judged across whole-image emulator stalls and recording gaps.
- Target: the baseline shows the freeze; the candidate shows none of 250 ms or longer.
- Result on `475877f`: PASS. Freeze present in 3 of 3 baseline runs and 0 of 3 candidate runs.
  Under the first wording the same recordings were INCONCLUSIVE.
