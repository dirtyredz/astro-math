# Architecture

## Offline Android client

- MainActivity hosts MathApp. GameViewModel routes the hub, locker, flight, pause, save and results.
  The resumed lifecycle gates input, elapsed time and synthesized AudioTrack cues.
- ProblemGenerator creates six distinct prompts by grade. RunEngine owns answers and points.
  CockpitEngine owns gestures, deadlines and phase transitions. The canvas and grip share lane indices.
  The grip maps input to fixed thirds. The canvas projects targets by lane and approach time.
- The single cadet and settings live in private preferences. GameDatabase updates the SQLite
  maximum per grade in a transaction on an IO dispatcher. A failed save offers a retry.
  Only completed scores persist across process death.

The [action plan](plans/astro-math-action.md) supersedes the original garden design.
Later slices use Star Sling's shared Worker and D1 service for accounts, family boards and World.

_Living doc - refresh with /project-docs when it drifts._
