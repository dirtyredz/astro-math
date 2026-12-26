# Math Hyperdrive: a wrong answer fires, misses and gets hit (dk-ac61970e, v0.1.6)

## Owner asks (verbatim)

| Owner's words | Real-data check |
| --- | --- |
| "when missing an astroid, show shooting but missing and letting the androids hit you" | On the installed app, a wrong answer shows the ship firing, the shot passing the asteroid, then the asteroid hitting the ship and one shield lost. |

"androids" means asteroids.

## Chosen scope

- On a wrong answer the ship visibly fires, the shot flies past the asteroid without breaking it,
  the asteroid carries on and hits the ship, and one shield is lost at the hit.
- Motion OFF: a short still or minimal version that shows the miss and the hit, following how Motion
  OFF already treats a correct shot.
- Out: scoring, shield rules, difficulty, approach timing, the correct-answer sequence, the teaching
  content, new sounds unless an existing cue fits.

## Validation

- Metric: what a player sees after a wrong answer, Motion ON and OFF.
- Method: same ANU emulator, same play sequence with real generated questions, screen recordings.
- Baseline: v0.1.5 (the commit this branch is cut from). Expected: the asteroid flies in with no shot.
- Target: a shot is visible and passes the asteroid; the hit follows; exactly one shield is lost; the
  flow continues as it did before; no crash.
