# Math Hyperdrive — earned ranks, K–12 and asteroid difficulty (dk-f987fad0)

## Owner asks (verbatim)

| # | Owner's words (verbatim, with source) | Slice | Real-data acceptance check | Status |
|---|---|---|---|---|
| 1 | "there is also only 6 levels, we need much more and everyone should start as a cadet (kinderkarten) and after x amount of math questions completed you can move up to the next level which raises your rank (grade)" - owner, relayed by Skippy, 2026-12-25, `docs/items/dk-f987fad0.md` | R1–R7 | Create two pilots on the installed app. Complete six patrols with one, switch pilots and restart offline. Confirm independent Cadet starts, promotion at 36 questions and Grade 1 at 144. Continue through all 52 ranks using earned completions. | kept |
| 2 | "Higher grades should have a mix of the stuff beneath you, and the next level shouldent all be a tougher question it should all grade upwards on a curve." - owner, relayed by Skippy, 2026-12-25, `docs/items/dk-f987fad0.md` | R2–R4, R7 | Record actual questions across consecutive promotions. Independently classify their operations, operands and difficulty. Verify two review slots, gradual introduction of harder questions and continuity at every rank boundary. | kept |
| 3 | "Higher than grade 5" - owner, Mailbox answer 2026-12-25, operation `5e5a93a2` | R2–R4, R7 | Earn Grade 6 through installed play. Complete patrols using the new question families and inspect their worked corrections. | kept |
| 4 | "12th grade, you can also add faster astroids to increase difficulty" - owner's note, Mailbox answer 2026-12-25, operation `5e5a93a2` | R1–R5, R7 | Earn Grade 12, solve representative senior-level questions and complete the final rank. Measure actual approach durations at progressively higher ranks, including review questions, complex prompts and Motion OFF. | kept |
| 5 | "More (slower promotion)" - owner, Mailbox answer 2026-12-25, operation `5e5a93a2`, responding to 18 completed questions per rank | R1, R2, R6, R7 | Complete three patrols and confirm the pilot remains Cadet I at 18/36. Complete three more and confirm promotion. Time actual family play through a rank and a grade. | kept |
| 6 | "Yes, everyone starts at Cadet" - owner, Mailbox answer 2026-12-25, operation `5e5a93a2` | R1, R6, R7 | Upgrade populated installations with multiple pilots, including a Grade 5 pilot. Confirm every pilot starts at Cadet I with zero ranked credit while identity, appearance, historical grades and previous scores survive. | kept |

## Chosen scope

Status: approved by the owner 2026-12-25 (Mailbox operation 61194c7f): all grades in one release, fraction
answers later. The seeded-database pass for grades 6–12 is still not approved. Nothing here is built. Where this section differs from the plan below,
this section wins. Build order: after v0.1.6 and the cockpit redesign (dk-752c267f); ranks are drawn and
built on the redesigned cockpit.

| Item | Decision | Why |
| --- | --- | --- |
| 52 ranks K–12, four per grade, 36 completed questions per rank, no accuracy gate | Kept | Owner asks 1, 3 and 5. |
| Review slots 1 and 4, the 0/0/1/3/4/4 schedule, older-grade rotation by saved patrol ordinal | Kept | Owner ask 2. |
| Speed: `max(20000, 25000 - 100*(level-1))` ms in `approachDuration`; per-family time floors | Formula kept, floors cut | Owner ask 4. Add one floor only if family play shows a problem. |
| All answers stay whole numbers (percent, unit rate, signed, roots, equations, functions, powers, logs); no fraction answers, no `Answer` type | Fraction answers deferred | Keeps `RunEngine` and the drawing as they are. |
| One family template per grade band for 6–12 (four quadratic forms and proportional/affine merged; sequence, shifted log, scaled exponential, fractional rate and fraction division dropped) | Cut variety | Still reaches Grade 12 with real skills. |
| Dot corrections for small sums; one text worked-steps view for the rest | Graphic views deferred | Judge it at mockup approval. |
| No schema change: ranked play is `RULES = 2`, progress is 6 × that pilot's rules-2 receipts; pin the v1 import to rules 1; stop writing `pilot.grade` | Kept, simplified | Everyone starts at Cadet with no migration; old scores stay. |
| Old scores as one flat "before ranks" list; no grade browser, ladder screen or release-ceiling machinery | Cut | Not asked for. |
| About 3–4 new files, split only when one grows | Cut extractions | The files touched are small. |
| Mockups: hub with meter, locker without grade picker, grade promotion, final rank, longest-prompt cockpit (also 360 wide), worked steps; phone and board | Cut to key states | One round together with the cockpit redesign. |
| Tests: ladder boundaries, every rank over seeds, speed formula, SQLite upgrade and 312 saved patrols, existing tests adapted | Kept, folded | |
| Validator: in-place upgrade from the installed release; earned play to 36 and 144 questions with two pilots and an offline restart; timeout timing at levels 1 and 52; one Grade 6–12 pass on a seeded emulator database; one run each | Trimmed, needs owner OK for the seeded pass | The full 312-patrol play-through is 5–9 hours and the JVM test covers reachability. |
| One release, K–12 together | Owner decided: "No, all at once" | Replaces the proposed two-part release. |

Evidence: owner asks 1, 2, 5 and 6 need earned play on the installed app (to 36 and 144 questions). Asks 3 and 4
above Grade 5 use the seeded emulator database and the 312-patrol JVM test instead, only if the owner approves;
without that approval their earned-play checks in the table and Validation section stand.

Slices: (1) mockups and owner approval; (2) ladder, curriculum and speed; (3) earned play, records and
persistence; (4) Grades 6–12. Validation below applies only as trimmed in this table.

## Goal

Give every local pilot **52 earned ranks from Kindergarten through Grade 12**, four ranks per grade, with promotion every **36 completed questions**. Introduce harder arithmetic gradually, revisit earlier skills, and shorten asteroid approaches within question-specific reading and computation limits.

Keep Sum Patrol an original, offline, six-question Android arcade game with three tappable answers, worked corrections, one-tap Play and portrait layouts for phones and the mounted board.

Diagnosis: none (planned progression and difficulty feature, `dk-f987fad0`).

## Placement

`A/` means `src/android/app/src/main/kotlin/com/dirtyredz/astromath/`. `T/` means the matching package under `src/android/app/src/test/kotlin/`. Brace groups enumerate individual files.

### Progression and curriculum

| Path | Responsibility and extraction |
|---|---|
| `A/game/RankCatalog.kt` | Ordered rank titles, grade mapping, four ranks per grade and shared promotion constants. Single authority for the ladder. |
| `A/game/RankProgress.kt` | Pure completed-question arithmetic, rank position, meter, promotion boundaries and final-rank practice. |
| `A/math/Problem.kt` | Extract `Problem` and `Op` from `ProblemGenerator.kt`. Define immutable question families, structured operands, exact answer identity and choices. |
| `A/math/Answer.kt` | Small exact numeric value supporting integers and reduced fractions. Own normalization, equality and compact display values. |
| `A/math/ArithmeticCurriculum.kt` | Kindergarten–Grade 5 operand bounds, operation families and prerequisite bridges. |
| `A/math/MiddleSchoolCurriculum.kt` | Grades 6–8 ratios, percentages, signed arithmetic and equations. |
| `A/math/HighSchoolCurriculum.kt` | Grades 9–12 numeric function evaluation, powers and inverse questions. |
| `A/math/PatrolMix.kt` | Ordered six-slot prescriptions, review rotation and progression schedule. Independent of random sampling. |
| `A/math/ProblemGenerator.kt` | Sample prescribed families, enforce prompt uniqueness and assemble the ordered patrol. Retain injectable randomness. |
| `A/math/AnswerChoices.kt` | Generate bounded, distinct distractors appropriate to each family and shuffle target positions. |
| `A/game/RunEngine.kt` | Replace integer-only submitted answers and wrong-answer storage with exact numeric values. Preserve attempt, scoring and restart rules. |

### Cockpit and teaching

| Path | Responsibility and extraction |
|---|---|
| `A/cockpit/ApproachTiming.kt` | Pure rank-based approach duration and question-family floors. Extract `approachDuration` from `CockpitEngine.kt`. |
| `A/cockpit/CockpitEngine.kt` | Freeze the duration for each AIM attempt, handle expiry and preserve the landed missed-shot state machine. |
| `A/cockpit/QuestionDisplay.kt` | Format structured questions, solved equations, target labels and spoken equivalents consistently. |
| `A/cockpit/AnswerArt.kt` | Shared measured rendering for signed integers and stacked fractions. Extract numeric drawing from `AsteroidArt.kt` and `TargetArt.kt`. |
| `A/cockpit/{AsteroidArt,TargetArt}.kt` | Retain asteroid, missed-shot and reveal-pod art. Delegate answer drawing. |
| `A/cockpit/jump/JumpArt.kt` | Render the next question's typed choices during the incoming preview. |
| `A/cockpit/Dashboard.kt` | Replace the fixed integer equation treatment with compact and two-line prompt layouts. |
| `A/cockpit/{FlightCanvas,CockpitScreen}.kt` | Place the extended prompt when needed, route corrections and expose accurate question, choice and timing descriptions. |
| `A/learning/CorrectionView.kt` | Retain the correction panel, feedback heading, solved question and reveal treatment. Dispatch the appropriate teaching view. |
| `A/learning/ArithmeticCorrection.kt` | Extract existing dot, crossing-out and array illustrations. Add bounded place-value and partial-product explanations. |
| `A/learning/MiddleSchoolCorrection.kt` | Ratio strips, fractional units, percentage decomposition, signed number lines and equation balancing. |
| `A/learning/HighSchoolCorrection.kt` | Substitution, ordered evaluation, powers and inverse-operation explanations. |
| `A/learning/WorkedSteps.kt` | Pure arithmetic for the intermediate values used by the new teaching views and their tests. |

Keep `FlightGeometry.kt`, `cockpit/Miss.kt`, `cockpit/jump/Jump.kt`, audio and appearance artwork unchanged unless integration exposes a concrete contract mismatch. Drawing and touch continue to share `FlightGeometry`.

### Profiles, persistence and presentation

| Path | Responsibility and extraction |
|---|---|
| `A/players/{Player,Cadet}.kt` | Player owns earned progress and optional historical grade. Cadet becomes appearance only. |
| `A/session/RecordKey.kt` | Typed grade, activity, mission and rules identity shared by score reads and writes. |
| `A/session/PatrolLaunch.kt` | Extract immutable launch identity from `RunCommit.kt`. Freeze pilot, progress, grade, rules and UUID. |
| `A/session/RunCommit.kt` | Pending score, original committed outcome and refreshed session result. |
| `A/session/PlayerSession.kt` | Roster, earned progress, keyed records, duplicate-name handling and display-safe best values. |
| `A/session/PlayerStore.kt` | Extract the session-facing persistence contract from `GameDatabase.kt`. |
| `A/session/GameViewModel.kt` | Coordinate launching, selection, records navigation, save retry and committed session refresh. |
| `A/storage/GameDatabase.kt` | SQLite lifecycle, transaction ownership, device preferences and profile operations. |
| `A/storage/DatabaseUpgrades.kt` | Extract schema creation and ordered upgrades, including historical record identifiers. |
| `A/storage/PatrolRecords.kt` | Extract receipt insertion, progress aggregation, duplicate resolution and best comparisons within the owning transaction. |
| `A/players/{Locker,Customize,PlayerEditor,PlayerPicker,PilotSheet}.kt` | Read-only earned identity, appearance editing, roster presentation and accessible labels. Remove grade selection. |
| `A/players/RankDisplay.kt` | Shared rank labels, spoken descriptions and progress meter. |
| `A/hub/ShipHub.kt` | Active rank, grade and remaining questions alongside immediate Play. |
| `A/results/{Results,DeviceBests,MissionLabel}.kt` | Debrief, ranked and historical records, and the mission label extracted from `PlayerPicker.kt`. |
| `A/MathApp.kt` | Route the separated records screen and retain pending-save identity and navigation locks. |

### Review assets and documentation

| Path | Responsibility |
|---|---|
| `docs/mockups/ranks.mjs` | Revise the existing rank proposal from `work/dk-f987fad0/smock`, including meter, titles, transitions and final state. |
| `docs/mockups/rank-flight.mjs` | New review sheets for extended questions, targets, timing and teaching views. |
| `docs/mockups/{customize,players,export}.mjs` | Retain the shared appearance and badge exports from the mockup branch. Register revised sheets and compact coverage in the existing exporter. |
| `docs/mockups/{README.md,index.html}` and `docs/mockups/{phone,board,compact}-ranks-<view>.{html,png}` | Gallery instructions and regenerated review frames. |
| `T/` files listed under Tests | Mirror each changed responsibility. |
| `STRUCTURE.md`, `docs/{ARCHITECTURE,DECISIONS,FEATURES,GOTCHAS,ROADMAP}.md`, `docs/plans/astro-math-s2.md` | Living design, migration and sequencing decisions described under Docs. |

The curriculum splits by school stage because its generation and teaching rules differ materially. Keep a small closed set of question families. A general expression parser, symbolic algebra engine, new rendering framework or dependency would add unnecessary complexity.

Keep individual code files below approximately 800 lines. Split a curriculum file by mathematical responsibility if its finite families and bounds approach that limit.

## Sequence

### R1 — Refresh the review gallery and obtain approval — essential

After trimming and Chosen scope approval, incorporate the mockup work from `work/dk-f987fad0/smock` (`d41caab`). The published draft contains the superseded K–5 ladder and 18-question meter.

Coordinate against the landed `dk-ac61970e` missed-shot implementation before drawing cockpit states. Its branch currently contains the v0.1.6 version bump at `b3f91cb`. Use the actual landed revision for implementation and validation.

Obtain owner approval for the revised visual states before implementing their application UI.

| View | Required revision or addition |
|---|---|
| `new` | Guest and newly added pilot at Cadet I, Level 1 of 52, Kindergarten, 0/36, immediate Play. |
| `hub` | Returning Navigator III, Level 11 of 52, Grade 2, 30/36 and six remaining. Include a long upper-grade title. |
| `customize` | Read-only earned identity, appearance controls without grade selection and unchanged shared switches. Show the actual separate locker and customization routes. |
| `promotion` | Cadet I → Cadet II after 36 questions. Meter resets to 0/36. |
| `grade` | Cadet IV → Scout I after 144 questions. Kindergarten best retained and Grade 1 replay identified. |
| `history` | Upgraded pilot, 0/36 ranked progress, old selected grade and accessible earlier scores. Match actual records navigation. |
| `final` | Grade 12, Level 52 of 52, all ranks complete after 1,872 questions, continued practice. |
| `roster` | Multiple pilots at different ranks, including identical names and pictures, active identity and Fly shortcut. |
| `results` | Ordinary saved patrol, six questions credited, personal best and updated rank progress. |
| `upper-grade` | Grade 5 → Grade 6 and Grade 11 → Grade 12 transitions. Check the longest titles and replay labels. |
| `records` | Ranked grade browser, earlier-records browser, missing scores and empty states. |
| `failed` | Pilot and score retained, advancement pending and Retry save. |
| `flight-integer` | Three-digit targets, longest elementary equation and the faster approach at an earned upper rank. |
| `flight-fraction` | Three stacked fractional choices and a unit-rate question. |
| `flight-signed` | Negative targets with clear minus signs and a signed-number explanation. |
| `flight-equation` | Equation with an unknown, worked balancing steps and solved result. |
| `flight-function` | Two-line function prompt, exponent rendering and substitution steps. |
| `flight-inverse` | Exact logarithm or missing exponent, its inverse explanation and final answer. |
| `flight-feedback` | Wrong shot, impact, timeout, retry, reveal and Motion OFF treatments using extended answers. |

Redraw all ladder-dependent sheets, gallery captions, meter geometry and README examples. A 36-question meter should use **six patrol-sized segments** with an explicit numerical count and remaining-question label. Avoid 36 tiny cells.

Produce every view at **412 × 915 phone** and **1080 × 1920 portrait board**. Include **360 × 800 compact** versions for the roster, locker, customization, debrief, history, longest rank label and each new cockpit layout.

Preserve gallery anchors `#s11` through `#s14`. Continue using the standard exporter. The existing rank branch already registers its gallery without a dedicated `--ranks` mode.

Review actual target sizes, long names, spoken equivalents, Motion OFF and standing reach on the board. These are portrait client views. Family HQ remains S3.

### R2 — Define earned progression and the review curve — essential

Build and test the pure ladder before connecting it to saved play.

#### Rank ladder

Each title has four distinct ranks, I through IV. Level numbering is one-based. The grade and entry count below are derived from the same ordered catalog.

| Levels | Rank title | Grade | Questions at entry |
|---|---|---|---:|
| 1–4 | Cadet | Kindergarten | 0 |
| 5–8 | Scout | 1 | 144 |
| 9–12 | Navigator | 2 | 288 |
| 13–16 | Pilot | 3 | 432 |
| 17–20 | Captain | 4 | 576 |
| 21–24 | Commander | 5 | 720 |
| 25–28 | Explorer | 6 | 864 |
| 29–32 | Ranger | 7 | 1,008 |
| 33–36 | Pathfinder | 8 | 1,152 |
| 37–40 | Star Marshal | 9 | 1,296 |
| 41–44 | Commodore | 10 | 1,440 |
| 45–48 | Admiral | 11 | 1,584 |
| 49–52 | Fleet Admiral | 12 | 1,728 |

**Promotion rule.** Recommend 36 completed questions per rank, six saved six-question patrols. Four ranks require 144 questions or 24 patrols per grade.

Fleet Admiral IV begins at 1,836 questions. The ladder completes at 1,872 questions, equivalent to 312 saved patrols. Continue recording completions and bests thereafter without wrapping, demotion or another unlock.

**Pacing rationale.** The owner requested slower promotion without specifying a number. Thirty-six doubles the previous proposal, divides evenly into existing saves and gives six separate patrols over which a new skill can appear gradually.

| Milestone | Saved patrols | Completed questions | Estimated active session time |
|---|---:|---:|---:|
| First promotion | 6 | 36 | 6–10 minutes |
| One school grade | 24 | 144 | 24–40 minutes |
| Enter Grade 6 | 144 | 864 | 2.4–4 hours |
| Enter Grade 12 | 288 | 1,728 | 4.8–8 hours |
| Complete the ladder | 312 | 1,872 | 5.2–8.7 hours |

These are planning estimates, pending family play. Assume roughly 6–12 seconds to read, calculate and tap each question, about eight seconds of correct-shot and inter-wave transitions per patrol, and approximately 15–20 seconds for occasional corrections, results and replay. Allow about 60–100 seconds per saved patrol. Repeated shield losses, extended teaching and breaks increase elapsed time.

Count each resolved question in a successfully saved patrol, including corrected answers and Continue after reveal. First-try accuracy continues to determine points and personal bests. There is no accuracy gate or demotion.

An abandoned patrol, automatic restart or failed transaction earns no progress. A successful save retry earns credit exactly once. The tradeoff is that partial patrols do not fill the meter.

#### Review allocation

Every higher-grade patrol reserves positions **1 and 4** for familiar material. Positions 2, 3, 5 and 6 carry the progression.

- Kindergarten uses two familiar questions from material already introduced, starting with small addition.
- Grade 1 uses two Kindergarten questions.
- Grades 2–12 use one previous-grade question and one rotating question from all older grades. Complete the older-grade cycle before repeating it.
- Rotate previous-grade material within already introduced bands. Prefer a related fact when a new operation arrives.
- Use the saved patrol ordinal for rotation. Reopening, abandoning or restarting cannot advance it.

The four progression slots move between the preceding rank's destination band and the current rank's destination band. At a grade boundary, the previous grade's final destination remains the opening band.

| Patrol within rank | Review | Opening band | Destination band |
|---|---:|---:|---:|
| 1 | 2 | 4 | 0 |
| 2 | 2 | 4 | 0 |
| 3 | 2 | 3 | 1 |
| 4 | 2 | 1 | 3 |
| 5 | 2 | 0 | 4 |
| 6 | 2 | 0 | 4 |

Use the fixed **0/0/1/3/4/4** destination schedule. It provides a gentle introduction, a concentrated middle transition and two consolidation patrols without floating-point curve calculations.

For patrol three, put the new question in the last progression slot. For patrol four, retain the opening question in the first progression slot. Keep the review positions fixed.

The first two patrols following promotion therefore preserve the preceding challenge band. One-third of every higher-grade patrol remains explicit review, even after the new family is fully introduced.

At ladder completion, continue the final destination band with both review slots and ongoing rotation.

### R3 — Build the exact question contract and elementary curriculum — essential

Extract the existing integer arithmetic model before adding new families. Update `RunEngine`, the generator and existing model consumers together so the project remains compilable.

#### Answer contract

Retain three tappable numeric targets and the current direct-tap interaction.

- Represent each answer as an integer numerator and positive integer denominator. Integers use denominator one.
- Reduce fractions using integer arithmetic. Normalize signs and zero.
- Compare normalized values for correctness and distractor uniqueness.
- Preserve `null` as timeout. A negative answer and zero are valid answers.
- Keep expressions, unknowns and function notation in the prompt. All targets remain numeric.
- Represent mathematical structure through explicit question families and bounded integer operands. Build prompts and worked steps from that structure.
- Use exact division where an integer is required. Construct problems from valid factors or solutions. Avoid floating-point answer comparisons, arbitrary expression evaluation and decimal rounding.

For the selected families, constrain displayed fractions to positive proper fractions with single-digit numerators and denominators. Constrain signed answers to −99 through 99 and nonnegative integer answers to 999. Bound intermediates explicitly within each family.

`RunEngine` continues to own attempt state, six-question resolution, first-hit scoring and restart. The generator owns mathematical validity.

#### Curriculum benchmark

Use the [Common Core State Standards for Mathematics](https://www.thecorestandards.org/wp-content/uploads/Math_Standards.pdf) as the primary curriculum reference. This game practices selected fluency skills.

| Product | Published progression behaviour | Application to Math Hyperdrive |
|---|---|---|
| [XtraMath](https://home.xtramath.org/support/how-does-a-student-achieve-a-fluency-score-of-100) | Tracks fluency across individual facts within an operation. | Make progress and skill families visible. Keep rank advancement completion-based as requested. |
| [Khan Academy](https://support.khanacademy.org/hc/en-us/articles/5548760867853--How-do-Khan-Academy-s-Mastery-levels-work) | Uses accuracy-sensitive mastery levels. Its [Mastery Challenges](https://support.khanacademy.org/hc/en-us/articles/360037494231-What-are-Mastery-Challenges) revisit previously learned skills. | Retain automatic review throughout the ladder and separate achievement feedback from earned rank. |

These products support the use of explicit milestones and recurring review. The proposed thresholds, allocation and asteroid timings are Math Hyperdrive design choices. Their internal selection algorithms and comparable installed-app pacing have not been established.

#### Kindergarten through Grade 5

Each row defines four successive destination bands, corresponding to ranks I–IV.

| Grade | Standards | Destination bands I–IV | Answers and worked correction |
|---|---|---|---|
| K | K.OA.A.2, K.OA.A.5 | Addition through 5, subtraction within 5, mixed facts through 8, mixed facts through 10. Entry uses addition through 4. | Nonnegative integers. Join two dot groups or cross out the removed dots. |
| 1 | 1.OA.C.6 | Sums and differences through 12, 15, 18 and 20. Introduce crossing ten gradually. | Nonnegative integers. Ten-frame grouping and the remaining units. |
| 2 | 2.NBT.B.5 | Through 30 without regrouping, through 50 with regrouping, through 75, through 100. | Nonnegative integers. Separate tens and ones, show the exchange and recombine. |
| 3 | 3.OA.C.7 | Multiplication by 2/5, related exact division, factors 3/4, remaining single-digit facts and inverses. | Integers. Equal rows or sharing arrays with the matching inverse fact. |
| 4 | 4.NBT.B.5–6 | Multiply 11–19 by 2–5, then 6–9, followed by corresponding exact division using smaller and larger divisors. | Integers. Split tens and ones into partial products. Reverse the grouping for division. |
| 5 | 5.NBT.B.5–6 | Exact division by 10–12, then 13–19, multiply two-digit numbers beginning with a factor of 10, then factors 11–12 by 11–16. | Integers. Show the matching factor pair or tens-and-ones decomposition and partial products. |

Keep elementary teaching totals at or below 198. Use arrays only while individual dots remain legible. Switch to place-value groups and partial products for larger questions. Handle zero without constructing a zero-column array.

Introduce one substantial change at a time. Use doubles before multiplication by two, matching multiplication before division and known factor pairs before larger products.

#### Finite generation

Replace the existing unbounded uniqueness loop and final whole-patrol shuffle.

1. Obtain the six prescribed families from `PatrolMix`.
2. Select legal operands from bounded ranges or compact precomputed factor lists.
3. Reject duplicate visible prompts within the six questions.
4. Use deterministic bounded fallback within the prescribed family when randomized selection exhausts its attempts.
5. Construct three distinct normalized answers, exactly one correct. Shuffle answer positions.
6. Preserve the question order and frozen list for the entire launch.

Each destination and opening family must have sufficient distinct prompts for its maximum simultaneous occupancy, including overlapping review requirements. Test this explicitly. Avoid constructing a large Cartesian product on the launch path.

### R4 — Extend the curriculum and worked teaching through Grade 12 — essential

Build the middle-school and high-school families separately against the R3 contract. Integrate each family's prompt, distractors, worked explanation and timing classification together.

The [Common Core high-school standards](https://www.thecorestandards.org/wp-content/uploads/Math_Standards.pdf#page=58) organize mathematics by conceptual category. The Grade 9–12 ordering below is a proposed game progression. It does not represent an official year-by-year Common Core sequence.

#### Grades 6–8

| Grade | Standards | Destination bands I–IV | Target format |
|---|---|---|---|
| 6 | 6.RP.A.2, 6.RP.A.3a–c, 6.NS.A.1 | Whole-number unit rates, fractional unit rates, benchmark percentages, exact fraction division. | Integers or reduced proper fractions. |
| 7 | 7.NS.A.1b–d, 7.NS.A.2a–c | Signed addition, subtraction including negatives, signed multiplication, exact signed division. | Signed integers. |
| 8 | 8.EE.A.2, 8.EE.C.7b | Perfect-square roots, one-step linear equations, two-step linear equations, distributive equations. | Integer values of the requested root or unknown. |

| Family | Bounded question example | Worked correction |
|---|---|---|
| Whole-number unit rate | 24 km in 4 h. How many km in 1 h? | Divide 24 into four equal sections. Highlight one section and show 24 ÷ 4 = 6. |
| Fractional unit rate | 3 km in 4 h. How many km in 1 h? | Divide three unit strips into quarters. Show one hour receives three quarters, giving 3/4. |
| Percentage | 25% of 48 | Convert 25% to one quarter, split 48 into four groups and identify 12. |
| Fraction division | 1/4 ÷ 1/2 | Show a half-unit strip and how much of it a quarter occupies. Follow with reciprocal multiplication and reduction to 1/2. |
| Signed addition | −4 + 7 | Start at −4 on a number line, move seven right and end at 3. |
| Signed subtraction | 3 − (−5) | Rewrite as 3 + 5, show the direction change and finish at 8. |
| Signed multiplication | −4 × 6 | Establish the sign, multiply magnitudes and show −24. |
| Signed division | −24 ÷ (−6) | Establish the positive sign and verify 4 × (−6) = −24. |
| Perfect-square root | √81 | Show a 9-by-9 square and the matching positive root. |
| One-step equation | 4x = 28 | Divide both sides by 4 and show x = 7. |
| Two-step equation | 3x + 5 = 20 | Subtract 5 from both sides, divide by 3 and substitute 5 to check. |
| Distributive equation | 3(x + 2) = 24 | Divide both sides by 3, subtract 2 and check x = 6. |

Use small rates with counts and divisors no greater than 12, percentages drawn from familiar exact fractions, and fractional operands with denominators 2–9. Generate fractional quotients whose reduced answers fit the target restriction.

For signed arithmetic, begin within magnitude 10, keep multiplication and division facts within familiar tables and restrict answers to the signed display bounds. Use roots of perfect squares through 144. Construct equations from known integer solutions between −12 and 12, with nonzero coefficients of magnitude 1–9.

Show explicit parentheses around negative operands. Never offer two equivalent fractions as different targets.

#### Grades 9–12

| Grade | Standards | Destination bands I–IV | Target format |
|---|---|---|---|
| 9 | HSF-IF.A.2, HSA-REI.B.3 | Evaluate proportional functions, positive-slope affine functions, negative inputs, then negative slopes and signed intercepts. | Signed integer function values. |
| 10 | HSF-IF.A.2, HSF-IF.C.7a, HSA-SSE.A.1 | Evaluate `x²`, `x² + k`, `(x − h)²`, then `(x − h)² + k` at a supplied input. | Integer function values. |
| 11 | HSF-IF.A.2, HSF-IF.A.3, HSF-BF.A.2 | Small powers of two, other small integer bases, scaled exponential values, then short geometric-sequence terms. | Positive integers. |
| 12 | HSF-BF.B.4a, HSF-BF.B.5 (+), HSF-LE.A.4 | Missing exponents, scaled exponential equations, exact logarithms, then a simple shifted logarithmic expression. | Integer exponents or evaluated integer results. |

| Family | Bounded question example | Worked correction |
|---|---|---|
| Proportional function | f(x) = 3x, find f(4) | Replace x with 4, multiply 3 × 4 and show 12. |
| Affine function | f(x) = 2x + 3, find f(−4) | Substitute with parentheses, calculate −8, then add 3 to obtain −5. |
| Negative slope | f(x) = −3x + 2, find f(−2) | Highlight the two negative factors, show 6 + 2 and finish at 8. |
| Square | f(x) = x², find f(−3) | Write (−3) × (−3), show the positive product and identify 9. |
| Vertical shift | f(x) = x² − 4, find f(3) | Square first, then subtract 4 to obtain 5. |
| Horizontal shift | f(x) = (x − 2)², find f(5) | Evaluate inside parentheses first, then square 3. |
| Combined shift | f(x) = (x − 2)² + 3, find f(5) | Show 5 − 2, then 3², then 9 + 3 = 12. |
| Integer power | 3⁴ | Expand into four factors and show the running products 3, 9, 27, 81. |
| Scaled exponential | f(x) = 3 × 2ˣ, find f(4) | Calculate 2⁴ = 16 before multiplying by 3. |
| Geometric sequence | 3, 6, 12, 24, ? | Identify the repeated factor of two, show the multiplication arrows and obtain 48. |
| Missing exponent | 2ˣ = 32 | Build the successive powers of two and count five multiplications from 1. |
| Scaled exponential equation | 3 × 2ˣ = 48 | Divide by 3, match 16 to 2⁴ and show x = 4. |
| Exact logarithm | log₂ 32 | Translate to “2 to what power gives 32?” Show 2⁵ = 32 and identify 5. |
| Shifted logarithm | log₂ 16 + 3 | Establish 2⁴ = 16, substitute 4 and finish at 7. |

Keep affine inputs and coefficients small enough for mental arithmetic, generally within magnitude 9. Bound quadratic inner values to magnitude 9. Use bases 2–5, small nonnegative exponents and exact powers within the three-digit ceiling. Construct logarithms from known powers using integer multiplication. No runtime floating-point logarithm is needed.

Keep the Grade 12 logarithm exercises to the exact inverse relationship. HSF-BF.B.5 is designated advanced content in Common Core. HSF-LE.A.4 provides a related modeling connection. These flights cover a limited arithmetic component of those standards.

**Flight suitability.** Numeric substitution, small powers, exact roots, one-unknown equations and inverse recognition fit a short three-choice flight. General factoring, arbitrary quadratic roots, symbolic simplification, proof, graph construction, multi-equation systems, extended modeling, non-exact logarithms and calculator-dependent trigonometry require more space or time. They fall outside this arithmetic-game curriculum.

The ladder reaches Grade 12 through genuine representative skills. It makes no claim of comprehensive grade mastery or readiness assessment.

#### Answer rendering and teaching integration

- Keep three independently tappable asteroids. Maintain at least 58 × 58 dp hit areas after scaling.
- Render negative signs clearly at the smallest approach size. Render fractions with an aligned numerator, bar and denominator.
- Reuse the same answer treatment for AIM, frozen shots, incoming JUMP previews, missed asteroids and the reveal pod.
- Keep short equations in the existing dashboard position. For longer questions, provide a measured two-line prompt area between the top HUD and asteroid field. Put the definition on the first line and the requested value on the second.
- Reserve the original dashboard equation area for the compact requested value or question cue when the upper prompt is active. Keep shields, energy and controls unobscured.
- Use measured text bounds and explicit exponent, subscript and fraction placement. Avoid shrinking a long expression until it becomes unreadable.
- Generate the solved form from the question family. An equation already containing an equals sign must not receive another generic “= answer” suffix.
- Replace “too many” and “too few” with family-appropriate feedback for signed numbers, fractions and algebra.
- Show at most three concise worked steps at once. Use the current correction panel and existing Try again or Continue controls.
- Preserve the full worked explanation on retry and the highlighted answer on reveal. With Motion OFF, show the completed explanation statically.
- Supply spoken equivalents for minus signs, fractions, powers, roots, function inputs and logarithm bases. Include the actual attempt duration and three answers.

Use the same underlying integer calculations to create the question and its intermediate steps. Tests independently recompute expected results.

### R5 — Introduce bounded asteroid speed progression — essential

Replace the fixed grade-based `approachDuration` with a pure policy taking the starting rank and actual question family.

For one-based level \(L\), use the following nominal duration in milliseconds.

\[
D_{\mathrm{rank}}=\max(20{,}000,\ 25{,}000-100(L-1))
\]

The actual attempt duration is the greater of the nominal duration and the question-family floor.

This reduces the nominal approach by 100 ms per promotion, with no grade-boundary jump. The first Cadet flight retains 25 seconds. The fastest flight allows 20 seconds, equivalent to a 25% increase in average approach speed over the same trajectory.

| Level | Rank | Nominal active seconds |
|---:|---|---:|
| 1 | Cadet I | 25.0 |
| 5 | Scout I | 24.6 |
| 13 | Pilot I | 23.8 |
| 21 | Commander I | 23.0 |
| 25 | Explorer I | 22.6 |
| 33 | Pathfinder I | 21.8 |
| 41 | Commodore I | 21.0 |
| 49 | Fleet Admiral I | 20.2 |
| 52 | Fleet Admiral IV | 20.0 |

#### Reading and computation floors

| Question family | Minimum active seconds |
|---|---:|
| Small addition, subtraction and familiar multiplication or division facts | 20 |
| Two-digit arithmetic, signed facts and perfect-square roots | 21 |
| Multi-digit products and division, whole unit rates, percentages and one-step equations | 22 |
| Fractional rates, two-step equations, simple function evaluation and small powers | 23 |
| Fraction division, distributive equations, shifted quadratics, scaled exponentials and geometric sequences | 24 |
| Missing-exponent equations, logarithms and combined inverse questions | 25 |

Assign the floor to the actual generated family. A Grade 12 pilot can receive a fast familiar arithmetic review followed by a full 25-second inverse question. The nominal rank curve is monotonic. Individual durations vary to protect reading and computation time.

The tradeoff is that advanced prompts will sometimes approach more slowly than earlier review questions. The difficulty comes from both the mathematics and the time available for that particular problem.

#### Cockpit integration

1. Freeze the launch rank. Calculate and retain the current question's deadline when AIM begins. The three asteroids share that duration.
2. Continue projecting approach progress from resumed attempt age divided by the frozen deadline. Keep the shared drawing and touch geometry.
3. Derive the deadline again for the next question only when entering its AIM phase. Avoid reading `run.current` after the final advance into DONE.
4. On retry, restart the same question with its full original duration. Save no elapsed-time penalty from the previous attempt.
5. Keep Motion OFF targets static at their near positions. Use the same mathematical deadline, timing floors, scoring and shield consequences. Switching Motion during pause cannot grant a new attempt.
6. Update cockpit accessibility text to describe fractional-second deadlines accurately. The existing integer division truncates them.
7. Preserve resumed-clock gating, pointer cancellation, expiry winning a release tie, one timed transition per tick and zero overshoot into the next phase.

#### Interaction with v0.1.6

| Event | Required behaviour |
|---|---|
| Correct first shot | Freeze the approach at release. Retain the 650 ms HIT sequence, score timing and fragment chain. |
| Corrected shot | Retain the 900 ms CORRECTED sequence and zero additional points. |
| Inter-wave transition | Retain the existing clear-to-JUMP transition, 1,100 ms JUMP or 360 ms static hold. The next question receives its full deadline after arrival. |
| Wrong shot | Freeze the original approach. Preserve the 1,000 ms draw-paced missed bolt followed by 600 ms asteroid closure and one shield lost at impact. |
| Wrong shot with Motion OFF | Preserve the 900 ms static missed-shot hold and one shield lost at impact. |
| Timeout | Immediate impact without a fabricated shot. Lose one shield. |
| Retry or reveal | Preserve the initial 500 ms impact presentation and current correction treatment. Teaching and waiting for the player's control consume no AIM time. |
| Last shield lost | Retain 1,500 ms GAME_OVER, then restart the same six questions with the same rank, durations and three shields. |
| Final answer | Preserve the direct transition to DONE after feedback. Save once. |

Keep the missed-shot, correction and transition sequences independent of the rank speed calculation. Add no new cockpit phase or speed setting.

### R6 — Preserve history and commit earned progress atomically — essential

Introduce SQLite v3 and the typed record contract. Keep all historical data available before activating ranked launches.

The existing v2 receipt includes a UUID and stored best outcome but lacks an immutable starting-completion position. Add this information so a duplicate retry can reproduce the original promotion result after later progress. This is the reason for revisiting the previous no-schema-change preference.

#### Migration

1. Preserve pilot IDs, nicknames, pictures, appearance, selection, roster order and shared device preferences.
2. Preserve the existing `pilot.grade` values as historical selections. Add an explicit indication of whether a historical grade exists, allowing new pilots to have no previous selection while retaining the existing non-null storage constraint.
3. Give every existing and new pilot zero ranked completions. A freely selectable historical grade earns no ladder credit.
4. Retain all previous `best` and `receipt` rows, including their raw totals. Historical Sum Patrol records remain under `sum-patrol`, `six`, rules 1.
5. Use rules 2 for ranked Sum Patrol. Keep bests keyed by pilot, earned grade, activity, mission and rules.
6. Add nullable `start_completed` to receipts. Existing historical receipts retain null. New ranked receipts require a nonnegative starting count divisible by six.
7. Add an index supporting per-pilot ranked receipt queries. Derive earned progress from committed ranked six-question receipts. Avoid a second mutable progress counter.
8. Chain v1 → v2 → v3 within the SQLiteOpenHelper upgrade transaction. Pin the v1 import to rules 1 independently of the current launch constants.
9. Preserve preferences-only Guest creation, legacy palette indices and emoji conversion. Ignore obsolete eye-colour data. Distinguish actual historical grade preferences from fresh defaults.
10. Never manufacture receipts from old bests. Never repeat an import or reset a ranked pilot on subsequent opens.

Keep the existing whole-tens, maximum-60 display treatment for historical totals. Preserve raw values such as 72 and 48.

#### Completion transaction

Freeze pilot ID and launch identity, starting completion count, earned grade, mission, rules and UUID. On DONE, attach the score.

Within one transaction:

1. Look up an existing UUID before checking current progress.
2. For an exact duplicate, return the stored best and improvement outcome and reconstruct the original promotion from its stored starting position. Refresh the current session independently.
3. Reject conflicting UUID payloads.
4. For a new launch, verify that the stored ranked progress still matches its starting position and earned grade.
5. Insert one receipt, update the corresponding best if improved, and return the committed outcome with the refreshed roster and records.
6. Roll back the entire transaction on failure.

A save for one pilot must never select that pilot implicitly or overwrite another pilot's progress. Profile edits cannot write progress or change historical grade.

A failed leaderboard read may continue to permit play when the pilot and earned progress are available, matching current behaviour. A failed progress read must fail loading safely. Treating it as zero would create a false restart.

The receipt-derived count avoids drift across retries and edits. Its tradeoff is an indexed aggregate when loading the roster. Reconsider caching only if measurement demonstrates a problem.

### R7 — Activate earned play, records and promotion — essential

After curriculum, cockpit and persistence integration pass their independent tests:

1. Wire `GameViewModel.beginPatrol()` to the frozen ranked launch, ordered generator and approach timing policy. Hub Play, picker Fly and results replay use this same path.
2. Make fresh Guest and `PlayerEditor`'s new-player path explicitly Cadet I. Remove `Cadet.grade`, its derived level label, the fifth customization row and its grade-specific radio semantics.
3. Update the hub, locker, pilot picker, `ActivePilot`, pending-save identity and spoken descriptions to use earned progress. Keep appearance editing and existing Sound and Motion switches.
4. Show current rank, level of 52, school grade, completed questions and questions remaining. Preserve one-tap Play and the existing Tempo interaction.
5. On DONE, preserve the pending-save lock. Replace `PlayerSession.completed()`'s single-grade patch with the committed session refresh. Show promotion only after successful persistence.
6. On the debrief, show the finished patrol's original grade, score and personal best. Follow with six questions credited, current progress and any promotion. Replay uses the newly earned difficulty.
7. Extract `DeviceBests` and `MissionLabel` from `PlayerPicker`. Provide a ranked grade browser and separately labelled earlier records covering all six historical grades.
8. Default the hub records screen to the active earned grade. Opening records from results selects the finished grade and rules. Preserve same-name disambiguation, score ordering, missing-score treatment and Back to hub.
9. Keep every historical best accessible, including grades the pilot has yet to earn. Explain the Cadet restart beside historical records without blocking Play or introducing an acknowledgement preference.
10. At Fleet Admiral IV completion, replace the remaining-question meter with an all-ranks-complete treatment. Continue mixed practice, scoring and personal bests indefinitely.

Browsing records never changes launch difficulty. Existing scores remain separate from ranked competition.

Do not add a settings page, update buttons, music, shop, account integration or Family HQ behaviour. Those belong to other work items.

### R8 — Staged release packaging — optional

The planned delivery is the complete K–12 ladder. The orchestrator may choose earlier playable releases after approval while retaining all seven essential slices and the complete curriculum commitment.

| Possible release | Included playable content |
|---|---|
| First | K–5, 24 ranks, full earned progression, history preservation, review and bounded speed. |
| Second | K–8, 36 ranks, fraction and signed targets, equations and their teaching views. |
| Final | K–12, 52 ranks, function and inverse families, complete final-rank experience. |

If selected, integrate the appropriate curriculum portions of R4 with R5–R7 for each release. Preserve the final rank identities, 36-question cadence and speed formula from the beginning.

At an interim content ceiling, distinguish practice receipts from ladder-bearing receipts and label the next grade as forthcoming. Preserve practice scores. Unlock the next rank on the subsequent release without replaying completed ranks or skipping unseen material. Include the interim upgrade path in migration tests and validation.

This option adds temporary release-ceiling handling and additional upgrade verification. A single complete release avoids that complexity.

An earlier release does not discharge the owner's Grade 12 requirement.

### R9 — Dedicated ladder browser — optional

Add `A/players/RankLadder.kt`, a locker entry and a corresponding `Screen` route through `GameViewModel.kt` and `MathApp.kt`.

Group the 52 ranks by grade in a vertically scrolling view, position the current rank visibly, distinguish earned and upcoming ranks and show the promotion rule. Back returns to the locker.

Add phone, board and compact review sheets before implementing this view. The essential current-rank and progress experience remains complete without a separate browser.

## Tests

Use JVM tests under `T/`, with the existing Robolectric native SQLite environment for persistence. Add no test dependency.

| Test path | Coverage |
|---|---|
| `T/game/RankProgressTest.kt` | All 52 mappings, four ranks per grade, transitions at 35/36, 143/144, 863/864, 1,727/1,728, 1,835/1,836 and 1,871/1,872. Continued practice, nonnegative progress and no demotion. |
| `T/math/PatrolMixTest.kt` | Exact six-patrol schedule, fixed review positions, all older-grade rotations, Kindergarten entry, adjacent-band continuity, grade boundaries, final practice and deterministic restart. |
| `T/math/AnswerTest.kt` | Reduction, sign normalization, zero, equivalent fractions, positive denominators, invalid denominator rejection and compact representations. |
| `T/math/{ArithmeticCurriculum,MiddleSchoolCurriculum,HighSchoolCurriculum}Test.kt` | Independently recompute each family's legal answers and intermediate values. Check operand restrictions, distinct candidate capacity, bridges, bounded results, exact division and valid inverse domains. |
| `T/math/AnswerChoicesTest.kt` | Three mathematically and visually distinct choices, exactly one correct, legal signs, fraction equivalence rejection, edge values and plausible distractors. |
| `T/math/ProblemGeneratorTest.kt` | Replace obsolete exact-grade-operation assertions. Exercise every rank and patrol position with at least 100 seeds. Check ordered slots, visible prompt uniqueness, arithmetic, choices, finite fallback and repeatability. |
| `T/game/RunEngineTest.kt` | Adapt existing tests to exact answer values. Include negative answers, fractions, timeout versus wrong-answer distinction, corrected answers, reveal, restart and six first hits earning 60. |
| `T/learning/WorkedStepsTest.kt` | Independently verify intermediate operations and final answers for every new teaching family, including negative multiplication, reciprocal division, parentheses and inverse powers. |
| `T/cockpit/QuestionDisplayTest.kt` | Numeric and spoken formats, solved equations, negative parentheses, fractions, function arguments, powers, logarithm bases and longest supported prompts. |
| `T/cockpit/ApproachTimingTest.kt` | All 52 levels and every question family. Verify exact milliseconds, 100 ms maximum nominal change, monotonic nominal duration, floors, final clamp and review classification. |
| `T/cockpit/CockpitEngineTest.kt` | Replace universal 25-second assertions with per-question deadlines. Exercise deadline minus one, exact expiry, stale gestures, pause, retry, mixed durations, frozen approaches, same-list restart and no final-question overrun. Retain the landed missed-bolt tests. |
| `T/cockpit/jump/JumpTest.kt` | Preserve storyboard and timing regressions. Verify previews do not consume the next AIM allowance. |
| `T/storage/{GameDatabaseTest,CadetPreferencesTest}.kt` | Preferences-only creation, fresh creation, direct v1 and v2 upgrades, raw totals, all legacy receipts, appearance, selection, duplicate names, historical grade flags, reopen and rollback. |
| `T/storage/PatrolRecordsTest.kt` | Native SQLite transactions, duplicate after later promotion, conflicting UUID, stale position, unavailable progress, failed best write, retry, independent pilots and continued final-rank saves. |
| `T/session/GameViewModelTest.kt` | Update the store double and manual-grade assumptions. Cover all launch paths, delayed loads and saves, failed save lock, promotion, grade-changing replay, switching, profile edits, pause and missed-shot Motion OFF behaviour. |
| `T/session/PlayerSessionTest.kt` | Historical and ranked board selection, duplicate-name numbering, display normalization, refreshed roster and original-grade results after promotion. |

Retain the existing geometry sweep at 240, 320, 412 and 768 dp widths. Verify all three target areas remain distinct at early, middle and late approach positions with both motion modes.

For R8, add interim-ceiling upgrade and practice-credit cases to the progression and storage suites. For R9, add route, Back and current-rank positioning checks to the navigation tests.

Unit fixtures are appropriate for arithmetic, boundary and rollback coverage. Owner acceptance and independent validation require real installed play and earned saves.

## Verification

The implementer must run the documented Node 22 gate from the repository root.

```powershell
npm ci
npm run lint
npm run format:check
npm run check:unused
npm test
dk check
```

For R1 and any later visual additions, use Windows with Chrome or Edge.

```powershell
node docs/mockups/export.mjs
```

Check exporter bounds and image dimensions. Inspect the regenerated PNGs for overlap, stale ladder values and clipped labels. Verify the existing gallery anchors and interactive appearance previews.

For Android work, use ANU only.

1. Submit `anu_sync` and await successful completion through `anu_job`.
2. Submit `fastCheck` through `anu_run` and await success.
3. Submit `androidDebug` through `anu_run` and await success.
4. Verify the revision, JVM and lint reports, and generated APK.

Do not run Gradle, emulators or windowed tests on Valhalla.

Exercise the combined app on the owner's portrait phone and mounted board. Confirm readable extended questions, distinct answer targets, worked explanations, reachable controls, one-tap Play and replay, independent pilots, Motion OFF, and the landed v0.1.6 missed-shot behaviour.

For installed release upgrades, use the existing signed identity `com.dirtyredz.astromath.debug`, retained signing lineage and a versionCode above the installed release. A `.dev` debug installation cannot establish preservation of the published installation.

The inspected `main` revision is `4a4c7e0`. The missed-shot and proposed rank-gallery implementations were inspected on their separate branches. The handoff confirms v0.1.5 publication and the owner's later answers. The existing `FEATURES.md` and `ROADMAP.md` wording about S2-P awaiting initial Android validation predates the recorded release evidence. Preserve the distinction between completed release verification and outstanding owner-device checks.

Planning was read-only. No build, test, installation or Docket change was performed. `dk show --json` and filtered `dk list --json` returned `DOCKET_NOT_A_REPO` in this sandbox. The authoritative item body was read directly.

## Validation

The independent `validator` agent owns measurement under `agents/validator.md`. The orchestrator records the actual pre-change SHA baseline before developer dispatch, following the landed v0.1.6 work.

Use the same installed-device configurations, real generated questions, earned receipts and captured user-visible state across comparable runs. Record unavailable baseline functionality explicitly. Do not inject progress, seed fabricated saves, use generator metadata as the acceptance oracle or present mockup examples as evidence.

### R1 — Review assets

Validation: none (design review and owner approval precede application UI implementation).

### R2–R4 — Pure progression and curriculum

Validation: none (pure modules have no independent installed behaviour until integration, where their visible outcomes are assessed below).

### R5 — Asteroid timing and feedback

- **Claim:** Asteroids approach progressively faster while every question retains its specified computation allowance and existing feedback sequence.
- **Metric:** Active milliseconds from AIM entry to timeout, normalized asteroid position at fixed elapsed times, shields lost per impact and milliseconds spent in missed-shot, restart and transition phases.
- **Method:** On the same ANU portrait phone and board emulator configurations, capture timestamped screen recordings of real earned patrols at Levels 1, 5, 13, 25, 33, 41, 49 and 52. Allow a question to expire without input. Include familiar review arithmetic and each available timing-floor category. Repeat with Motion OFF. Record an interrupted approach, a wrong shot, a retry, a second miss, a final-shield loss and successful inter-wave transitions. Measure only resumed intervals and compare the recorded frames with the prescribed policy. Repeat representative short and long prompts on the owner devices.
- **Runs:** Three timed observations per sampled rank, question category and motion mode per SHA. One deterministic traversal of each feedback path per SHA.
- **Target:** Measured deadlines within two recorded frames of the expected duration, excluding documented capture gaps. Nominal duration decreases from 25 to 20 seconds. No question falls below its floor. Motion OFF remains static with the same deadline. Exactly one shield is lost per impact, nominal missed-shot timing remains 1,600/900 ms from first draw, and transitions or teaching consume zero time from the next AIM attempt.
- **Baseline:** pending

### R6 — Migration and persistence

- **Claim:** Upgrading preserves every historical pilot and score while starting every pilot at Cadet I.
- **Metric:** Missing or altered profiles, historical selections, scores, receipts, preferences and unintended ranked completions, measured as discrepancies.
- **Method:** Populate signed v0.1.4, v0.1.5 and landed v0.1.6 installations through ordinary play. Create Guest and two same-name pilots, customize them, earn different bests in multiple grades and leave a high-grade pilot selected. Record visible state and available read-only database evidence. Upgrade in place through the approved signing path, reopen offline, switch pilots, edit appearance and inspect earlier records. Repeat the legacy Guest upgrade using a populated v1-era installation where the signed lineage permits it.
- **Runs:** One deterministic upgrade sequence per supported source version and candidate SHA.
- **Target:** Zero historical discrepancies, every existing pilot at Cadet I with 0/36, zero historical credit, no repeated import and no reset after subsequent ranked play.
- **Baseline:** pending

### R7 — Promotion and isolation

- **Claim:** Every child earns permanent, independent rank progress through completed patrols.
- **Metric:** Saved questions per promotion, reachable ranks, misplaced credits, pilot discrepancies and taps required to replay.
- **Method:** Start fresh pilots on the installed candidate. Complete three patrols, then six, then 24. Include successful correction and reveal paths in separate completed patrols. Switch pilots, abandon a patrol, trigger an automatic restart and reopen offline. Continue one pilot through 312 saved patrols using real gameplay input, with automated external taps permitted on ANU. Record each debrief and promotion. Continue past the final rank. Use ordinary installed save-retry behaviour where a recoverable failure can be reproduced.
- **Runs:** One deterministic full-ladder traversal per candidate SHA, plus one isolation and restart sequence on each device configuration. Record the baseline's selectable-grade behaviour.
- **Target:** Cadet I at 18 questions, Cadet II at 36, Grade 1 at 144, Grade 6 at 864, Grade 12 at 1,728 and ladder completion at 1,872. All 52 ranks reachable, no partial or duplicate credit, independent pilots, persistent rank and one-tap replay.
- **Baseline:** pending

### R7 — Review and difficulty curve

- **Claim:** Newly promoted children encounter familiar material before harder questions become common, including throughout Grades 6–12.
- **Metric:** Review questions per patrol, destination-band counts, older-grade rotation, skipped curriculum bands and unexplained boundary discontinuities.
- **Method:** Capture actual displayed prompts and choices throughout earned ladder traversals on ANU. Independently classify visible operations, operand ranges, notation and mathematical steps against the approved curriculum. Compare the final patrol before each promotion with the six following patrols. Use question positions to distinguish reserved review from opening-band carryover. Include family play at the Kindergarten-to-Grade-1, multiplication, fraction, signed-number and algebra transitions.
- **Runs:** Three independently played traversals per candidate SHA. On the baseline, sample the six selectable grades and record the absence of earned progression.
- **Target:** Two explicit review slots in every higher-grade patrol, complete older-grade rotation, exact 0/0/1/3/4/4 destination allocation, no skipped bands and no abrupt introduction of an entirely new patrol at promotion.
- **Baseline:** pending

### R7 — Upper-grade readability and teaching

- **Claim:** Players can read, select and understand the new question types on both portrait form factors.
- **Metric:** Clipped or ambiguous prompts, indistinguishable targets, incorrect worked steps, unintended selections and inaccessible controls.
- **Method:** During earned Grades 6–12 play, record every new family on the phone and mounted board. Capture the earliest asteroid position, incoming preview, correct answer, wrong shot, retry, reveal and Motion OFF. Independently solve the displayed mathematics and compare each intermediate teaching step. Confirm negative signs, fraction bars, exponent placement, function arguments and logarithm bases from normal playing distance. Check spoken descriptions against the displayed values.
- **Runs:** One deterministic inspection of each family and feedback state per candidate SHA and device.
- **Target:** Every family is readable and independently solvable, all three choices remain distinct, exactly one is correct, every worked explanation is mathematically valid, and no essential control or target is obscured.
- **Baseline:** pending

### R7 — Family pacing

- **Claim:** The proposed 36-question promotion cadence gives children a visible short-term achievement while extending progression beyond the original proposal.
- **Metric:** Minutes per saved patrol, first promotion and first completed grade, with restarts and teaching time recorded separately.
- **Method:** Observe ordinary family play from a fresh Cadet I start on the owner's phone and mounted board. Record elapsed play through six saved patrols and through 24 saved patrols. Exclude unrelated breaks. Record correction usage, restarts and whether the player can explain how to earn the next rank. Compare against baseline six-patrol play time where available.
- **Runs:** Three first-promotion sessions and three completed-grade observations per candidate SHA across the owner devices.
- **Target:** First promotion after exactly six saved patrols. Planning targets are a median 6–10 minutes per first rank and 24–40 minutes per first grade. Report material departures for owner review without silently changing the threshold or adding an accuracy gate.
- **Baseline:** pending

### R8–R9 — Optional delivery and ladder presentation

If R8 is chosen, validate one deterministic installed upgrade through each interim release ceiling using earned progress. Require zero lost practice scores, unintended promotions or skipped curriculum bands.

If R9 is chosen, inspect the installed ladder at an early, middle and final earned rank on both device sizes. Require correct current positioning, reachable entries and Back returning to the locker.

## Docs

| Document | Update |
|---|---|
| `STRUCTURE.md` | Record the rank catalog, school-stage curriculum modules, exact answers, timing policy, teaching views and storage responsibilities under their enforced homes. |
| `docs/ARCHITECTURE.md` | Document immutable ranked launches, receipt-derived progress, SQLite v3, ordered generation, typed answers, question-specific deadlines and transaction-owned session refresh. |
| `docs/DECISIONS.md` | Supersede Grade 1 defaults, freely selectable grade and universal 25-second timing. Record K–12 coverage, completion-based promotion, historical preservation and timing floors. |
| `docs/FEATURES.md` | Describe 52 ranks, 36-question promotions, six-patrol review progression, faster approaches, upper-grade examples and historical records. Remove editable-grade wording. |
| `docs/GOTCHAS.md` | Document pinned historical rules, migration flags, duplicate receipts, exact fraction equivalence, bounded generation, frozen deadlines and the missed-shot timing invariants. |
| `docs/ROADMAP.md` | Place earned K–12 ranks ahead of future adaptation and longer missions. Refresh S2-P release wording against verified evidence. |
| `docs/plans/astro-math-s2.md` | Record the approved progression override in Chosen scope. Preserve the original owner-ask history and distinguish earned ranks from future mission unlocks and adaptation. |
| `docs/mockups/README.md` | Replace the superseded 24-rank and 18-question proposal, link the revised sheets and describe standard regeneration. |

## Open questions / assumptions

| Product choice | Assumption used in this plan |
|---|---|
| Ladder height | Owner settled K–12. The proposed ladder has 52 ranks, four per grade. |
| Promotion cadence | Recommend 36 completed questions. The owner requested more than 18 and supplied no exact number. |
| Rank titles | Retain Cadet through Captain and extend the titles through Fleet Admiral. Names remain subject to visual review. |
| Accuracy | Completion earns rank. First-try accuracy earns score. No mastery gate or demotion. |
| Existing pilots | Owner settled a universal Cadet restart. Prior selected grades, profiles and historical records survive. |
| Partial credit | Credit successfully saved six-question patrols only, consistent with the existing restart and retry contract. |
| High-school scope | Representative arithmetic fluency, including selected advanced inverse skills. Common Core high-school categories inform the proposed grade ordering. |
| Asteroid speed | Recommend 100 ms less nominal time per promotion, a 20-second global floor and 20–25-second question-specific floors. Review actual family pacing before release. |
| Motion OFF | Preserve static targets and existing brief feedback holds. Mathematical deadlines remain identical across motion modes. |
| Ranked bests | Compare the same earned grade, activity, mission and rules. Keep selectable-grade history separately accessible. |
| Delivery | Default to the complete K–12 release. R8 permits orchestrator-selected staging without dropping later grades. |
| Future adaptation | S2-M may later adjust difficulty within the current earned material. It cannot skip ranks, remove review or breach timing floors. |
| Approval and ordering | Trim, populate Chosen scope, obtain owner approval, revise the existing mockups and obtain visual approval. Integrate after `dk-ac61970e` lands. Leave settings and update controls to `dk-6381d76f`. |