# Architecture

## Offline Android client

- MainActivity hosts MathApp. GameViewModel routes the hub, locker, flight, pause, save and results.
  The resumed lifecycle gates input, elapsed time and synthesized AudioTrack cues.
  The Sound switch controls effects in both the locker and pause menu.
- ProblemGenerator creates six distinct prompts by grade. RunEngine owns answers and points.
  RunEngine tracks a missed attempt separately from the optional wrong number.
- ShipHub draws Tempo, stars and a drifting rock on a separate layer. TempoMotion advances
  only on resumed frames. Motion OFF needs frames only while a tap reaction is active.
- CockpitEngine times each 25-second approach on the resumed clock. A release first ticks
  the clock, so expiry wins a tie. FlightGeometry projects the same numbered asteroids
  for drawing and touch. With Motion ON, the sky and trails follow resumed flight time
  across phases (JUMP draws its tunnel instead of the trails). A correct shot freezes the asteroids for the beam, fragments and
  simultaneous bursts. Score and energy update on screen with the bursts. Between waves,
  JUMP previews RunEngine.next for 1,100 ms (360 ms static hold with Motion OFF).
  Only AIM accepts shots. The final burst goes directly to DONE.
  During MISS the beam stays on the console lip for 1,000 ms. Its tip reaches past the
  frozen target at 450 ms. The asteroid then takes 600 ms to hit (1,600 ms total).
  Motion OFF holds a still beam for 900 ms before impact. Both start on the first
  MISS draw and allow at most 100 ms of shot time per draw, so stalls extend the shot.
  Expiry hits immediately without a shot. Both cost one shield at impact
  and lead to retry or reveal while shields remain. Each tick changes timed phase at most
  once and starts the next phase at age zero.
  The third impact enters GAME_OVER for 1.5 seconds, then resets RunEngine on the same
  question list and restores three shields. Only DONE triggers a save.
- GameDatabase opens patrol.db v2 on the IO dispatcher. Creation and upgrade both seed one
  guest from cadet preferences. Upgrade transfers v1 bests in the same SQLiteOpenHelper
  transaction. Sound and Motion remain device preferences.
- PlayerSession holds the selected pilot, roster and bests for the selected grade. A pilot
  write or switch loads this snapshot in the same transaction. Navigation waits for it.
- PatrolLaunch freezes the pilot, grade, activity, mission, rules and run ID. On DONE,
  RunCommit adds the score. A transaction stores a unique receipt and updates the best.
  Results read the committed snapshot. Retry reuses the run ID. Active and failed runs
  remain in memory only.

## Android releases

On a `v*` tag push, the Windows `astro-math-ci` runner checks the tag, main ancestry and
version, runs fastCheck and builds an unsigned APK. The Actions artifact and GitHub draft
carry the same APK and run-specific provenance. The runner receives no signing key.

After reviewing the tagged publisher and successful run, the supervisor invokes
`sign_android_release_profile` with `profile=astro-math`, the tag and numeric `runId`.
The publisher matches the draft to the run, checks previous signed versions, aligns and
signs with v3, checks the active signer and predecessor, and verifies downloaded outputs
before removing unsigned inputs. Retry the same run after an interrupted asset replacement.

## Product direction

The [action plan](plans/astro-math-action.md) supersedes the original garden design.
Later slices use Star Sling's shared Worker and D1 service for accounts, family boards and World.

_Living doc - refresh with /project-docs when it drifts._
