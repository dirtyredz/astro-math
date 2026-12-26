# Math Hyperdrive motion: between-wave transition and living sidekick (dk-a714e477, v0.1.5)

This records the plan block the build was dispatched with. The Validation section was added at
sign-off, after the build: the original block said `Validation: none (owner playtest)`, but both
animations are player-visible outcomes, so they get an independent before-and-after comparison.

## Owner asks (verbatim)

| Owner's words | Real-data check |
| --- | --- |
| "could use some better animation after completing a problem there is no transition after the astroids explode" | In play, a correct answer is followed by the approved transition before the next wave. |
| "home screen could use some work the side kick is just static, no animations" | On the hub, Tempo moves and blinks without input and reacts to a tap. |

## Chosen scope

- Build both owner-approved motion studies: `docs/mockups/motion-jump.html` and `motion-idle.html`,
  with the timings in `docs/mockups/README.md`, including the Motion OFF variants.
- Out: gameplay rules, scoring, the 25 s approach, new features.

## Validation

- Metric: what a player sees after a correct answer, and on the hub, with Motion ON and OFF.
- Method: run the pre-change and candidate builds on the same ANU emulator with the same play
  sequence, using real generated questions. Record the screen and compare.
- Baseline: the pre-change commit `295db9d` (v0.1.4). Expected there: the next wave appears with no
  transition and the hub sidekick is still. The validator records what it actually sees.
- Target, Motion ON: the transition runs about 1.1 s before answers are accepted, then the next wave
  has its full 25 s; Tempo lifts, blinks and dips on a 4 s loop, and a tap gives a hop and heart eyes.
- Target, Motion OFF: the solved sum holds about 360 ms and then cuts to the ready wave; the hub stays
  still and a tap swaps only the eyes.
- Target, both: no crash, and no lost shield, score or time caused by the transition.
