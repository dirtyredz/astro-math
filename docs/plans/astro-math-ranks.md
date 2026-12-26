# Math Hyperdrive: earned ranks and grades (dk-f987fad0)

Status: awaiting owner approval. Nothing here is built. Where this section differs from the plan
below, this section wins.

## Chosen scope

| Item | Decision | Why |
| --- | --- | --- |
| 24 ranks, Cadet I (kindergarten) to Admiral IV (grade 5), four per grade | Kept | Answers "much more" than 6 levels; grades 6 to 8 need new question types. |
| Promotion every 18 completed questions (3 patrols), no accuracy gate | Kept | Simple for a child to see; accuracy still sets score. |
| Two earlier-grade questions per patrol and the 0/2/4 difficulty curve | Kept | The second owner ask. |
| Curve as a fixed twelve-slot schedule, not runtime smoothstep maths | Cut to schedule | Same output, less code. |
| Curriculum from Common Core, XtraMath and Khan Academy benchmark | Kept | Required by the ticket. |
| Every existing player starts at Cadet I; old scores and grade kept as history | Kept, owner choice | The old grade was picked freely, so it earns nothing. |
| Progress counted from existing save receipts; no database version 3 | Cut new schema | The receipt table already records pilot, grade and rules. Reconsider only if a retry cannot be resolved from it. |
| Separate 24-rank ladder screen | Cut | Current rank, level, grade and progress answer the ask. |
| One-time migration acknowledgement | Cut | Explain it beside the historical records. |
| Extra file extractions, receipt index, separate leaderboard slice, `--ranks` exporter mode | Deferred or cut | Built only if file-size or speed limits require it. |
| Mockups | Cut to key states | Phone and board: new player, returning hub, locker without grade picker, rank promotion, grade promotion, upgraded player and old records, final rank. |

Slices: (1) mockups and owner approval; (2) progression and curriculum; (3) persistence and records;
(4) earned play and promotion. Validation applies to slices 3 and 4 as written below.

---

## Owner asks (verbatim)

| # | Owner's words (verbatim, with source) | Slice | Real-data acceptance check | Status |
|---|---|---|---|---|
| 1 | "there is also only 6 levels, we need much more and everyone should start as a cadet (kinderkarten) and after x amount of math questions completed you can move up to the next level which raises your rank (grade)" — owner, relayed by Skippy, 2026-12-25, `docs/items/dk-f987fad0.md` | R1–R5 | On the installed app, create two pilots, complete three actual patrols with one, switch and restart. Confirm independent Cadet starts, the first promotion at 18 questions, and promotion into Grade 1 at 72. Continue through all 24 ranks with earned completions. Repeat the start check after upgrading a populated v0.1.4 installation. | kept |
| 2 | "Higher grades should have a mix of the stuff beneath you, and the next level shouldent all be a tougher question it should all grade upwards on a curve." — owner, relayed by Skippy, 2026-12-25, `docs/items/dk-f987fad0.md` | R2, R5 | Record actual equations encountered through consecutive promotions on the installed app. Independently classify their operation, operands and difficulty against the approved curriculum. Verify earlier material in every higher-grade patrol, gradual introduction of harder material and continuity across rank boundaries. | kept |

## Goal

Give every local pilot a persistent journey through **24 earned ranks from Cadet to Admiral**, with promotion every 18 completed questions, six school-grade bands and a gradual arithmetic curriculum.

The felt target is that a child earns their first promotion in three successful patrols, can see exactly how close they are after each flight, and recognizes familiar questions after every promotion.

Diagnosis: none (planned progression feature, `dk-f987fad0`).

## Placement

`A/` means `src/android/app/src/main/kotlin/com/dirtyredz/astromath/`. `T/` means the matching package under `src/android/app/src/test/kotlin/`. Brace groups enumerate individual files.

| Path | Responsibility and extraction |
|---|---|
| `A/game/RankProgress.kt` | Pure completed-question arithmetic, rank position, promotion boundaries and final-rank behaviour. Independent of Android, scores and curriculum generation. |
| `A/game/RankCatalog.kt` | Ordered rank titles, grade mapping and shared progression constants. One authoritative ladder for storage, generation and presentation. |
| `A/math/Problem.kt` | Extract `Problem` and `Op` from `ProblemGenerator.kt`. Preserve their integer contract with the flight and teaching code. |
| `A/math/ArithmeticCurriculum.kt` | Bounded arithmetic families for each grade and difficulty band, with standard references. Own operand constraints and eligibility. |
| `A/math/PatrolMix.kt` | Pure review allocation and difficulty curve. Produce an ordered six-slot prescription from earned progress. |
| `A/math/ProblemGenerator.kt` | Sample legal distinct equations from those prescriptions and generate answer choices. Retain injectable randomness. |
| `A/players/{Player,Cadet}.kt` | Player owns earned progress and preserved historical grade. Cadet becomes appearance only. |
| `A/session/RecordKey.kt` | Typed grade, activity, mission and rules identity shared by leaderboard reads and completion writes. |
| `A/session/{PatrolLaunch,RunCommit,PlayerSession}.kt` | Extract immutable launch identity from `RunCommit.kt`. Capture starting progress, committed result and refreshed roster separately. Own presentation-safe best values. |
| `A/session/GameViewModel.kt` | Bind launch, selection, replay and committed session refresh to the new contracts. Keep simulation and promotion arithmetic outside the ViewModel. |
| `A/storage/GameDatabase.kt` | Retain database lifecycle, transaction ownership, device preferences and profile operations. Stop writing earned progress through profile edits. |
| `A/storage/PatrolRecords.kt` | Extract receipt insertion, best comparisons, progress queries and duplicate handling from `GameDatabase`. Participate in its transaction. |
| `A/storage/DatabaseUpgrades.kt` | Extract schema creation and ordered historical upgrades. Pin historical record keys independently of current rules. |
| `A/players/{Locker,Customize,PlayerPicker,PilotSheet}.kt` | Read-only rank presentation, appearance editing, roster and accessible identity descriptions. Remove the grade selector and its radio semantics. |
| `A/players/RankDisplay.kt` | Shared short rank labels, full spoken labels and progress treatment for hub, roster and debrief. |
| `A/hub/ShipHub.kt` | Place active rank and next-promotion progress without obscuring Tempo or adding a step before Play. |
| `A/results/{Results,DeviceBests,MissionLabel}.kt` | Separate the leaderboard from `PlayerPicker` and extract its shared mission label. Distinguish the finished patrol from the next rank. |
| `A/MathApp.kt` | Route the extracted leaderboard and retain the pending-save identity and retry flow. |
| `docs/mockups/{ranks,export}.mjs` | New rank review sheets and exporter registration, preserving the approved S2-P and motion studies. |
| `docs/mockups/{README.md,index.html}` and `docs/mockups/{phone,board,compact}-ranks-<view>.{html,png}` | Review instructions, gallery and generated review frames. |
| `T/` files listed under Tests | Mirror each changed responsibility. |
| `STRUCTURE.md`, `docs/{ARCHITECTURE,DECISIONS,FEATURES,GOTCHAS,ROADMAP}.md`, `docs/plans/astro-math-s2.md` | Living design, migration and sequencing decisions described under Docs. |

Keep `game/RunEngine.kt`, `cockpit/`, `learning/CorrectionView.kt`, appearance art, audio and shared settings unchanged. The proposed curriculum stays inside their existing contracts. Coordinate with the parallel `dk-ac61970e` branch before integration. `dk-6381d76f` remains separate.

The deliberate compromise is retaining profile loading and device preferences in `GameDatabase` while extracting the two responsibilities that grow substantially. Avoid a general repository framework or a new game abstraction for one playable station.

## Sequence

### R1 — Review the progression experience · essential

**Dispatch budget:** approximately 25–45k tokens.

After plan trimming and Chosen scope approval, Astra produces the following review sheets before any application UI implementation. Obtain owner approval for the revised screens.

| View | What the review must establish |
|---|---|
| Fresh Guest and newly added pilot | Cadet I, Kindergarten, 0/18, immediate Play. |
| Returning hub | Earned rank, grade, 12/18 and six questions remaining. |
| Recent pilots | Different ranks, identical nicknames, active identity and Fly shortcut. |
| Locker and customization | Read-only earned rank, appearance controls without grade selection, unchanged shared switches. |
| Rank ladder | All 24 ranks grouped by grade, current position, earned and upcoming ranks, promotion rule. |
| Ordinary results | Score, personal best, six completed questions and updated progress. |
| Rank promotion | Cadet I → Cadet II, new progress and one-tap replay. |
| Grade promotion | Cadet IV → Scout I, Kindergarten score retained and Grade 1 identified as the next flight. |
| Final rank | Admiral IV, completed ladder and continued play. |
| Device bests | Current ranked grade, earlier ranked grades, separate historical records and empty states. |
| Upgraded pilot | Prior grade and records available, new Cadet progress explained once. |
| Failed save | Pilot and score retained, advancement still pending, Retry save. |
| Cockpit reference | Longest supported equation, three-digit targets and worked correction on the existing flight layout. |

Produce every view at **412 × 915 phone** and **1080 × 1920 portrait board**. Include **360 × 800 compact** versions for the roster, ladder, locker, debrief, historical records and longest equation.

Append the gallery section so existing `#s11`, `#s12` and `#s13` links survive. Add a `--ranks` export mode. Review Motion OFF, spoken descriptions, long names, readability and reachable controls. Board frames illustrate the existing portrait client. Family HQ behaviour remains S3.

### R2 — Define the ladder and curriculum · essential

**Dispatch budget:** approximately 45–70k tokens.

Build and test the pure progression and generation modules before connecting them to saved play.

#### Rank ladder

Each title has four distinct ranks, I through IV, with its own displayed level number and arithmetic progression.

| Levels | Rank | Grade | Completed questions at entry | Arithmetic focus |
|---|---|---|---:|---|
| 1–4 | Cadet I–IV | Kindergarten | 0 | Small sums, subtraction and making ten. |
| 5–8 | Scout I–IV | 1 | 72 | Addition and subtraction through 20. |
| 9–12 | Navigator I–IV | 2 | 144 | Two-digit arithmetic through 100. |
| 13–16 | Pilot I–IV | 3 | 216 | Multiplication and exact division facts. |
| 17–20 | Captain I–IV | 4 | 288 | Two-digit by one-digit products and inverse division. |
| 21–24 | Admiral I–IV | 5 | 360 | Two-digit divisors and bounded multi-digit products. |

Recommend K–5 for this release. It quadruples the playable ladder while retaining the existing 25-second integer-answer cockpit, three numbered targets and visual corrections. Grades 6–8 deserve fractions, signed numbers, ratios and new worked explanations. Adding the labels alone would overstate the curriculum.

**Promotion rule:** 18 questions per rank, three completed six-question patrols. Four ranks per grade. Admiral IV begins at 414 completed questions, with the ladder complete at 432. Continue recording scores and completions thereafter without wrapping, demotion or another unlock.

Count every resolved question in a successfully saved patrol, including corrected answers and Continue after reveal. Accuracy continues to determine points and personal bests. It never blocks promotion. The three-shield survival rule already requires engagement.

An abandoned patrol, automatic shield restart or failed transaction earns no progress. A retry of a successfully committed run earns nothing additional. This keeps six-question saves atomic, with the tradeoff that partially finished patrols do not advance the meter.

#### Curriculum evidence

Use the [Common Core State Standards for Mathematics](https://www.thecorestandards.org/wp-content/uploads/Math_Standards.pdf) as the curriculum reference. This is an arithmetic practice subset.

| Grade | Standards | Four successive destination bands |
|---|---|---|
| K | K.OA.A.2, K.OA.A.5 | ± through 5, through 6, through 8, through 10. Entry is positive addition through 4. |
| 1 | 1.OA.C.6 | ± through 12, 15, 18, 20. Introduce crossing ten gradually. |
| 2 | 2.NBT.B.5 | ± through 30, 50, 75, 100. Introduce regrouping separately from expanding the operand range. |
| 3 | 3.OA.C.7 | Multiplication by 2/5, related division, factors 3/4, then the remaining single-digit facts and inverses. |
| 4 | 4.NBT.B.5–6 | Multiply 11–19 by 2–5, then 6–9, followed by corresponding exact division with smaller then larger divisors. |
| 5 | 5.NBT.B.5–6 | Exact division by 10–12, then 13–19, followed by two-digit products starting with 10–12 factors and then wider combinations. |

Constrain positive operands, nonnegative results, exact division, three-digit answers at most and teaching totals no greater than 198. Preserve meaningful dot layouts. Generate larger multiplication and division families through factor pairs. Exclude combinations that cannot satisfy the bounds.

At operation changes, begin with related familiar facts, such as doubles before multiplication by two and matching multiplication before division. Make every band auditable from its actual operands and operation.

#### Benchmark

| Product | Verified progression behaviour | Decision for Math Hyperdrive |
|---|---|---|
| [XtraMath](https://home.xtramath.org/support/how-does-a-student-achieve-a-fluency-score-of-100) | Tracks fluency across the facts of an operation. Completion requires demonstrated fluency across those facts. | Use explicit visible milestones, while allowing completion-based advancement as requested. |
| [Khan Academy](https://support.khanacademy.org/hc/en-us/articles/5548760867853--How-do-Khan-Academy-s-Mastery-levels-work) | Uses skill mastery levels that respond to accuracy and mixed assessments. Its [Mastery Challenges](https://support.khanacademy.org/hc/en-us/articles/360037494231-What-are-Mastery-Challenges) revisit previously learned skills. | Retain earlier material throughout the ladder. Keep achievement feedback separate from earned rank. |

These are published product descriptions. I could not verify their internal question-selection algorithms, exact difficulty curves, current installed-app pacing or a comparable fixed questions-per-promotion threshold. The proposed 18-question cadence and review ratios are product recommendations.

#### Review and difficulty curve

Every higher-grade patrol reserves question positions 1 and 4 for review. The other four carry the current progression.

- Grade 1 uses two Kindergarten review questions.
- Grades 2–5 use one previous-grade question and one rotating earlier-grade question. Cycle through all eligible older grades before repeating the cycle.
- Kindergarten uses two familiar questions from its already introduced material, beginning with addition through four.
- Review rises within the previously encountered material. Keep the previous-grade slot close to the current skill, particularly when introducing a new operation.
- Require six distinct prompts, three distinct nonnegative choices and exactly one correct choice.

Each level interpolates between two adjacent curriculum bands. Its opening band is the preceding level's destination, including at grade changes. The first Cadet level uses the entry band above.

For the 12 progression questions within a rank, number the slots \(j=0,\ldots,11\). Define

\[
t=j/11,\qquad p(t)=3t^2-2t^3
\]

Use \(p(t)\) as the destination-band share. Convert the curve to actual slots with cumulative rounding. A slot uses the destination band when the rounded cumulative sum of the weights increases. Otherwise it uses the opening band.

| Patrol within rank | Earlier review | Opening band | Destination band |
|---|---:|---:|---:|
| First | 2 | 4 | 0 |
| Second | 2 | 2 | 2 |
| Third | 2 | 0 | 4 |

The first patrol after promotion therefore retains the preceding destination as its four progression questions. The review floor is one-third. A new grade initially contains additional earlier material through that shared opening band.

Bound each new destination to one curriculum step. A larger operand range and a new operation must enter through separate steps or an explicitly documented bridge family. Review questions can be easier, as intended. The rising curve governs the challenge presented across the level.

Remove the final whole-patrol shuffle. Randomize legal equations and answer positions within the prescription. Use bounded candidate selection with a deterministic fallback within the prescribed family. Reject undersized curriculum pools in tests. The current unbounded uniqueness loop is unsuitable for narrow bands.

### R3 — Preserve local history and commit progress atomically · essential

**Dispatch budget:** approximately 45–70k tokens.

Introduce SQLite v3 and the typed record contract. Keep existing play operational until R5 activates ranked launches.

1. Preserve the existing pilot ID, nickname, picture, appearance, selection, roster order and shared device preferences. Retain the old `pilot.grade` as historical grade. Expose it as read-only history.
2. Give every existing and new pilot zero ranked completions. The v0.1.4 grade was freely selectable. Earlier scores and receipts cannot establish position in the new ladder.
3. Preserve all existing `best` and `receipt` rows and raw values. Keep historical Sum Patrol six-question records under rules 1. Use rules 2 for ranked play, with bests keyed by pilot, earned grade, activity, mission and rules.
4. Add nullable starting-completion information to ranked receipts and an index supporting per-pilot ranked receipt queries. Derive earned progress from committed rules-2 six-question receipts. Avoid a second mutable progress counter.
5. Freeze the launch's pilot ID, earned grade, starting completion count, mission, rules and UUID. In one transaction, handle an exact duplicate first, verify a new launch's starting position, record its receipt, update its grade best and return the committed outcome with the refreshed session. Reject conflicting UUID payloads and stale new launches.
6. Preserve the original committed result on duplicate retry even after subsequent promotions. The refreshed session reflects current progress. A historical receipt cannot grant new progress.
7. Chain v1 → v2 → v3 within the helper upgrade transaction. Pin the old v1 import to the historical record identity. Preserve preference-only Guest creation, legacy palette indices and emoji conversion. Never manufacture receipts from old bests.
8. Keep the existing whole-tens, maximum-60 display treatment for historical totals. Preserve raw values such as 72 and 48.

The receipt-derived count avoids drift during rollback, retry and profile edits. Its tradeoff is an indexed aggregate when loading the roster. Measure at family scale before considering a cached aggregate.

### R4 — Separate historical and ranked records · essential

**Dispatch budget:** approximately 25–45k tokens.

After mockup approval, extract `DeviceBests` and `MissionLabel`. Update `MathApp`, `PlayerPicker`, `PlayerSession`, `Results` and storage record queries.

- Provide a grade browser for earned ranked boards and a separately labelled earlier-records view covering all six historical grades.
- Preserve access to every migrated grade best, including grades the pilot has yet to earn.
- Default the hub leaderboard to the active earned grade. Opening it from results selects the just-finished grade and rules.
- Keep the existing same-name disambiguation, per-pilot sorting and missing-score treatment.
- Grade browsing never changes launch difficulty. Profile edits never grant rank.

This slice can exercise the historical browser with actual existing saves before ranked launches become active.

### R5 — Activate earned play and promotion · essential

**Dispatch budget:** approximately 55–85k tokens.

1. Wire `GameViewModel.beginPatrol()` to the frozen progress and ordered generator. Hub Play, picker Fly and results replay must all use the same path.
2. Change fresh Guest and `PlayerEditor`'s default new-player path to Cadet I. Remove grade from `Cadet` and the customization controls. Update profile persistence and all visible and spoken grade consumers together.
3. On `Phase.DONE`, retain the existing pending-save lock. Replace `PlayerSession.completed()`'s old single-grade patch with the committed session refresh. Show promotion only after success.
4. Show the completed patrol's original grade, score and best on the debrief, followed by earned progress and any promotion. Replay launches the newly earned difficulty.
5. Add the approved rank ladder through the locker, with a dedicated `A/players/RankLadder.kt` and corresponding `Screen` route in `GameViewModel.kt` and `MathApp.kt`. Back returns to the locker. Keep Play one tap from the hub.
6. Show the migration explanation for upgraded pilots without blocking Play. Persist acknowledgement per pilot in the v3 profile schema introduced in R3.
7. At Admiral IV completion, retain top-rank practice with mixed review and the final destination band. Keep scoring and personal bests live.

Merge against the landed missed-shot work and run the combined regression suite. Do not introduce another cockpit phase, timing change, overlay, settings page or update control.

## Tests

| Test path | Coverage |
|---|---|
| `T/game/RankProgressTest.kt` | All 24 level mappings, transitions at 17/18, 71/72, 413/414 and 431/432, continued play, nonnegative progress and no demotion. |
| `T/math/PatrolMixTest.kt` | Exact slot allocations, monotonic smoothstep weights, zero endpoint slopes, adjacent-band continuity across every promotion, earlier-grade rotation and final-rank practice. Assert exact 0/2/4 destination counts independently of random seeds. |
| `T/math/ArithmeticCurriculumTest.kt` | Independently verify each band's operand ranges, operations, bridge constraints, candidate capacity, exact division and correction geometry bounds. |
| `T/math/ProblemGeneratorTest.kt` | Replace the obsolete exact-grade-operation assertions. Exercise every rank and patrol position with at least 100 seeds. Check distinctness, arithmetic, choices, review content, ordered slots, finite generation and repeatable seeded results. |
| `T/storage/{GameDatabaseTest,CadetPreferencesTest}.kt` | Fresh creation, preference-only import, direct v1 upgrade, v2 upgrade, selection, duplicate names, grade history, unchanged raw bests and receipts, migration acknowledgement and rollback. |
| `T/storage/PatrolRecordsTest.kt` | Native SQLite transaction rollback, duplicate after later promotion, conflicting UUID, stale launch, no legacy credit, retry and independent pilots. |
| `T/session/GameViewModelTest.kt` | Update the existing store double and manual-grade assumptions. Cover loading locks, unsuccessful saves, promotions, grade-changing replay, roster refresh, Fly, profile edits, unavailable records, pause and automatic restart. |
| `T/session/PlayerSessionTest.kt` | Historical versus ranked board selection, display normalization, identical names and launch-grade results after promotion. |

Retain `RunEngineTest`, `CockpitEngineTest` and `jump/JumpTest` as regression gates. Preserve first-hit scoring, six questions, three shields, 25 active seconds, restart on the same question list and Motion OFF behaviour.

Unit fixtures are appropriate for boundary and rollback testing. Owner acceptance and independent validation use actual installed play and earned saves.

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

For R1, run `node docs/mockups/export.mjs --ranks` on Windows with Chrome or Edge. Check exporter bounds and dimensions, inspect each PNG and verify existing gallery links.

For Android slices, use ANU only. Submit `anu_sync`, await success with `anu_job`, then submit `fastCheck` and `androidDebug` serially through `anu_run`. Verify revision, test reports and APK. Do not run Gradle or an emulator on Valhalla.

Exercise the combined app on the owner's portrait phone and mounted board. Confirm rank readability, one-tap Play and replay, accessible descriptions, independent pilot switching, worked examples, no obscured controls and the landed missed-shot behaviour.

For real upgrade verification, use the properly signed release identity `com.dirtyredz.astromath.debug` with a higher versionCode and retained signing lineage. A `.dev` debug installation cannot demonstrate preservation of the published installation.

Planning was read-only. No build, test or installation was performed. The inspected tree is tagged v0.1.5 at `b5c8771`. `dk show --json` and filtered `dk list --json` returned `DOCKET_NOT_A_REPO` in this sandbox, so the ticket bodies were read directly. No Docket items were changed.

## Validation

The independent `validator` agent owns measurement under `agents/validator.md`. The orchestrator records the pre-change SHA baseline before each developer dispatch. Use actual generated patrols, earned scores and installed profiles. Record unavailable baseline features explicitly. Do not inject progress, fabricate saves or use mockup examples as evidence.

### R1 — Review assets

Validation: none (design review and owner approval precede application UI implementation).

### R2 — Ladder and curriculum

Validation: none (pure modules have no installed behaviour until R5, where the generated curriculum is independently assessed).

### R3 — Migration and persistence

- Claim: Upgrading preserves every existing local pilot and earned historical record.
- Metric: Missing or altered profiles, selection, appearance, historical grades, score records and device preferences, measured as discrepancies.
- Method: On a signed v0.1.4 installation, create two same-name pilots and Guest, customize them, play multiple grades and earn different bests. Record visible state and available read-only database evidence. Upgrade in place, restart offline and compare. Repeat from v0.1.5. Use the approved signing path and the same devices.
- Runs: One deterministic upgrade sequence per source version and candidate SHA.
- Target: Zero discrepancies, zero historical completions credited toward rank and no repeated import on reopen.
- Baseline: pending

### R4 — Historical records

- Claim: A child can still find earlier scores without changing their current rank or another pilot's records.
- Metric: Accessible earned grade bests, incorrect board entries and unintended rank changes.
- Method: Use the populated upgrade installations from R3. Visit every previously played grade, compare displayed totals against the recorded pre-upgrade screens, switch pilots, return to the hub and launch a patrol.
- Runs: One deterministic traversal per SHA.
- Target: Every previously earned grade best remains accessible, zero crossed records and zero rank changes from browsing.
- Baseline: pending

### R5 — Progression and play feel

**Promotion and isolation**

- Claim: Every child starts as a Cadet and earns visible, permanent promotions from completed play.
- Metric: Completed questions per promotion, earned ranks, incorrect credits, pilot discrepancies and taps to resume play.
- Method: On the same ANU device or emulator and owner devices, start fresh pilots. Complete three patrols, including a corrected answer, then twelve patrols to reach Grade 1. Switch pilots, restart offline, abandon a patrol and trigger a shield restart. Continue one pilot through 72 saved patrols using real gameplay input. Record debriefs, promotion boundaries and final practice.
- Runs: One deterministic full-ladder traversal per SHA, with three first-promotion playthroughs per SHA for pacing.
- Target: First promotion after exactly three saved patrols, Grade 1 after twelve, all 24 ranks reachable, zero partial or duplicate credits, independent pilots and one-tap replay.
- Baseline: pending

**Difficulty and review**

- Claim: Newly promoted children encounter familiar arithmetic before harder material becomes common.
- Metric: Earlier-grade questions per patrol, destination-band counts, skipped curriculum bands and boundary discontinuities.
- Method: Record the equations and choices displayed during three independently played ladder traversals on ANU. Classify the visible equations against the approved operand and operation table independently of generator metadata. Compare the last patrol before each promotion with the three following patrols. Include a family playthrough of the Kindergarten-to-Grade-1 and addition-to-multiplication transitions on phone and board.
- Runs: Three traversals per SHA. Record the absence of earned promotion on the baseline and sample its selectable grades for comparison.
- Target: At least two earlier-grade questions in every higher-grade patrol, destination allocation of 0/2/4 across each rank, no skipped bands and zero unexplained increases at promotion. In family play, children identify familiar material after promotion and can explain what earns the next rank.
- Baseline: pending

## Docs

| Document | Update |
|---|---|
| `STRUCTURE.md` | Record the rank, curriculum, record-storage and leaderboard responsibilities under their enforced Android homes. |
| `docs/ARCHITECTURE.md` | Explain earned progress, immutable launch identity, SQLite v3, ordered generation and transaction-owned session refresh. |
| `docs/DECISIONS.md` | Supersede the Grade 1 default and manual starting grade. Record completion-based promotion, historical preservation and K–5 arithmetic scope. |
| `docs/FEATURES.md` | Describe the 24 ranks, progress meter, earlier-material rotation, promotion and historical records. Replace the stale editable-grade description. |
| `docs/GOTCHAS.md` | Document historical rules identity, duplicate receipt handling, no inferred credit, finite generation and correction bounds. |
| `docs/ROADMAP.md` | Place earned ranks before later adaptation and longer missions. Refresh the older S2-P validation wording against confirmed release evidence. |
| `docs/plans/astro-math-s2.md` | Add the approved progression override to Chosen scope. Preserve the original owner-ask history and distinguish earned ranks from mission unlocks and future adaptation. |
| `docs/mockups/README.md` | Link the approved rank sheets and explain regeneration. |

## Open questions / assumptions

| Product choice | Recommendation used in this plan |
|---|---|
| How far the ladder goes | 24 ranks across K–5. Extend beyond Grade 5 when the teaching and answer formats support the curriculum. |
| Promotion cadence | 18 completed questions per rank, 72 per grade. Review the first-promotion experience during family play. |
| Accuracy requirement | Completion earns rank. First-try accuracy earns score. No demotion or mastery gate. |
| Existing high-grade pilots | Everyone begins Cadet I. Preserve their selected historical grade, scores and identity, with a clear migration explanation. |
| Partial patrol credit | Credit only successfully saved patrols, consistent with the existing restart and retry contract. |
| Ranked bests | Compare the same earned grade, activity, mission and rules. Keep the prior selectable-grade competition separately accessible. |
| Future adaptation | S2-M may adjust difficulty within the current earned band later. It cannot skip ranks or remove the review allocation. |
| Outstanding approval | The revised progression supersedes the earlier manual-grade design once approved. Follow plan trimming, Chosen scope, owner approval and then the R1 visual approval gate. |
| Release sequence | Rebase against the completed `dk-ac61970e` missed-shot work before final integration. Leave settings and update buttons to `dk-6381d76f`. |