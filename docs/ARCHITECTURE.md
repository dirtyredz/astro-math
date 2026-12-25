# Architecture

## Offline Android client

- MainActivity hosts MathApp. GameViewModel routes the hub, locker, flight, pause, save and results.
  The resumed lifecycle gates input, elapsed time and synthesized AudioTrack cues.
  The Sound switch controls effects in both the locker and pause menu.
- ProblemGenerator creates six distinct prompts by grade. RunEngine owns answers and points.
  CockpitEngine owns gestures, deadlines and phase transitions. Drawing and hit testing share
  the projected pod positions. Correct shots advance after the burst. On a miss an asteroid
  travels from the selected pod to the shield over one second. CockpitEngine deducts one
  shield on impact. With shields left, RunEngine determines whether to retry or continue.
  The third impact enters GAME_OVER for 1.5 seconds, then resets RunEngine on the same
  question list and restores three shields. Only DONE triggers a save.
- The single cadet and settings live in private preferences. GameDatabase updates the SQLite
  maximum per grade in a transaction on an IO dispatcher. A failed save offers a retry.
  Only completed scores persist across process death.

The [action plan](plans/astro-math-action.md) supersedes the original garden design.
Later slices use Star Sling's shared Worker and D1 service for accounts, family boards and World.

_Living doc - refresh with /project-docs when it drifts._
