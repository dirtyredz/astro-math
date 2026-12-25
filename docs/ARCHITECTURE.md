# Architecture

## Offline Android client

- MainActivity hosts MathApp. GameViewModel routes the hub, locker, flight, pause, save and results.
  The resumed lifecycle gates input, elapsed time and synthesized AudioTrack cues.
  The Sound switch controls effects in both the locker and pause menu.
- ProblemGenerator creates six distinct prompts by grade. RunEngine owns answers and points.
  RunEngine tracks a missed attempt separately from the optional wrong number.
  CockpitEngine times each approach by grade on the resumed clock. A release first ticks
  the clock, so expiry wins a tie. FlightGeometry projects the same numbered asteroids
  for drawing and touch. A correct shot freezes the field for the beam, fragments and
  simultaneous bursts. Score and energy update on screen with the bursts.
  A wrong shot takes one second to arrive. Expiry hits immediately. Both cost one shield
  and lead to retry or reveal while shields remain. Each tick changes timed phase at most
  once and starts the next phase at age zero.
  The third impact enters GAME_OVER for 1.5 seconds, then resets RunEngine on the same
  question list and restores three shields. Only DONE triggers a save.
- The single cadet and settings live in private preferences. GameDatabase updates the SQLite
  maximum per grade in a transaction on an IO dispatcher. A failed save offers a retry.
  Only completed scores persist across process death.

The [action plan](plans/astro-math-action.md) supersedes the original garden design.
Later slices use Star Sling's shared Worker and D1 service for accounts, family boards and World.

_Living doc - refresh with /project-docs when it drifts._
