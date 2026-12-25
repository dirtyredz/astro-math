## Chosen scope

One slice (S1), on top of v0.1.2 and the twin-handle gloves. Owner approved `approach.png` as shown. Where this section and the plan below differ, this section wins.

- Keep: rules and the late-frame fix (dk-3050ccd8), new projection and aiming with the 58 dp touch floor, the approved drawing including the one-shot chain reaction, Motion OFF, tests, docs.
- Keep: one approach-duration function by grade (25 s for every grade), because the approval says tunable by grade.
- Deferred (dk-55a7241f, S3): step 5's allocation-free rewrite, including SpaceArt/TargetArt, and the allocation inspection. Only avoid obvious new per-frame list building.
- Cut: the FlightHud.kt extraction (only if FlightCanvas would pass about 400 lines) and moving projection tests to a new file.

## Owner asks (verbatim)

| # | Owner's words (verbatim, with source) | Slice | Real-data acceptance check | Status |
|---|---|---|---|---|
| 1 | “The question the math problem should be where the score is at currently so the score can move up to the top of the screen and the problem is in the dashboard also when you're in the math problem you should be flying so the asteroids are slowly getting bigger and bigger right give it you know 20 30 seconds before the asteroids hit you you know so that if you don't get it right you get hit if you don't do anything you get hit eventually and if you get it right it lasts all three asteroids out of the sky not just the one” — owner, planning brief, ask 1 | S1 | Start a generated patrol on the phone. Check instrument placement and asteroid growth at 0, 12 and 24 seconds. Wait for impact, then try a wrong answer and a correct answer. Verify shield and score changes. | kept |
| 2 | “Correction when you get one right you should hit the one that you were aiming at but that asteroid will split off and destroy the other two so you're not shooting three times you're shooting one and it's destroying the other after it's with it” — owner, planning brief, ask 2 | S1 | On generated questions with correct answers in each of the three positions, observe one beam striking the selected asteroid, fragments travelling to both remaining asteroids and both exploding before advancement. | kept |

## Goal

Implement the approved seven-frame `approach.png` design for Sum Patrol in one slice, preserving the six-question patrol, teaching flow, scoring, three non-recharging shields and effects-only audio. Each attempt allows 25 seconds of active flight before impact.

Diagnosis: none (approved gameplay redesign with an explicit late-frame phase-transition requirement from the v0.1.2 sign-off, `docs/items/dk-3050ccd8.md`).

## Placement

Paths below are relative to `src/android/app/src/main/kotlin/com/dirtyredz/astromath/`. Tests mirror that package under `src/test/kotlin/`.

| File | Responsibility |
|---|---|
| `game/RunEngine.kt` | Record unanswered attempts independently of the selected wrong number. Keep retry eligibility and scoring here. |
| `cockpit/CockpitEngine.kt` | Own the approach deadline, frozen shot age, timeout, impact and phase transitions. Keep the single grade-duration setting here. |
| `cockpit/FlightGeometry.kt` | Replace hovering pod projection with shared asteroid position, radius and touch geometry. |
| `cockpit/AsteroidArt.kt` **new** | Extract asteroid and shield-impact drawing from `FlightCanvas`. Own numbered rocks, flight trails, beam, fragments and explosions. Reuse `rock()` and `burst()`. |
| `cockpit/FlightHud.kt` **new** | Extract the upper instruments, score and feedback banner from `FlightCanvas`. |
| `cockpit/FlightCanvas.kt` | Coordinate scene layers and phase-specific drawing. Remove the old pod, dual-beam and duplicate asteroid artwork. |
| `cockpit/Dashboard.kt` | Replace the score instrument with the equation. Preserve shield icons, energy, controls and merged `twinHandles()`. |
| `cockpit/CockpitScreen.kt` | Supply the same viewport dimensions to drawing and hit testing. Preserve gesture cancellation and update accessibility descriptions. |
| `cockpit/SpaceArt.kt`, `cockpit/TargetArt.kt` | Remove recurring allocations from shared drawing helpers and pixel digits without changing their hub or results appearance. |
| `learning/CorrectionView.kt` | Support timeout feedback without a fabricated numerical error. |
| `session/GameViewModel.kt` | Supply grade tuning at patrol creation, retain lifecycle gating and dispatch existing sound cues once per transition. |

## Sequence

### S1 — Flying asteroids — essential

1. **Establish the rules.** Add the late-frame regression test first. Separate attempt history from nullable `wrong` in `RunEngine`. A timeout counts exactly like a wrong answer for retry, reveal and scoring. First miss offers **Try again** on the same question with a fresh countdown. Second miss offers **Continue** after the worked example. A corrected shot earns zero. Reset attempt history on advance and restart. Update `CorrectionView` and its caller to show “Time’s up!” instead of a numerical comparison when unanswered.

2. **Make the approach authoritative.** Give `CockpitEngine` one grade-based duration lookup returning 25,000 ms for every current grade. Use its existing resumed elapsed clock. Pause and backgrounding freeze all phases and cancel pending gestures. `GameViewModel.update` continues ticking before release, so expiry wins a tie. A wrong tap retains the one-second incoming animation from its frozen position. Expiry applies impact immediately at 25 seconds. Share the one-shield deduction and subsequent phase selection. Cancel pending input on every transition.

   Replace unrestricted phase catch-up with one timed transition per update, starting the destination at current elapsed time. A late third impact must enter `GAME_OVER` at age zero, display **Shields down!** for 1,500 active ms, then restart the same questions at zero points and three shields. No save until `DONE`. The tradeoff is slightly longer animations after a stalled frame, preserving visible feedback and full thinking time.

3. **Replace projection and aiming together.** Follow `approach.mjs` on the 412 × 915 canvas. Interpolate left `(125,328)→(81,397)`, centre `(206,364)→(206,483)` and right `(287,295)→(331,342)`, with scale `0.50→0.98` and radius `63 × scale`. Keep labels upright, outlined and fitted for three digits. Use the same projection in `CockpitScreen` and drawing, with a minimum **58 × 58 dp** touch area. Widen early horizontal spacing only where necessary to separate touch areas on narrow screens. Preserve down-to-select, release-to-fire and touch-slop cancellation. Motion OFF uses fixed near positions and static feedback with the same deadline.

4. **Draw the approved sequence.** Match `approach.png`, `approach.html` and `approach.mjs` in the sibling `mockups/docs/mockups/` worktree. Move the four-digit pixel score to the upper left, retain progress and pause, and put the question between shields and energy. Show the solved equation after resolution. Preserve the merged gloves and place Tempo as shown.

   Freeze all three positions on a correct tap. Within existing `HIT` and `CORRECTED` durations, use three successive intervals for one centre-origin beam to the selected rock, its fragments travelling to both other rocks, then simultaneous secondary explosions and **All clear!** Show `+10` only for a first hit. Synchronize displayed score and energy with the clear interval. Play one bolt cue. On wrong tap or expiry, show one numbered impact, shield flash and **Shield hit! −1**, then the existing teaching flow. Use a deterministic incoming rock for expiry without recording a guessed answer. No dodge, regeneration or music.

5. **Keep drawing allocation-free.** Reuse projection storage and fixed fragment geometry. Precompute labels on question or attempt changes. Remove frame-created arrays, lists, formatted strings, boxed clock values, capturing drawing callbacks and list-based gradient cache keys from the flight path. Use cached paths, shaders and indexed digit drawing. Preserve shared `pod()` for the hub and teaching view and `pixel()` for results. Keep frame reads inside drawing.

## Tests

- `cockpit/CockpitEngineTest.kt` — reproduce a third-impact tick delayed beyond the restart deadline. Assert visible `GAME_OVER` at age zero, then restart at exactly 1,500 active ms. Replace the existing 900,000 ms untimed assumption. Cover 24,999/25,000 ms, held-pointer expiry, stale releases, repeated ticks, mixed timeout/wrong attempts, corrected score, fresh countdown and no recharge.
- `game/RunEngineTest.kt` **new** — unanswered first and second attempts, mixed miss order, corrected answers, advance and restart clearing attempt history.
- `cockpit/FlightGeometryTest.kt` **new** — move existing projection tests here. Check start, midpoint, near-impact, clamping, stable ordering, fixed reduced-motion positions and all ±28 dp corners at 240, 320, 412 and 768 dp widths. Check fragment destinations for each selected index.
- `session/GameViewModelTest.kt` — exercise generated patrols using the injected clock. Pause and background across expiry, resume with remaining time intact, lose the final shield on question six by timeout, and verify no premature save. Retain perfect-patrol and replay coverage.

## Verification

Implementer runs the Node 22 root gate.

```powershell
npm ci
npm run lint
npm run format:check
npm run check:unused
npm test
dk check
```

On ANU only, submit `anu_sync`, await successful `anu_job`, then submit `fastCheck` and `androidDebug` serially through `anu_run`. Verify revision, JVM and lint reports, and debug APK.

On the owner's phone, play generated patrols through both acceptance rows. Compare against all seven approved frames. Check grade 5 equation fit, small early targets, Motion OFF, pause/background, three impacts and restart, corrected scoring and completed-score persistence. Inspect warmed-up flight allocations for recurring application-owned objects during approach and chain reactions.

No builds or tests were run during planning.

Validation: none (gameplay design, JVM coverage and owner phone playtest).

## Docs

- `docs/DECISIONS.md` — supersede untimed Sum Patrol arithmetic with the active-flight deadline and single-shot chain reaction.
- `docs/FEATURES.md` — describe timed approaches, timeout teaching, three shields and reduced motion. Preserve the glove link from `8f0647e`.
- `docs/ARCHITECTURE.md` — update projection, attempt state, deadline ownership and late-frame transition semantics.
- `docs/GOTCHAS.md` — document narrow-screen spacing, minimum touch size and the prohibition on consuming a new question or game-over interval through frame overshoot.
- `docs/plans/astro-math-action.md` — mark earlier indefinite hover, upper equation, recharge, background music and Music switch requirements superseded, completing the documentation portion of `dk-3050ccd8`.
- `STRUCTURE.md` — unchanged. All additions fit existing enforced homes.

## Open questions / assumptions

- Assume `work/dk-cbaf81c6/shands` at `8f0647e` merges first. Overlap is `Dashboard.kt` and `docs/FEATURES.md`. Retain v0.1.2 shield and audio rules alongside the incoming handles. Leave `TwinHandles.kt` unchanged.
- Grade selection and K–5 question generation already exist in this tree. Assume the brief means grade-specific **timing** is future work. All grades initially receive 25 seconds.
- The approved mockup lives outside this worktree. Use it as the visual reference without requiring a mockup import.
- Docket returned `DOCKET_NOT_A_REPO` in this read-only environment. Both item bodies were read directly. No claims or item changes were made. The implementer should follow `docket guide`, claim the work in the implementation worktree and release it when finished.
## Validation (late-frame fix, added at sign-off)

- Metric: a three-second delayed tick on the third impact still shows "Shields down!".
- Method: the same JVM scenario run on both revisions on ANU.
- Target: candidate enters GAME_OVER at age zero, holds through 1,499 ms, restarts at 1,500 ms; baseline skips the interval.
- Baseline: a5dc755 (published v0.1.2). Candidate: 3f1c64c (code equals HEAD).
- Everything else: Validation none (owner-approved gameplay design; phone playtest pending).
