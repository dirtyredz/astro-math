## Chosen scope (lead, 2026-12-25; overrides everything below)

This release is **v0.1.8 (code 9)**, not v0.1.7. The missed-shot fix and the version label (dk-e9befd93) ship
first as v0.1.7. Baseline is the v0.1.7 SHA, not `a360f63`. The packaging assertion becomes `code > 8` and the
signed upgrade test starts from v0.1.7. **Do not build until v0.1.7 is delivered.** All six owner asks are kept.

| Item | Decision | Why |
|---|---|---|
| Uniform 412-wide viewport, mockup console, borderless rocks, no ENERGY or grips | keep | the asks |
| `ARRIVAL` phase for play, replay, restart, retry; answer clock starts at settlement; Motion OFF skips | keep | ask 6 and timer rule |
| Missed shot | keep v0.1.7's bolt length, visibility and timing; change only anchors | see the [v0.1.7 plan](astro-math-miss-visible.md) |
| Version label | carry over if it sits in the replaced HUD or dashboard | installs must stay confirmable |
| Scenery | **three** alternating planet views, mirrored, not six procedural ones | owner complained of the same planets; two risks reading the same |
| Slow approach during AIM | keep | recorded owner-approved approach |
| `ShotSequence.kt` move, `ShotArt.kt` extraction | cut | files are small; churn against v0.1.7 |
| `TargetArt.kt` dead-code cleanup | keep | part of removing the old panel |
| New AIM scenery drift, Motion-toggle special handling, rank-layout fixtures | cut | not asked |
| Renderer performance rules beyond existing `Art` caching | defer to dk-55a7241f | no measured problem |
| Width sweep | existing sweep plus the board ratio | enough |
| `JumpTest` | 0, 710, 1099, 1100 ms and arrival/AIM equality | enough |
| Validation V1-V3 | phone and board Motion ON, phone Motion OFF; one patrol each; three timed runs on phone, one elsewhere; keep early-tap and held-tap | animation is time-driven |
| Validation V4 | every path, phone only, both Motion modes; miss targets come from the v0.1.7 measurement | regression guard |
| Validation V5 | one baseline and one candidate run set, phone only; no FrameTimeline fallback | emulator GPU numbers are indicative |
| S2-P wording fix in FEATURES and ROADMAP | cut | unrelated |

## Owner asks (verbatim)

| # | Owner's words (verbatim, with source) | Slice | Real-data acceptance check | Status |
|---|---|---|---|---|
| 1 | "The asteroids themselves have a blue and black border lets loss that." — owner, `docs/items/dk-752c267f.md` | C2 | On the installed app, asteroids are drawn with no blue or black outline. | kept |
| 2 | "Lose the energy requirment," — owner, `docs/items/dk-752c267f.md` | C2 | On the installed app, the cockpit shows no ENERGY meter. | kept |
| 3 | "remove the hands at the bottom completly." — owner, `docs/items/dk-752c267f.md` | C2 | On the installed app, no hand grips are drawn at the bottom of the cockpit. | kept |
| 4 | "the bottom section needs to look more like a dashboard with the shield info looking like its part of the console. the score and level info can move inside the console itself as well. making it more immersive." — owner, `docs/items/dk-752c267f.md` | C1–C2 | On the installed app, shields, score and level sit inside one console that reads as a ship dashboard. | kept |
| 5 | "also after each question the background isnt moving were still staring at the same planets lets feel like were actually flying a ship." — owner, `docs/items/dk-752c267f.md` | C3–C4 | On the installed app, the background visibly moves and changes between questions. | kept |
| 6 | "instead of popping the asteroids in they can come in fast from far away" — owner, `docs/items/dk-752c267f.md` | C1, C3–C4 | On the installed app, each new asteroid flies in from the distance; none appears in place. | kept |

Source for all six asks is the owner's Mailbox answer of 2026-12-25, operation `94bf0f01`. The subsequent **“Yes, build it”** approval, operation `61194c7f`, explicitly settles the ENERGY and grip interpretations in [the v0.1.6 handoff](astro-math-handoff-lead-v016.md).

## Goal

Ship **Math Hyperdrive v0.1.7** with the approved Review 07 cockpit, an integrated instrument console, borderless numbered asteroids and continuous forward flight between questions. Preserve six-question Sum Patrol, the full 25 seconds of active answering time, existing scoring, teaching, missed shots, shields and offline saves.

Diagnosis: none (owner-approved visual and animation redesign, `dk-752c267f`).

### Felt target

A child should feel like they are looking through their ship's windscreen. One tap destroys the field, the ship rushes past a planet, and three distant rocks come into range. The instruments stay steady and readable throughout. There is time to think once the rocks arrive.

| Comparable game | Design reference |
|---|---|
| Star Fox 64 | Forward movement, readable targets against a layered environment and the sensation of passing scenery. |
| Space Harrier | Objects expanding from a distant vanishing point, with a clear distinction between distant and immediate threats. |
| PopMath Original | A simple arithmetic choice producing immediate, satisfying visual feedback. |

These are experiential references. Retain Math Hyperdrive's original artwork, controls and identity.

## Placement

`A/` denotes `src/android/app/src/main/kotlin/com/dirtyredz/astromath/`. `T/` denotes the matching package under `src/android/app/src/test/kotlin/`.

The visual authority is [flight.html](../mockups/flight.html), [flight.mjs](../mockups/flight.mjs) and the Review 07 phone, board and compact renders. `bridge.mjs` contains the earlier grip-based cockpit and remains historical reference. Leave the approved mockups unchanged.

### Production

| Path | Responsibility |
|---|---|
| `A/cockpit/FlightGeometry.kt` | Own the responsive viewport, field and console boundaries, projected targets, touch areas, muzzle and impact anchors. Extract unrelated shot sequencing and score presentation. |
| `A/cockpit/ShotSequence.kt` **new** | Move `Chain`, `chain()`, `fragmentTarget()` and `displayScore` out of geometry. Keep the existing beam, split, burst and score timing together. |
| `A/cockpit/CockpitEngine.kt` | Own locked arrival, question advancement, resumed timing, shot freezing and the AIM deadline. Remove obsolete energy-related presentation dependencies. |
| `A/cockpit/jump/Jump.kt` | Pure Review 07 transition progress, including scenery travel, flash, reward, prompt switch, arrival and trails. Reuse the arrival curve for standalone entries. |
| `A/cockpit/jump/JumpArt.kt` | Replace the old tunnel and incoming group with the approved burst, rush streaks, trails and projected incoming field. |
| `A/cockpit/FlightSpace.kt` **new** | Extract cockpit scenery from the orchestration in `FlightCanvas.kt`. Own the dusk gradient, stars, planetary layers, scene succession and new canopy. Keep the shared hub artwork intact. |
| `A/cockpit/AsteroidArt.kt` | Own the approved ore silhouette, facets, craters and upright numbers. Reuse this drawing for incoming, active, frozen, fragment and impact rocks. |
| `A/cockpit/ShotArt.kt` **new** | Extract beam, fragment, explosion, missed-shot and shield-impact drawing from `AsteroidArt.kt`. Consume shared geometry and shot timing. |
| `A/cockpit/Miss.kt` | Adapt the existing bolt path to the new three-target geometry and variable muzzle position. Preserve its timing. |
| `A/cockpit/Dashboard.kt` | Replace the old dashboard with the metal deck, measured question display, score, shield bank, level and footer. |
| `A/cockpit/TwinHandles.kt` | Delete the obsolete cockpit artwork and its shaders. |
| `A/cockpit/TargetArt.kt` | Remove the unused pixel-score renderer and digit table. Retain the teaching answer pod. |
| `A/cockpit/FlightCanvas.kt` | Coordinate scenery, targets, effects, status strip, teaching and console in drawing order. Remove the old upper score panels, pilot strip and sidekick overlay. |
| `A/cockpit/CockpitScreen.kt` | Supply one viewport to drawing and touch, position accessible controls, gate gestures and describe the actual phase. |
| `A/learning/CorrectionView.kt` | Fit the existing arithmetic teaching illustration and action inside the available windscreen. Preserve its mathematical content. |
| `A/session/GameViewModel.kt` | Mirror the engine's actual entry phase at every launch and handle the additional silent phase in the cue switch. |
| `src/android/app/version.properties` | Set `versionName=0.1.7` and `versionCode=8`. |
| `src/android/app/packaging.test.mjs` | Advance the predecessor description, assertion and failure message to require a code above 7. |

Leave `SpaceArt.kt` shared primitives, `MathApp.kt`, hub and pilot artwork, `RunEngine`, `ProblemGenerator`, persistence, audio, Gradle configuration and signing infrastructure unchanged. The release workflow already consumes `version.properties`.

### Tests

| Path | Responsibility |
|---|---|
| `T/cockpit/CockpitEngineTest.kt` | Arrival, deadline, advancement, feedback and score invariants. Remove energy assertions. |
| `T/cockpit/FlightGeometryTest.kt` **new** | Extract and extend the existing projection, touch and bolt-clearance tests. |
| `T/cockpit/jump/JumpTest.kt` | Replace the superseded storyboard expectations with Review 07 timing and continuity. |
| `T/cockpit/DashboardTest.kt` **new** | Robolectric text measurement, console bounds and two-line layout contracts. |
| `T/session/GameViewModelTest.kt` | Entry, pause, motion changes, replay, lifecycle and save integration. |
| `T/storage/GameDatabaseTest.kt` | Adapt the existing generated-patrol Fly shortcut test to initial arrival where needed. |

Keep all files comfortably below 800 lines. Use one developer and one implementation worktree. These slices share geometry and timing closely enough that separate development branches would add unnecessary integration work.

## Sequence

### C1 — Responsive flight geometry and shot paths — essential

Adopt the uniform scaling pattern already used by `players/PilotSheet.kt`. Work in a 412-unit-wide logical viewport with height derived from the usable portrait aspect ratio. Pass that height to `Illustration`. Keep `MathApp`'s existing safe-area and portrait constraints.

| Element | Approved logical geometry |
|---|---|
| Viewport height H | 412 × usable height ÷ usable width |
| Flight field F | H − 246 |
| Vanishing point | (206, 0.41F) |
| Settled left, middle, right | (83, 0.63F), (206, 0.32F), (329, 0.63F) |
| Muzzle | (206, F) |
| Console | Last 246 units, with angled shoulders extending 43 units above the deck |
| Pause | (351, 16), 44 × 45 visual units, expanded to at least 48 dp for touch |

Use the settled triangle as AIM age zero. Retain gradual approach during the active 25 seconds. Start with up to 12% additional growth and 0.04F downward travel over the attempt, bounded by clearance from the canopy, other rocks and deck. Motion OFF holds the settled triangle.

Drawing, frozen shots and touch must consume the same projection. Keep every target's minimum 58 × 58 dp touch area with distinct selectable regions, including narrow devices. Preserve choice ordering.

Update `Miss` to aim through a clear gap between targets. Choose the gap on the selected rock's inboard side, with a consistent side for the middle rock. Calculate clearance against all three projected hulls, including the bolt's half-width. Extend the bolt visibly past the field of rocks. Preserve the 1,000 ms pass and subsequent 600 ms accelerated approach.

Move the existing shot sequencing extensions into `ShotSequence.kt`. Update their cockpit callers together. Remove hardcoded 675-unit muzzle and fixed-height projection assumptions from drawing and tests.

### C2 — Approved rocks, console and feedback — essential

Follow `flight.mjs`'s `asteroid`, `deck` and `consolePanel` drawings.

- Draw warm, faceted ore with highlights, darker faces and craters. Remove the surrounding glow, ink backing disc, mint ring and hull stroke. Keep the number upright, high contrast and sized to its measured width. Preserve the three distinct tilts.
- Build the dark inset question well across x=23–389 and y=F+24–125. Use the approved 42-unit single-line treatment and an explicit two-line layout at approximately 29 and 30 units. Measure both lines independently against the inset. Support a supplied second line without introducing ranked questions.
- Place score, three shield sockets and level in the shared instrument strip at F+139–217. Show the real score without leading zeroes, filled shields and coral empty sockets. Use the active pilot's existing `Cadet.level` under `LEVEL`. Show the correct impact state and footer.
- Replace the old upper panels with the compact status strip and Pause. During AIM show question number, total and remaining active seconds, rounded up. During transitions show `NEXT QUESTION`. Use `SHOT MISSED`, `SHIELD HIT`, correction and game-over states as appropriate.
- Remove the ENERGY gauge, its computed property, handles, decorative grip hub, bottom instruction strip and unused pixel digits. Remove the cockpit-only pilot and Tempo overlays absent from Review 07. Retain both characters elsewhere.
- Keep the unanswered equation during the miss and immediate impact. Present the solved equation during earned reward and teaching. Display `+10` only for a first-try success. Corrected shots retain their zero-point outcome.

Keep the existing teaching content and reveal pod. Reposition the teaching card and its **Try again** or **Continue** action together within the flight field. Show the impact for its existing 500 ms before presenting the card. Align accessible controls with their visible artwork across aspect ratios, using the cockpit's uniform coordinate conversion instead of the fixed 915-height control mapping.

Draw the full intact field during the missed bolt. Then bring the selected rock into the shield arc, using the approved enlarged impact, coral burst and mint shield. Deduct exactly one shield at impact. Retain immediate timeout impact without a bolt, correction, reveal and the 1,500 ms game-over restart.

**Tradeoff.** Review 07 shows future rank names and omits the previous crew overlays. Use the current grade as the genuine level value and preserve the uncluttered approved windscreen. No rank data, placeholder promotions or new crew placement.

### C3 — Arrival and answer-clock ownership — essential

Keep `CockpitEngine` as the sole authority for unlocking answers. Add a short locked `ARRIVAL` phase for standalone entries and retain `JUMP` for advancing between questions.

| Entry path | Motion ON | Motion OFF |
|---|---|---|
| Play, Fly, replay, automatic restart | 390 ms arrival from the vanishing point | Direct settled AIM |
| Try again | 390 ms arrival of the same choices, same scenery | Direct settled AIM |
| First-try or corrected success with another question | 1,100 ms JUMP including arrival | 360 ms static solved hold, then settled AIM |
| Continue after reveal with another question | 1,100 ms scene passage and arrival, without a success burst or points | Direct settled next question |
| Final resolution | Existing completion path, no further arrival | Same |

Use `run.next` for the incoming preview and advance exactly once at settlement. Distinguish a resolved reveal from an earned clear explicitly. A timeout can also lead to a reveal, so the nullable wrong answer cannot identify the transition type.

Preserve the existing correct-shot beam and fragment sequence. Start JUMP at the simultaneous burst, when the score becomes visible. Never append another 390 ms arrival to a completed JUMP.

- Only AIM accepts a fresh pointer down. A press begun during arrival and released after settlement must do nothing.
- Start AIM at age zero after settlement. Keep the 25,000 ms deadline for every current grade. Discard frame overshoot at phase changes and retain tick-before-release expiry precedence.
- Pause and background time freeze all phases. Honour changes to Motion in the existing pause screen without restarting a question, awarding points or consuming answer time. A suspended animated arrival can settle directly when Motion is switched off.
- Synchronize `GameViewModel.beginPatrol()` from `flight.phase`, retain the existing sound mappings and save only on DONE.
- Update `CockpitScreen` semantics for arrival and preview. Never announce a solved answer through the previous catch-all success description during an unanswered arrival. Ensure the current question description refreshes when AIM opens.

### C4 — Forward flight and scenery continuity — essential

Port the approved `pose()` timing into the pure `Jump` model. The following times are relative to the simultaneous burst, independent of the preceding shot duration.

| Active time | Presentation |
|---|---|
| 0 ms | Three bursts, solved equation, updated score and any earned reward. |
| 100–970 ms | Accelerating passage past the near planet, new distant planet and moons approaching, expanding star field. |
| 370 ms | Burst flash fully faded. |
| 540 ms | Ringed planet departing, blue planet entering, strong radial streaks. |
| 710 ms | Replace the reward with the next prompt and begin the incoming targets. |
| 850 ms | Rocks approximately 29% of settled scale, clustered near the vanishing point. |
| 1,000 ms | Rocks approximately 84% of settled scale, with trailing streaks. |
| 1,100 ms | Full settled triangle, trails gone, input open and all 25 seconds available. |

Use clamped travel over 100–970 ms and squared travel for depth. Project the departing planet from scale 1 to 4.8, the approaching layer from 0.28 to 1, and dust from 1 to 1.8 around the shared focus. Match the preview's sinusoidal rush opacity. Fade asteroid trails over the final 100 ms.

Use smoothstep over 710–1,100 ms for the incoming field. Scale positions, hulls, numbers and trails together around the vanishing point. The final preview and first AIM frame must agree exactly in position, size, tilt and choice identity.

Give the six-question patrol a deterministic succession of planetary views. Begin with the approved warm ringed planet, then the blue planet and moons. Vary placement, size, palette and moon arrangements on subsequent questions using the same small collection of drawing primitives. The newly arrived planet becomes the departing planet on the following transition. Maintain star and planet continuity across phase boundaries. Retry keeps its existing view.

During AIM, allow subtle resumed-time star drift and restrained scenery movement behind the slowly approaching rocks. Keep instruments stationary. Motion OFF removes drift, rush, moving trails, zoom and fly-in, while cutting to the appropriate new static view between distinct questions.

Draw scenery first, then canopy, field and effects, teaching or feedback, status and console. Use existing Canvas and `Art` primitives. Precompute deterministic star positions and static paths, reuse gradients and avoid allocating geometry collections, rebuilding paths or creating full-screen alpha layers every frame. Keep animation invalidation in drawing where possible.

**Tradeoff.** Extend the approved single transition into a six-view journey with procedural variations. Retain Compose Canvas and defer the broader allocation rewrite and physical-device renderer investigation already tracked by `dk-55a7241f`.

### C5 — Version, documentation and release — essential

Set the version to 0.1.7, code 8. Change the packaging assertion to `code > 7`, including its test name and failure message. Preserve minSdk 28, the separate debug and release package identities and signing lineage.

Complete the living-doc updates, fast gate and independent comparison. Review and merge the implementation, including the existing unpushed packaging-floor correction and approved mockups on main. Recheck the actual release revision before tagging `v0.1.7`.

Follow the existing unsigned CI, supervisor signing and download verification procedure below.

## Tests

Write the timing and geometry boundary tests alongside their respective changes.

| Suite | Required coverage |
|---|---|
| `CockpitEngineTest` | Locked initial arrival at 389 ms and AIM at 390 ms. JUMP at 1,099 ms and AIM at 1,100 ms. Motion OFF at 359/360 ms. Full 24,999/25,000 ms answer boundary after each entry path. Late frames, crossing gestures, pause, direct reveal advancement, corrected success, final question, shield depletion and automatic restart. |
| `FlightGeometryTest` | Sweep 240, 320, 360, 412 and 768 dp widths and the approved phone and board aspect ratios. Check early, middle and late positions, minimum touch areas, no overlap or off-screen answers, and identical preview/AIM endpoints. Check bolt clearance against every rock for every fired choice throughout the approach. Retain 1,000/600 ms miss and static-shot assertions. |
| `JumpTest` | Exact 0, 100, 370, 540, 709, 710, 850, 970, 1,000, 1,099 and 1,100 ms boundaries. Verify monotonic incoming size, approved intermediate scales, trail disappearance, reward/prompt exclusivity, scenery continuity, OFF holds and standalone arrival equivalence. |
| `DashboardTest` | Use Robolectric's existing Android graphics support to measure actual text bounds. Check current generated Grade 5 arithmetic, `Kindergarten`, score 60, zero through three shields and both correction actions. Exercise the approved `f(x) = 9x − 9` / `Find f(−9)` two-line example and signed labels as layout fixtures only. Verify no crossing of the question well or instrument strip. |
| `GameViewModelTest` | Update the patrol-driving helpers to reach AIM before shooting. Cover Play, replay, pause/background during arrival and JUMP, toggling Motion while paused, expiry ties, unchanged miss cues and shield timing, failed-save retry and no premature receipt. |
| `GameDatabaseTest` | Preserve the generated Fly-shortcut scenario, selected pilot, corrected 50-point patrol, independent Guest best and exactly one receipt. |
| `packaging.test.mjs` | Reject code 7 and below, retain the version-property wiring, package identity, signing and launcher assertions. |

Retain the existing perfect 60-point patrol, single-shot chain reaction, timeout, correction and game-over tests. Adapt their clocks and geometry expectations explicitly. Do not weaken their gameplay assertions.

The future two-line prompt is a rendering contract. The current generator cannot produce ranked questions. Its layout fixture does not count as installed-play acceptance evidence.

## Verification

Before implementation, have the orchestrator capture the independent baseline. Use the existing Docket item and one development worktree. Run `docket guide` before the first item write, claim the item through Docket, and release the claim when finished.

From the repository root with Node 22, run the documented fast gate.

```powershell
npm ci
npm run lint
npm run format:check
npm run check:unused
npm test
dk check
```

Run Android verification **on ANU only**.

1. Submit `anu_sync` and await success through `anu_job`.
2. Submit `fastCheck` through `anu_run` and await success. Confirm Kotlin compilation, Android lint and JVM/Robolectric results.
3. Submit `androidDebug` through `anu_run` and await success.
4. Verify the synchronized revision, reports under `src/android/app/build/test-results` and `build/reports`, and the APK under `build/outputs/apk/debug`.
5. Repeat the Android gate against the integration revision if it differs materially from the tested candidate.

Run no builds, Gradle, emulator or windowed tests on Valhalla. The committed mockups need no regeneration.

On the installed candidate, smoke-test a complete patrol, first-try and corrected answers, timeout, second miss, restart, pause, replay, switching pilots and Motion OFF. Check the hub, locker and pause screen retain their existing appearance and controls.

### Release

1. After review, green checks and validator PASS, push the reviewed main revision and its matching `v0.1.7` tag.
2. Await the **Android release** workflow on the self-hosted ANU `astro-math-ci` runner. Verify the main ancestry, tag version, fast gate, unsigned release APK, run-specific provenance and draft assets.
3. Have the supervisor review the tagged publisher and invoke `sign_android_release_profile` with profile `astro-math`, tag `v0.1.7` and the successful numeric `runId`.
4. Verify the published `math-hyperdrive.apk` against `SHA256SUMS`, package `com.dirtyredz.astromath.debug`, version 0.1.7/code 8, minSdk 28, v3 signature, certificate pin in `src/android/releases/signing-certificate.json` and retained predecessor lineage.
5. Verify an in-place signed upgrade from v0.1.6 on ANU using existing pilots, saved scores and Motion preferences. Confirm the cockpit and one full saved patrol after upgrade. Record the owner-device installation check separately.

A `.dev` debug installation cannot establish signed-release upgrade compatibility.

## Validation

The independent `validator` under `agents/validator.md` owns all measurements. The orchestrator records the baseline **before developer dispatch** against the unmodified pre-change main HEAD, currently `a360f63d2a15ff1fc25927bb696c6b2bb327b71c`, or its later pre-implementation successor.

### Common method

Use the existing v0.1.6 validator's ANU emulator recipe from `~/projects/.worktrees/astro-math/validation-b3f91cb/` as setup guidance. Build or obtain revision-verified debug APKs through the documented ANU gate. Record both full SHAs and APK hashes.

Use one otherwise idle ANU Android 16/API 36 x86_64 AVD, SwiftShader, two vCPUs, 2,048 MiB RAM. Drive it remotely through the existing SSH/ADB procedure, one heavy process at a time.

| Configuration | Resolution and density |
|---|---|
| Phone | 824 × 1,830 at 320 dpi |
| Compact | 720 × 1,600 at 320 dpi |
| Portrait board | 1,080 × 1,920 at 160 dpi |

Use fresh offline Guest play and the real Locker controls, starting with Grade 1 and then Grade 5. Read and solve displayed questions independently. Use external taps and timestamped recordings. Capture native-resolution stills and decode presentation timestamps from the recordings. Normalize comparisons to the actual safe content rectangle.

Use the same driver, configuration, warm-up and measurement definitions on both SHAs. Report capture gaps, environment differences and missing observations. Do not use mockup exports, engine state, fabricated saves or generator metadata as acceptance evidence. Preserve recordings, frame samples, commands and raw measurements.

### V1 — Cockpit appearance and instrumentation, asks 1–4

- **Claim:** The installed game presents the approved unobstructed windscreen, borderless rocks and integrated working console.
- **Metric:** Number of outlined rocks, ENERGY gauges, grips, misplaced instruments, clipped labels, obscured targets and incorrect instrument values. Measure ready target centres and deck height in normalized logical units.
- **Method:** Capture real AIM, correct burst, incoming preview, miss, impact, correction and Motion OFF states on all three configurations. Compare with the corresponding Review 07 stills. Inspect enlarged rock edges, deck framing and typography. Earn 10 points, lose a shield, correct the question, finish a patrol and change grade through the Locker. Confirm displayed values against the visible outcomes.
- **Runs:** One complete deterministic inspection per SHA, configuration and motion mode.
- **Target:** Zero outer blue/black strokes or circular backing rings, zero ENERGY gauges and zero grips. Score, shields and genuine level information occupy the same console. No clipping, obscured answers or misplaced actionable controls. Ready centres and deck boundary within 8 logical units of approved geometry. Score and shield values match every observed event.
- **Baseline:** pending

### V2 — Forward movement and changing scenery, ask 5

- **Claim:** Every advance feels like travelling to another view of space, with a continuous transition between the two scenes.
- **Metric:** Changed planetary compositions per five question advances, displacement of tracked scenery in logical units, visible intermediate transition frames and unintended scene resets.
- **Method:** Record a complete first-try patrol on each configuration. For all five boundaries retain the last old scene, burst, approximately 540 ms, 850 ms, 1,000 ms and first ready frame. Track a recognizable planet limb or moon independently of stars, streaks and targets. Compare the settled scenery to the following transition's departure. Repeat through a revealed question. With Motion OFF compare adjacent settled scenes and two frames five seconds apart during AIM.
- **Runs:** Three complete patrols per SHA and configuration for motion measurements. One deterministic reveal and OFF traversal per SHA and configuration.
- **Target:** Five visibly different adjacent compositions out of five. Each animated transition shows an identifiable planet moving at least 40 logical units or visibly passing out of frame, with a different arriving composition and at least three distinct intermediate scenery positions. Zero resets to the preceding scene at settlement. Motion OFF changes scenery by a cut and has no continuous drift.
- **Baseline:** pending

### V3 — Arrival, input and full answer time, ask 6

- **Claim:** Each incoming field visibly travels from the distance and settles before the child spends any answering time.
- **Metric:** Arrival duration, target width as a percentage of settled width, first ready frame, first accepted shot, active milliseconds from settlement to timeout and premature accepted taps.
- **Method:** Record Play, correct advance, corrected advance, retry, Continue and automatic restart. Use the first simultaneous burst as JUMP time zero. Track the same numbered target's width and position over consecutive frames. In separate trials tap an incoming target before settlement, hold across settlement, then make a fresh tap. Allow a settled question to expire untouched. Repeat with a five-second pause during arrival and during AIM. Repeat with Motion OFF. On the baseline, measure the equivalent existing wave and timeout even where the new timer label is absent.
- **Runs:** Three timed observations per SHA, configuration and motion mode for ordinary advancement and expiry. One deterministic traversal per SHA of each additional entry and interrupted-input path.
- **Target:** Animated JUMP settles at 1,100 ms within two captured frame intervals. Incoming scale is 20–40% around 850 ms and 75–92% around 1,000 ms, reaching full size without a discontinuity. Standalone arrival lasts 390 ms within two frames. No early countdown or accepted gesture. AIM opens with 25 seconds and expires after 25,000 active ms within two captured frame intervals. Motion OFF holds solved feedback for 360 ms within two frames, followed by an immediate settled field. Pauses consume zero active time.
- **Baseline:** pending

### V4 — Missed-shot and patrol regression guards

- **Claim:** The redesign preserves the shipped missed-shot, teaching, scoring and restart behaviour.
- **Metric:** Bolt intersections, milliseconds to impact, shields lost, points awarded, completed saves and unintended restarts.
- **Method:** Record actual wrong answers targeting each position, a corrected retry, two consecutive misses, untouched expiry, a third impact and a perfect patrol. Inspect consecutive frames of the beam and the selected number from launch to impact. Repeat with Motion OFF and confirm the saved result after reopening.
- **Runs:** One deterministic traversal of every path per SHA, configuration and motion mode. Three timed misses per SHA and motion mode.
- **Target:** The bolt passes clear of every intact rock. The selected rock hits after approximately 1,600 ms from first draw at normal cadence, comprising 1,000 ms of shot and 600 ms of approach, within two recorded frames. OFF shows a still miss for 900 ms before impact. Exactly one shield disappears at impact. Expiry has no bolt. Corrections earn zero, six first hits earn 60, the third impact restarts after 1,500 active ms and only completed patrols save. No crash or duplicate advancement.
- **Baseline:** pending

### V5 — Frame pacing, asks 5–6

- **Claim:** The added depth and fly-in animate smoothly without introducing visible stalls.
- **Metric:** Per-run janky-frame percentage, p95 completed-frame duration in milliseconds, maximum consecutive frame interval and stalls exceeding 100 ms during flight transitions.
- **Method:** On each configuration, warm up with one patrol. Disable screen recording and screenshot polling for measured runs. Confirm and record the emulator refresh rate. Reset Android graphics statistics with `adb -s <serial> shell dumpsys gfxinfo com.dirtyredz.astromath.dev reset`. Play a six-question Motion ON patrol with consistent two-second AIM holds. Collect `adb -s <serial> shell dumpsys gfxinfo com.dirtyredz.astromath.dev framestats` immediately after each transition so the rolling frame buffer covers the animation, plus the aggregate summary before leaving flight. Retain raw timestamps, deduplicate overlapping samples, exclude flagged invalid frames and calculate durations from intended vsync to frame completion. Match the baseline's interaction cadence. Use an independent ANU FrameTimeline trace if the emulator's graphics counters cannot establish transition pacing.
- **Runs:** Three measured patrols per SHA per configuration, separate from recorded visual runs. Report each value, median and range.
- **Target:** At 60 Hz, median transition p95 frame duration at most 33.4 ms, zero transition stalls over 100 ms, and median janky-frame percentage no more than two percentage points above the matched baseline. Report normalized refresh-period equivalents if the AVD cannot hold 60 Hz. Treat missing or unreliable pacing evidence as INCONCLUSIVE. These are emulator release guards. The separate physical-device 5% target remains with `dk-55a7241f`.
- **Baseline:** pending

Evaluate the visual improvements against the actual baseline. Timing, scoring, missed-shot and frame-pacing requirements are preservation guards where the baseline already complies. Report the before/after values individually and distinguish preserved behaviour from measured improvements.

## Docs

| Document | Update |
|---|---|
| `STRUCTURE.md` | Record responsive flight geometry, cockpit scenery, shot timing and shot artwork under their existing source homes. |
| `docs/ARCHITECTURE.md` | Describe standalone arrival, ordinary and revealed-question advancement, shared projection, scene continuity, score presentation and AIM-only timing. Remove the obsolete energy update. |
| `docs/DECISIONS.md` | Record Review 07 approval, removal of grips and energy, integrated instruments and the settled-before-timing rule. |
| `docs/FEATURES.md` | Replace twin handles, sliding sums and cockpit crew wording with the approved console, forward flight, current level and Motion OFF behaviour. |
| `docs/GOTCHAS.md` | Replace the fixed-height cockpit assumption with uniform responsive geometry. Document all-rock bolt clearance, stale-gesture rejection, arrival timing and reduced-motion cuts. |

The existing Features and Roadmap wording about S2-P awaiting initial Android validation predates the published releases documented in the handoffs. Correct directly affected feature wording without claiming outstanding owner-device checks have passed.

## Open questions / assumptions

| Topic | Planning assumption |
|---|---|
| Approval | All six asks are kept. The later mockup approval supersedes the item's earlier uncertainty about ENERGY and hands. No further design approval is required for those removals. |
| Level | The current selected school grade supplies the console's level value until ranks ship. Do not display fictional earned ranks, progression or the mockup's 21.1-second deadline. |
| First entry and retry | The preview specifies between-question motion only. Reuse its 390 ms incoming portion for launch, retry and restart so Motion ON never introduces a fresh field already in place. |
| Active approach | Preserve slow growth after settlement using the conservative C1 bounds. The approved ready geometry takes precedence over the previous smaller starting positions. |
| Scenery | The preview loops one transition. Extend it deterministically across all five question advances, preserving the first approved passage exactly. |
| Reduced motion | Respect the existing shared device preference and its pause-screen switch. No settings-page work or new preference is included. |
| Scope | `dk-6381d76f`, `dk-f987fad0`, curriculum changes, new sounds, music, accounts, storage changes and a renderer rewrite remain outside v0.1.7. |
| Validation thresholds | The proposed emulator tolerances and pacing limits are engineering acceptance targets. They await independent baseline measurement. |
| Planning environment | Read-only inspection only. No build, test, installation, release or item write was performed. `dk show --json` and filtered `dk list --json` returned `DOCKET_NOT_A_REPO` in this sandbox. The authoritative item body and recorded approval were read directly. |