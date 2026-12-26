## Chosen scope (overrides everything below)

**Owner approval (2026-12-25 5:38 PM CT, Mailbox, answer 53437efc):** S2-P screens approved as shown (`docs/mockups/index.html#s11`). Yes to all three calls: streaks, assists and boss move after the five games; 12-question missions get six non-recharging shields; one shop point per score point, glasses 60, piercings 80, hat 100, companions 140 to 240.

Trimmed 2026-12-25. Nothing in the Owner asks table is cut. Each visual slice needs owner-approved mockups (phone and board; compact only for crowded sheets) before building.

Build order:
1. **S2-P local pilots:** guest, nicknames, pictures, switching, grade and appearance per pilot, cockpit portrait, SQLite v2 with safe import, results bound to the pilot.
2. **S2-S companion shop:** balance is completed-run receipts minus purchases.
3. **S2-E wearables.**
4. **S2-L longer missions:** a 6 and a 12 mission, both open, with side progress.
5. **S2-M adaptation, small:** one step up or down within the grade from the last 10 first answers. No pending-assessment machinery or progress summary.
6. **S2a to S2d**, one game at a time. Comet Rush stars show on its result only.
7. **Later, still S2:** S2-X streaks and assists, S2-B boss with third mission, unlock thresholds and restoration. Their shield and escape decisions wait until then. Moving them after the five games is for the owner to confirm; the plan does not drop them.

Simplifications:
- Place files as each slice actually grows; the placement table below is guidance, not a required layout. `GameDatabase` plus one or two stores, not six. No `LegacyCadet` or `LocalStore` split, no separate migration marker (`SQLiteOpenHelper` upgrade transaction), no concurrent-purchase handling beyond one transaction and a disabled button.
- Defer the `SpaceArt` split to S2a (`dk-2dde3ea1`) and the `ui/`, `settings/` extractions until a second game needs them.
- Keep `PlayerSession`, `RunCommit`, the Android SQLite test environment, and at S2a `ActiveGame`/`GameSession`. Tests cover shipped behaviour only.
- Validator blocks: S2-P and S2-S only. Other slices are `Validation: none` (new features with no baseline; covered by tests and family play).
- The Node fast gate runs from `CLAUDE.md` as written; ANU offers only `fastCheck` and `androidDebug`.

Deferred: S2-R presentation, recent-player ordering.

## Owner asks (verbatim)

**Approval required before implementation.** The existing approval covers S1. Obtain owner approval for S2 scope, the product decisions flagged below, and each slice’s revised phone and portrait-board mockups before building its visual changes.

Source: `docs/plans/astro-math-action.md`. Original row numbers retained, including the owner’s withdrawal of row 15. Rows 16, 18 and 19 govern customization. The approved asteroid approach and subsequent playtest rulings govern cockpit behaviour.

| # | Owner's words (verbatim, with source) | Slice | Real-data acceptance check | Status |
|---|---|---|---|---|
| 1 | "Start a new project, working on makeing a game like the old Math Blasters game," - owner, MVP brief, 2026-12-25 | S2-L, S2-B, S2a–d | A family member completes a mission and attempts another on the owner's phone. Review the running game and original artwork together. | kept |
| 2 | "ensure it works for vertical devices like the board and phones not wide like desktops for which the game was originally made." - owner, same brief | All S2 | Complete actual rounds one-handed on the phone and standing at the mounted 22-inch board without rotating, stretching or obscuring answers. | kept |
| 7 | "Also i want it to be a modern math blasters so millenial patents will get some nostalgia out of it" - owner, 2026-12-25 ~1:25 PM CT, relayed by Skippy | S2-L, S2-B, S2a–d | A millennial parent in the family plays it and says it feels like the 90s edutainment space games, while the review finds nothing copied from any one of them. | kept |
| 8 | "There were levels designed for being on the moon aswell" - owner, 2026-12-25 ~1:27 PM CT, relayed by Skippy | S2b | A family member plays a moon-surface level that controls differently from the flight levels and completes it on the phone and the board. | kept |
| 9 | "Keep hyperdrive for now" - owner, 2026-12-25 ~1:37 PM CT, relayed by Skippy | All S2 | The installed app and revised mockups show “Math Hyperdrive”. | kept |
| 10 | "Graphics look good but we're missing the mark on some of the originalty. Able to choose different style games and playing from inside a ship" - owner, 2026-12-25 ~1:45 PM CT, relayed by the supervisor | S2-L, S2-B, S2a–d | A family member enters the ship, chooses and plays each of five distinct games, returns to the hub and pilots the shooter through a first-person cockpit. The owner reviews the experience on both devices. | kept |
| 11 | "Some ability to chose the style of hair and eye color and skin color or emoji eyes for the face." - owner, Mailbox answer 2026-12-25 1:59 PM CT | S2-P, S2-E | A family member customizes their cadet, sees their appearance in the hub and cockpit, and retains it across a restart. Row 16 supplies the approved eye treatment. | kept |
| 12 | "the yellow thing that looks like a flying robot looks like trash lets get some mockups of that individual item," - owner, same answer | S2-S | Compare the installed companions with the standalone designs the owner reviewed. | kept |
| 13 | "use grades" - owner, same answer (to "Kids' ages or grades (sets the starting math)") | S2-P, S2-L, S2-M | Each player picks a school grade and the starting math matches it. | kept |
| 14 | "We should be able to unlock new sidekicks through spending points, starting with tempo." - owner, Mailbox answer 2026-12-25 2:16 PM CT | S2-S | Start with Tempo, earn points through actual patrols, unlock another sidekick, equip it and restart offline. | kept |
| 15 | "Zip needs feet and hands so its not just a floating head." - owner, Mailbox answer 2026-12-25 2:16 PM CT | S2-S | Verify the owner’s subsequent removal decision in row 19 against the installed roster. | dropped by owner (row 19) |
| 16 | "hair shouldent be sticking out of the helmet, No girly lashes, lose the bug eye effect, no eye color think emoji eyes" - owner, Mailbox answer 2026-12-25 2:16 PM CT | S2-P, S2-E | On the phone every hair style stays inside the helmet, eyes are emoji style without lashes, and there is no eye colour choice. | kept |
| 17 | "further customization like glasses or pericings or hats that sit ontop of the helmet can be for points" - owner, Mailbox answer 2026-12-25 2:16 PM CT | S2-E | A player buys glasses, a piercing and a helmet-top hat with earned points, wears them and restarts. | kept |
| 18 | "NO NO NO, you added body to all of them i just wanted feet and hands on ZIP the rest were perfectly fine" - owner, 2026-12-25 ~2:25 PM CT, relayed by Skippy | S2-S | Compare the installed companions with their original floating-head designs. | kept |
| 19 | "i dont like how zip looks at all lets opt to remove it completly" - owner, 2026-12-25 2:32 PM CT, relayed by Skippy (replaces row 15) | S2-S | Zip is gone from the gallery and app; the roster is Ripple, Purl, Fizz, Bud, Prism, Nimbus and Tempo, with no replacement. | kept |
| 20 | "Let's not use Dragon release let's tap the numbers instead and the part that shows the ship Patrol two out of six one out of six at the in the middle of the screen needs to be somewhere off to the side" - owner, S1 playtest 2026-12-25, relayed by Skippy | S2-L, S2-X, S2-B | Play six- and twelve-question missions with direct taps and unobstructed side progress. | kept |
| 21 | "This menu is confusing I don't know if it's on or off I'm also not hearing any sound or sound" - owner, S1 playtest 2026-12-25, relayed by Skippy | All S2 | Change Sound and Motion in the locker and pause menu during real play. Confirm clear ON/OFF states and corresponding behaviour. | kept |
| 23 | "I don't know what's happening after I select the right option there's an asteroid that flies at me and it happens too quickly to know what's happening I thought the point is I'm stopping me asteroids" - owner, S1 playtest 2026-12-25 | S2-L, S2-X, S2-B | Correct shots clear all three asteroids through one beam and fragments. Wrong taps show the incoming impact and worked equation. | kept |

Row 22’s earlier music direction was superseded by the owner’s removal request in `astro-math-v012.md` and the approved approach. Keep effects-only audio. The connected and Family HQ asks retain their existing later slices.

## Goal

Make Math Hyperdrive a complete offline family arcade with independent local cadets, grade-appropriate adaptive missions, earnable customization and five distinct playable stations. **Ship local player switching first**, giving a second child the existing game immediately while establishing who owns every subsequent score, purchase and learning record.

Diagnosis: none (planned S2 feature development following released v0.1.3).

## Placement

`A/` means `src/android/app/src/main/kotlin/com/dirtyredz/astromath/`. `T/` means the matching package under `src/android/app/src/test/kotlin/`. Brace groups enumerate individual files. Introduce each file with its first consumer.

### Android client

| Path | Responsibility and extraction |
|---|---|
| `A/MathApp.kt` | Retain lifecycle binding, portrait viewport, navigation and Back dispatch. Route each new screen. |
| `A/ui/{Control,SessionMenu}.kt` | Extract the accessible canvas control overlay and pause/save/retry menu from `MathApp`. Use activity-specific copy. |
| `A/session/GameViewModel.kt` | Coordinate navigation, foreground state, audio and asynchronous operations. Delegate identity, completion and game-specific simulation. |
| `A/session/{PlayerSession,RunCommit}.kt` | Selected player and loaded profile state. Immutable run ownership, completion snapshot, retry and committed result respectively. |
| `A/session/{ActiveGame,GameSession}.kt` | Introduce at S2a. Extract active-game lifecycle, clock dispatch, completion and replay from the cockpit-specific ViewModel path when the second game exists. |
| `A/players/{Cadet,Locker}.kt` | Preserve appearance and grade choices. Bind them to a selected player. Separate device settings from appearance. |
| `A/players/{Player,PlayerPicker,PlayerEditor,PictureCatalog}.kt` | Stable identity, recent-player selection, nickname and original picture editing, selectable picture definitions. |
| `A/settings/{GameSettings,SettingsSwitches}.kt` | Extract Sound and Motion preferences and move `players/CadetSwitches.kt` here. Shared by locker and pause. |
| `A/storage/GameDatabase.kt` | Keep SQLite open/close, version dispatch and transaction ownership. Replace `GuestStore`. |
| `A/storage/{GameSchema,LegacyCadet,LocalStore}.kt` | Schema and additive migrations, isolated S1 preference decoding, application-facing persistence contract. |
| `A/storage/{PlayerStore,ScoreStore,ProgressStore,ShopStore}.kt` | Player queries, completed-run receipts and comparable bests, mastery/unlocks, balance/ownership/equipment. Participate in caller-owned transactions. |
| `A/storage/SettingsStore.kt` | Device preferences retained across player changes. |
| `A/game/{RunEngine,RunScore,LevelCatalog}.kt` | Variable-length attempt lifecycle, immutable score/outcome summary and authored mission definitions. Extract fixed scoring constants and level rules from `RunEngine`. |
| `A/math/{ProblemGenerator,SkillCatalog,Distractors,Mastery}.kt` | Exact arithmetic generation, grade and difficulty definitions, plausible choices and rolling first-attempt adaptation. Extract the latter three responsibilities from generation or session code. |
| `A/levels/LevelScreen.kt` | Short grade-specific mission list, skill choice, easier option, locks and next mission. |
| `A/hub/{ShipHub,StationCatalog,ShipArt}.kt` | Five stable station positions, availability, dispatch metadata, station illustrations and restored-power state. Extract character drawing from `ShipArt`. |
| `A/results/{Results,DeviceScores}.kt` | Render committed results and local comparable records. Remove direct dependency on `vm.flight.run`. |
| `A/art/{Illustration,Art,Palette,SpaceScenery,Effects,Buttons,ScoreDigits}.kt` | Split `cockpit/SpaceArt.kt` into canvas adapter, primitives, colours, shared scenery, effects and button appearance. Move shared pixel digits from `cockpit/TargetArt.kt`. Addresses `dk-2dde3ea1` before further games reuse the drawing code. |
| `A/players/{CadetArt,PictureArt}.kt` | Move helmet, hair, skin palette and suited cadet drawing from `hub/ShipArt.kt`. Render each selected picture consistently. |
| `A/shop/{ShopCatalog,ShopScreen,Equipment,SidekickArt,AccessoryArt}.kt` | Stable cosmetic definitions and prices, purchase UI, equipped slots and original drawing. Move Tempo out of `SpaceArt`. Add accessories separately. |
| `A/cockpit/{CockpitEngine,CockpitScreen,FlightCanvas,Dashboard}.kt` | Preserve patrol input and timing. Drive variable progress, assists, crew rendering and encounters from engine state. |
| `A/cockpit/{FlightGeometry,AsteroidArt,ShotTimeline}.kt` | Keep projection and asteroid drawing separate. Extract authoritative shot stage, progress and visible feedback milestones consumed by the HUD and accessibility text. |
| `A/cockpit/{Streak,Encounter,EncounterArt}.kt` | Consecutive-answer rewards, salvage-rig rules and boss drawing. Keep these out of the arithmetic engine. |
| `A/cockpit/{TargetArt,TwinHandles}.kt` | Update drawing imports following extraction. Preserve existing target illustration and approved grip geometry. |
| `A/learning/{CorrectionView,WorkedExample}.kt` | Extract operation-specific mathematical explanations from the cockpit presentation. Share worked examples with new activities. |
| `A/audio/SoundCues.kt` | Add short original activity cues only when existing effects cannot express the event. Keep `GameAudio.kt` as the existing playback boundary. |
| `A/catching/{CatchEngine,CatchScreen,CatchGeometry,CatchArt}.kt` | Planet Catch simulation, surface controls, shared collision geometry and scenery. |
| `A/moon/{MoonEngine,MoonScreen,MoonRoute,MoonArt}.kt` | Moon Hop jumping, input, solvable platform routes and lunar scenery. |
| `A/reactor/{ReactorEngine,ReactorScreen,EquationPuzzle,ReactorArt}.kt` | Editing history, column controls, puzzle construction and circuit rendering. |
| `A/bonus/{RushEngine,RushScreen,RingCourse,RushArt}.kt` | Comet Rush flight, steering, returning ring sequences and bonus presentation. |

Keep the existing sibling game-package layout. Moving `cockpit/`, `learning/` and `results/` under `game/` would cause widespread import churn without resolving another responsibility. Reserve `game/` for shared rules. Keep every code file below approximately 800 lines.

### Review assets and supporting files

| Path | Responsibility |
|---|---|
| `docs/mockups/{export,screens,customize,shop,sidekicks,arcade,bridge}.mjs` | Register S2 sheets, reuse original artwork and preserve earlier studies. |
| `docs/mockups/{players,missions,progression,shop-states,catch,moon,reactor,rush}.mjs` | Dedicated S2 review drawings. Extract each activity’s expanded storyboard from the single-frame arcade overview. |
| `docs/mockups/{index.html,README.md}`, `docs/mockups/{phone,board,compact}-s2-*.{html,png}` | Gallery, reviewed revision and approval record, generated review artifacts. |
| `src/android/{gradle/libs.versions.toml,app/build.gradle.kts}` | Add a pinned test-only Android SQLite test environment for migration and transactional tests. Keep production dependencies unchanged. |
| `src/android/app/{version.properties,packaging.test.mjs}` | Advance version and published-code floor at actual release boundaries under the separate signing process. |
| `STRUCTURE.md`, `README.md`, `docs/{ARCHITECTURE,DECISIONS,FEATURES,GOTCHAS,ROADMAP}.md`, `docs/plans/astro-math-action.md` | Living layout, current behaviour, accepted decisions and scope corrections described below. |

## Sequence

### S2-0 — Review gate — essential

Produce the first slice’s mockups immediately. Prepare subsequent sheets ahead of their implementation in separate review work. Each visual slice requires recorded owner approval of its scope, interaction, phone and wall revisions.

Use **412 × 915 phone**, **1080 × 1920 portrait wall** and **360 × 800 compact phone**. Export standalone HTML/SVG and PNG. Review real touch positions, readable numerals, keyboard clearance, feedback and reduced-motion alternatives.

Revision 05 is a reference gallery. Its sample balances, prices, inactive navigation, older cockpit controls and single-frame activities do not establish S2 approval.

Preserve `approach.png`, the twin-handle study and the seven original companion designs. All new artwork, names, interactions, effects and encounters must be original.

### S2-P — Local pilots — essential — **ship first**

**Mockup sheets:** hub with active pilot, instant guest entry, locker, recent pilots, add/edit pilot, keyboard open, duplicate-name selection, picture picker, grade and appearance, cockpit identity, personal results, device bests, loading and save-error states.

1. Extract shared drawing and settings responsibilities. Update imports in `MathApp`, hub, locker, cockpit, teaching and results. Preserve current visuals during extraction.
2. Replace the single guest persistence contract with `PlayerSession`, `RunCommit` and SQLite version 2.
   - Create a durable local guest and opaque immutable player IDs. Permit duplicate nicknames and distinguish them by picture and selection context.
   - Import the existing `cadet` preferences once, including grade, style, hair, skin and `emoji`. Preserve `muted` and `reduced` as device settings. Continue ignoring obsolete `eyes`.
   - Migrate every `patrol.db` version 1 `best(grade, points)` row into the guest’s original six-question Patrol record. Preserve raw totals and existing whole-tens display capped at 60. Never infer attempts, currency or mastery from old bests.
   - Handle fresh installs and upgrades, including preferences without an existing database. Mark migration complete transactionally. A failed migration must remain retryable without deleting saves.
3. Bind each launch to player ID, grade, activity, mission, rules version and unique run ID. Commit a completed-run receipt, best and recent-player order together before results. Retry the same receipt idempotently. Block player switching during an active or pending completion.
4. Change `MathApp`, `GameViewModel`, `Locker`, `ShipHub` and `Results` to consume selected-player state and committed results. Guard against stale asynchronous reads after switching.
5. Start directly in the last selected pilot’s hub, defaulting to the guest. Keep Play immediately available. Support creating, renaming, changing pictures and switching. Show the actual cadet in a compact cockpit portrait alongside the companion without covering instruments.

**Exit:** Two family members can alternate real patrols, customize independently and recover their own records after offline restart and in-place upgrade.

### S2-S — Earn points and unlock companions — essential

**Mockup sheets:** hub and results balance, all seven companions, shop selection, affordable and insufficient funds, purchase confirmation, owned/equipped states, failed purchase, hub and cockpit companion placement.

1. Add earned balance, owned item and equipment persistence in the next additive schema migration. Initialize Tempo as owned and equipped.
2. Credit completed core-game first-answer points exactly once through `RunCommit`. Include eligible S2-P completion receipts when upgrading. Replays earn their actual score. Abandoned runs, automatic restarts and save retries produce no extra credit.
3. Build the shop with previews, explicit purchase confirmation, remaining balance and free switching between owned companions. Validate cost and ownership inside one transaction. Prevent negative balances and repeat purchases.
4. Replace the hardcoded `sidekickSlot()` calls in the `hub/TempoArt.kt` renderer and `FlightCanvas` with the selected companion. Render the original Ripple, Purl, Fizz, Bud, Prism, Nimbus and Tempo designs.

**Exit:** A child earns enough points through ordinary play, buys a companion and sees it after reopening the game.

### S2-E — Wearable extras — essential

**Mockup sheets:** glasses, hoop piercings and helmet-top hat individually and together, shop preview, equipped locker, all supported face combinations, hub, cockpit and results crops.

Reuse S2-S purchasing and ownership. Add independently equipable glasses, piercing and hat slots. Allow removal without losing ownership. Update `CadetArt`, locker, shop, hub, cockpit portrait and results. Keep hair contained, preserve emoji eyes and reserve clearance above the helmet for hats.

**Exit:** Each accessory can be earned, combined, removed and restored independently for each pilot.

### S2-L — Longer Sum Patrol missions — essential

**Mockup sheets:** mission selector with three destinations, introductory mission, locked and unlocked states, twelve-question dashboard, shield treatment, side progress, worked examples, results, replay, next mission and restored hub.

1. Introduce `LevelCatalog` with three missions per grade band, containing 6, 12 and 12 questions. Deliver the first two playable missions here. Show the third as a clearly labelled upcoming boss until S2-B.
2. Remove fixed six-question assumptions from `ProblemGenerator`, `RunEngine`, `GameViewModel`, `ShipHub`, `FlightCanvas`, `Dashboard` and `Results`. Derive counts and ceilings from the active mission. Keep 10 points per first answer, giving ceilings of 60 and 120.
3. Preserve the existing K–5 curriculum. Generate bounded sets with three distinct choices and exactly one answer. For K, permit addition with zero while excluding `0 + 0` so twelve distinct prompts are possible within five. Generate from finite candidate pools instead of retrying indefinitely.
4. Unlock mission two at 5/6 first answers and mission three at 9/12. Persist unlocks per player and grade. Never revoke an earned unlock. Keep replay, easier choices and direct access to the introductory mission.
5. Preserve existing six-question flight rules. Apply the owner-approved longer-mission shield decision described under Open questions. Continue using the 25-second active approach, immediate expiry, one-second wrong-shot travel, three-stage clear, non-recharging shields and 1,500 ms restart interval.
6. Give `CockpitEngine` authoritative visible progress and let `ShotTimeline` own beam, split, clear and impact milestones. Coordinate the existing `dk-52f7b516` and `dk-bf154ca2` work here. Update `CockpitScreen` announcements to match visible events.
7. Compare bests only within matching activity, grade, skill selection, mission length, challenge format and rules version. Retain the legacy six-question record separately where rules differ.

**Exit:** A player earns the second mission through actual play, completes twelve questions, sees the correct denominator and retains both records.

### S2-M — Adaptive learning — essential

**Mockup sheets:** current grade and skill, easier selection, next-mission difficulty indication, worked addition/subtraction/arrays/sharing, first miss, retry, second miss, reveal and progress summary.

1. Extract `SkillCatalog`, `Distractors` and `WorkedExample`. Keep the released grade bounds.

| Grade | Starting material | Within-band progression |
|---|---|---|
| K | Addition within 5 | Smaller groups through sums near five |
| 1 | Addition and subtraction within 10 | Smaller facts through the full range |
| 2 | Addition and subtraction within 20 | Within ten through crossing ten |
| 3 | Multiplication by 2, 5 and 10 | Smaller factors through full families |
| 4 | Multiplication through 10 × 10 and exact division | Smaller facts through mixed full families |
| 5 | Two-digit addition/subtraction and multiplication/division facts | Simpler combinations through regrouping and mixed facts |

2. Define three bounded difficulty steps per applicable skill. Start at the released grade mix. Maintain the latest ten eligible first responses per player, grade and arithmetic skill across completed core games.
3. At the next mission start, move up one step for 8–10 correct, down one for 0–5 and hold for 6–7. Require ten observations and new committed evidence since the previous assessment. Clamp within the selected grade. A one-run easier choice never permanently lowers the selected grade.
4. Accumulate outcomes in memory. Commit history and the pending assessment with the completed run. Exclude retries, reveals, interrupted attempts, automatic restart losses, movement speed, elapsed time and bonus results. Apply the timeout decision below.
5. Update `GameViewModel`, mission selection and results to use the resulting learning state. Never adapt the remaining questions mid-run or change the question list during an automatic restart.

**Exit:** Two players can improve or struggle independently, with observable next-mission changes and no alteration to saved unlocks.

### S2-X — Streaks and assists — essential

**Mockup sheets:** first-hit streak indicators, third-hit activation, time warp, magnetic shield ready/consumed, interrupted streak, Motion OFF and existing correction flow.

Add `Streak` to the cockpit only. Consecutive first answers illuminate the console. A wrong answer or expiry breaks the chain. Every third consecutive first hit arms alternating assists, starting with a 600 ms extension to the next approach, followed by protection against one impact.

Consume protection once. A protected miss still receives teaching, breaks the streak and earns zero. Never multiply points. Clear assists on completion, abandonment and restart. Update `CockpitEngine`, `Dashboard`, `FlightCanvas`, accessibility announcements and cue dispatch together.

**Exit:** A real twelve-question mission exercises both assists without changing first-answer scoring or granting extra mastery.

### S2-B — Salvage-rig boss and station restoration — essential

**Mockup sheets:** third-mission briefing, two-clawed rig, nine fasteners, twin warnings, marked escape route, correct and wrong shots, reduced-motion encounter, partial restoration, victory, replay and illuminated hub.

Unlock the third mission using S2-L’s threshold. `Encounter` owns nine fasteners and scripted warnings. First answers remove one fastener each until all nine are gone. Resolve all twelve questions. Nine first hits restore the corresponding station section. Otherwise report progress and offer replay.

Recommend an automatically followed, visibly marked escape route during warnings, preserving direct number taps. No surprise dodge after a correct shot. Persist restoration per pilot and grade in the same completion transaction. Show previously restored sections when returning to the hub.

**Exit:** Complete both a successful and insufficient-hit boss mission, retain restoration across restart and replay without losing previous progress.

### S2a — Planet Catch — essential

**Mockup sheets:** enabled cargo hatch, hovering ship, equation, falling cells, basket movement, successful catch, uncaught return, wrong catch, teaching, Motion OFF, pause and results.

1. Now extract the common active-game lifecycle into `ActiveGame` and `GameSession`. `MathApp` routes the selected activity. `GameViewModel` delegates simulation and completion. Keep cockpit-specific phases internal.
2. Change `StationCatalog` and `ShipHub` to render all five permanent positions independently of availability. The current `filterNot { it.playable }` layout would remove activated stations.
3. Build one six-question surface mission. Slide the cadet horizontally beneath the hovering ship. Catch the correct numbered cell. Uncaught cells circle back without consuming an attempt. Wrong catches enter the shared teaching flow. Motion OFF offers deliberate lane selection with equivalent arithmetic.
4. Use the existing completion path for first-answer points, mastery, player-specific bests, replay and hub return.

**Exit:** Complete an actual phone level including a missed drop, wrong catch, correction, results and return before beginning Moon Hop.

### S2b — Moon Hop — essential

**Mockup sheets:** enabled lunar airlock, moon surface, target and remaining count, branching equation platforms, low-gravity jump, safe bounce, collected cell, worked correction, reduced motion and results.

Implement three short target groups with two matching landings each. The player selects reachable equation platforms that equal the target. Generate a solvable sequence before launch, with an unambiguous correct choice at each decision and valid decoys. A wrong landing bounces back safely and teaches. Platforms wait indefinitely. Each successful match collects one cell.

Route through `StationCatalog`, `MathApp`, `GameSession` and existing completion/results paths. Preserve selected cadet equipment during jumps.

**Exit:** Complete the moon mission on both physical portrait devices. Confirm that route selection and low-gravity movement feel distinct from flight and catching.

### S2c — Reactor Repair — essential

**Mockup sheets:** enabled reactor, incomplete circuit, scrolling number/operator columns, active equation, undo/reset, submission, false equation, teaching, completed circuit, informational clock and results.

Build six solvable construction puzzles. Generate a valid equation first and constrain the offered columns to prevent unintended solutions. Match operators to the selected grade. Allow free editing, Undo and Reset. Only Submit records an attempt. Reject invalid division and beginner negative values during puzzle generation.

Keep elapsed time informational and paused while backgrounded. Share the completed-run, correction and results path.

**Exit:** Complete a real puzzle set after editing, undoing, resetting and correcting a submitted equation. Confirm edits never affect first-answer credit.

### S2d — Comet Rush — essential

**Mockup sheets:** enabled hyperdrive, bonus announcement, displayed rule, numbered rings, steering, skipped and returning rings, wrong-ring explanation, reduced motion, earned stars, results and hub return.

Build one short eight-collection tunnel flight with an original bonus banner. Use grade-appropriate matching rules. Missed rings return. Wrong selections explain the rule. Make pace celebratory and permit completion without a hard arithmetic cutoff.

Store earned cosmetic stars independently from first-answer points, shop balance, mastery, unlocks and core bests. Display the earned total on the committed bonus result and in the hub.

**Exit:** A family member can choose and complete all five games from the ship, return freely and distinguish the bonus reward from spendable points.

### S2-R — Additional presentation — optional

**Mockup sheets:** illustrated mission cards, cosmetic cadet ranks and expanded station-lighting transitions.

Add original briefing artwork, rank badges and richer mechanical transitions after observing family play. Keep all essential mission objectives, rewards and readable feedback in the preceding slices. Ranks have no effect on difficulty or earnings.

## Tests

Mirror production packages in `T/`. Keep deterministic unit tests separate from real-device acceptance. Introduce tests alongside each slice.

| Test files | Required coverage |
|---|---|
| `storage/{CadetPreferencesTest,GameMigrationTest,PlayerStoreTest,RunCommitTest}.kt` | Fresh database, version 1 upgrade, preferences-only install, all grade records, raw legacy totals, obsolete eyes, duplicate names, migration rollback/retry, transaction rollback and duplicate receipt protection. Exercise actual SQLite through a pinned test-only Android environment on ANU. |
| `session/{GameViewModelTest,PlayerSessionTest,RunCommitTest}.kt` | Update the existing `GuestStore` test double. Cover independent profiles, delayed reads, original ownership during completion, unavailable storage, save retry, abandoned runs, lifecycle interruption and process recreation. |
| `shop/{ShopCatalogTest,EquipmentTest}.kt`, `storage/ShopStoreTest.kt` | Tempo default, seven companions, exact affordability, insufficient funds, repeat taps, concurrent purchase attempts, rollback, re-equipping, compatible accessory slots and player isolation. |
| `game/{RunEngineTest,RunScoreTest,LevelCatalogTest}.kt` | Six and twelve questions, 60/120 ceilings, first-answer-only credit, retry/reveal, restart, 4/6 and 5/6 boundaries, 8/12 and 9/12 boundaries, retained unlocks and comparable record keys. |
| `math/{ProblemGeneratorTest,SkillCatalogTest,DistractorsTest,MasteryTest}.kt` | All grades, skills, step bounds and lengths, finite K generation, exact division, three distinct options, no unintended answers, rolling ten, 5/6/7/8 boundaries, no repeated adjustment without new evidence and explicit easier choices. |
| `cockpit/{CockpitEngineTest,ShotTimelineTest,StreakTest,EncounterTest}.kt` | Retain existing deadline, stale gesture, projection, late-frame and restart coverage. Add variable energy, visible shot milestones, assist alternation and consumption, shield boundaries, nine fasteners and twelve resolved boss questions. |
| `learning/WorkedExampleTest.kt` | Correct joining, removal, arrays and sharing for generated arithmetic, including zero operands and large grade-five values. |
| `hub/StationCatalogTest.kt`, `session/GameSessionTest.kt` | Update the current Patrol-only assertion per release. Stable five-station placement, inactive previews, activity dispatch, pause/Back, completion, replay and hub return. |
| `catching/{CatchEngineTest,CatchGeometryTest}.kt` | Return cycles, collision boundaries, wrong catches, deliberate lane input and paused movement. |
| `moon/{MoonEngineTest,MoonRouteTest}.kt` | Solvable grade-specific routes, unique valid choices, safe bounce, collection count and no duplicate landing credit. |
| `reactor/{ReactorEngineTest,EquationPuzzleTest}.kt` | Solvability, valid operators, reversible edits, reset, submission-only attempts and informational elapsed time. |
| `bonus/{RushEngineTest,RingCourseTest}.kt` | Matching rules, missed-ring returns, completion, separate stars and unchanged core progress. |
| `audio/SoundCuesTest.kt` | Preserve distinct short effects. Cover added cues, muted play and single dispatch per transition. |

## Verification

Run the documented Node 22 gate from the repository root on ANU, in order.

1. `npm ci`
2. `npm run lint`
3. `npm run format:check`
4. `npm run check:unused`
5. `npm test`
6. `dk check`

For mockup changes run `node docs/mockups/export.mjs` with installed Chrome or Edge. Inspect every changed PNG for overlaps, actual dimensions, symbol fit and unintended changes to approved studies. Check compact layouts explicitly.

For each independently shippable Android slice:

1. Submit `anu_sync` and await successful completion through `anu_job`.
2. Submit `fastCheck` through `anu_run`. Await success and inspect the synchronized revision, Kotlin compilation, lint and JVM reports.
3. Submit `androidDebug` serially through `anu_run`. Inspect revision and APK artifact.
4. Confirm the merged manifest remains offline, with no network permission, connected SDK, endpoint, login or credential flow.
5. Exercise physical-device smoke checks in airplane mode, including rapid replay, disabled Sound, Motion OFF, pause/background, process restart, keyboard visibility and reachable portrait controls.
6. Obtain owner comparison against the approved sheets before beginning the next visual slice.

Use the existing `android36-jdk21` profile and checked-in wrapper. No local Gradle, emulator or windowed tests on Valhalla.

**Release continuity:** The inspected tree already contains the signing changes, minSdk 28 and version 0.1.4/code 5. Preserve release ID `com.dirtyredz.astromath.debug` and separate development ID `com.dirtyredz.astromath.dev`. Coordinate actual release increments with `dk-18199fe3`. Verify an in-place signed upgrade from an existing v0.1.3 installation with real saved data. A `.dev` installation cannot establish upgrade continuity.

Before implementation item writes, follow `docket guide`, claim work in the implementation worktree and release it when finished. Keep `dk-9425576c` open for the remaining project scope. Docket returned `DOCKET_NOT_A_REPO` during this read-only planning session, so item bodies were inspected directly. No item changes, builds or tests were performed.

## Validation

The independent `validator` agent owns measurement under `agents/validator.md`. The orchestrator records each pre-change SHA baseline before developer dispatch. Use actual generated questions, actual earned balances and family play on the owner’s phone and mounted 1080 × 1920 board. Record unavailable pre-change features as unavailable. Never substitute seeded profiles, injected scores or gallery examples.

### S2-0 and structural extractions

Validation: none (review assets and behaviour-preserving organization, with owner approval and existing regression tests as gates).

### S2-P — Local pilots

- Claim: Family members can play offline without losing or mixing their progress.
- Metric: Retained profiles and grade bests, cross-player discrepancies, launch and replay taps.
- Method: Record old cadet appearance and actual scores in two grades on v0.1.3. Upgrade in place. Create another player with the same nickname, play different grades, switch, interrupt a run, restart offline and compare both profiles.
- Runs: One deterministic lifecycle per SHA and three launch measurements per SHA.
- Target: Zero lost completed scores or crossed records, at most two taps to begin from launch and one tap to replay.
- Baseline: pending

### S2-S — Companion purchases

- Claim: Earned points buy a lasting companion without double charging or affecting another pilot.
- Metric: Earned points, purchase deductions, ownership and equipped companion.
- Method: Complete actual patrols until Ripple is affordable. Record earnings, select Ripple, confirm twice rapidly, equip, restart, switch pilots and return.
- Runs: One deterministic sequence per SHA.
- Target: Balance equals total eligible earnings less exactly one purchase price, with correct ownership and equipment after restart.
- Baseline: pending

### S2-E — Accessories

- Claim: Purchased accessories remain wearable alongside the approved cadet appearance.
- Metric: Retained equipped slots, incorrect charges and visible clipping.
- Method: Earn and purchase all three extras, combine them with each available hair style and both eye treatments, inspect hub, cockpit and results, then restart.
- Runs: One deterministic sequence per SHA per device.
- Target: All three accessories persist independently, zero repeat charges and no obscured eyes or escaping hair.
- Baseline: pending

### S2-L — Missions

- Claim: Players can unlock and complete longer patrols comfortably while retaining introductory records.
- Metric: Unlock decisions, saved score denominators, elapsed seconds and unusable controls.
- Method: Play introductory missions with four and five first answers, then actual twelve-question missions with eight and nine first answers under the approved shield rules. Time a familiar player’s completed twelve-question missions, including one correction.
- Runs: One deterministic progression sequence and three timed runs per SHA per device.
- Target: Exact unlock boundaries, separate 60/120 records, median twelve-question duration at most 90 seconds and zero clipped or unreachable essential controls.
- Baseline: pending

### S2-M — Adaptation

- Claim: Difficulty follows each pilot’s arithmetic performance within the selected grade.
- Metric: Observed difficulty step changes against recorded first responses.
- Method: Have two actual players complete enough missions to accumulate ten eligible responses in a skill. Record the latest ten across successful, intermediate and struggling sequences. Start the next mission, switch players, abandon a mission and restart offline. Use returning-choice games for additional struggling sequences once available.
- Runs: One deterministic threshold sequence per SHA.
- Target: One step up at eight or more, down at five or fewer, hold at six or seven, with zero changes from unfinished runs or another player.
- Baseline: pending

### S2-X — Assists

- Claim: A child can earn and consume both assists without receiving unintended points.
- Metric: Activation hit number, extra approach milliseconds, shield deductions and score.
- Method: Complete a twelve-question mission with six consecutive first hits. Record the next approach after hit three and deliberately miss after hit six. Repeat after breaking a streak.
- Runs: Three timed approaches per SHA and one deterministic reward sequence.
- Target: One 600 ms extension, one protected impact, no multiplier and no first-answer credit for the protected miss.
- Baseline: pending

### S2-B — Boss

- Claim: The salvage rig visibly rewards first answers and restores the station at the stated threshold.
- Metric: Resolved questions, broken fasteners and retained restoration state.
- Method: Complete actual boss missions with eight and nine first hits. Observe warnings, route, final feedback and the hub after restarting offline.
- Runs: One deterministic sequence per SHA.
- Target: Twelve questions resolved, restoration only at nine or more, no lost restoration on replay and no unexpected post-answer collision.
- Baseline: pending

### S2a — Planet Catch

- Claim: A player can solve equations through continuous catching without being penalized for missed movement.
- Metric: Uncaught drops counted as answers, completed catches and recorded first responses.
- Method: Let a generated correct cell pass twice, catch a wrong cell, complete the correction and finish the activity. Repeat in Motion OFF.
- Runs: One deterministic sequence per SHA per device.
- Target: Zero attempts from uncaught drops, correct teaching and six completed questions with a saved result.
- Baseline: pending

### S2b — Moon Hop

- Claim: The moon delivers a distinct, completable low-gravity platform game.
- Metric: Valid collected cells, remaining count, safe wrong landings and completed routes.
- Method: A family member completes a generated route on the phone and mounted board, deliberately landing on a wrong platform and recovering.
- Runs: One deterministic sequence per SHA per device.
- Target: All six required cells collected, no dead-end route, no duplicate credit and successful return to the hub.
- Baseline: pending

### S2c — Reactor Repair

- Claim: Equation construction allows free experimentation and scores only submitted answers.
- Metric: Edits, submissions, first-answer outcomes and completed circuits.
- Method: Edit actual generated puzzles repeatedly, Undo and Reset, submit one incorrect equation, correct it and complete the set. Pause while editing.
- Runs: One deterministic sequence per SHA per device.
- Target: Zero attempts from edits or elapsed time, accurate submission-based scoring and six solvable circuits.
- Baseline: pending

### S2d — Comet Rush

- Claim: Bonus flight gives a separate reward while preserving core learning and score records.
- Metric: Collected stars, changes to core balance, mastery and bests, playable station count.
- Method: Record a real pilot’s balance and progress, finish a bonus flight after skipping rings, restart and compare. Play each of the five stations from the hub.
- Runs: One deterministic sequence per SHA per device.
- Target: Eight collections available through returning rings, retained stars, zero changes to core records and five independently playable stations.
- Baseline: pending

### S2-R — Optional presentation

Validation: none (additional cosmetic presentation subject to owner-approved sheets and physical review).

The deferred Canvas frame measurement remains S3 under `dk-55a7241f`. Leave allocation profiling and the renderer decision there.

## Docs

| File | Update |
|---|---|
| `STRUCTURE.md` | Declare `art/`, `ui/`, `settings/`, `levels/`, `shop/` and each game package as introduced, including their matching test homes. |
| `docs/ARCHITECTURE.md` | Document identity binding, additive migrations, atomic completion, adaptation, shop transactions, activity lifecycle and separate bonus rewards. |
| `docs/DECISIONS.md` | Record owner-approved difficulty, shields, assists, boss, pricing, player settings and bonus decisions. Correct the obsolete provisional package statement. |
| `docs/FEATURES.md` | Replace the stale S1 validation heading and preview-only descriptions as each activity becomes playable. Preserve approved approach and grip references. |
| `docs/GOTCHAS.md` | Record raw legacy best preservation, migration retries, finite K problem generation, duplicate-name isolation, transaction idempotency and score-format boundaries. |
| `docs/ROADMAP.md` | Replace the stale pending-S1 build description with the released v0.1.3 baseline and track each separately shipped S2 slice. Keep owner-device validation distinct from ANU success. |
| `docs/plans/astro-math-action.md` | Add the accepted S2 sequence and rulings, cross-link the approval record, and correct the dropped S3 performance-ticket reference to `dk-55a7241f`. |
| `docs/mockups/README.md` | Inventory revised sheets, dimensions, owner approval dates and remaining concepts. |
| `README.md` | Describe currently playable local features and supported upgrade path as releases land. |

The action plan’s older untimed Patrol, shield recharge, music, dodge and minimum-SDK descriptions are superseded. The approach document’s deferred allocation rewrite and conditional HUD extraction remain deferred. The MVP’s older garden curriculum, six-level structure and extended adaptation rules do not govern S2.

## Open questions / assumptions

| Owner decision | Recommendation and planning assumption |
|---|---|
| **First playable release** | Ship S2-P alone, followed by the companion shop. Children can share the existing playable immediately, and subsequent purchases have durable ownership. Avoid making the first family release depend on another game or an expanded engine. |
| **Long-mission shields — needs owner OK** | Keep three non-recharging shields and the existing restart on the six-question patrol. Give twelve-question standard missions six non-recharging shields. With three shields, every completed twelve-question patrol already has at least ten first hits, making the 9/12 unlock threshold ineffective. Six preserves pressure while permitting meaningful unsuccessful completions. |
| **Boss survival — needs owner OK** | Make the boss a twelve-question encounter with nine armour fasteners and no early shield restart. Keep visible impact feedback, corrections and the magnetic assist. This lets a player finish below nine and see the promised partial-progress result. |
| **Boss escape — needs owner OK** | Use a clearly telegraphed automatic escape during the two-claw warning. The previous unwanted dodge remains deferred under `dk-fda71973`. |
| **Magnetic shield — needs owner OK** | Protect against one actual shield deduction and its impact animation. The arithmetic miss still breaks the streak and enters teaching. Consume the assist on the next impact, with no stacking or carryover. |
| **Currency and prices — needs owner OK** | Award one spendable point per earned core score point. Accept the gallery prices as a starting proposal: glasses 60, piercings 80, helmet hat 100, Ripple 140, Purl 160, Fizz 180, Bud 200, Prism 220 and Nimbus 240. Tempo is free. Never convert ambiguous S1 bests into currency. |
| **Player identity and settings** | Keep one durable guest, local nicknames and original pictures, with no registration. Allow matching names. Share Sound and Motion across the installation so switching players cannot unexpectedly enable sound or motion. Keep grade, appearance and progress personal. |
| **Adaptation evidence** | Use grade plus operation as the skill key. Exclude unanswered timeouts from mastery because they provide no numerical response. Keep their existing shield and zero-score consequences. Use committed core-game answers across stations and never infer age from grade. |
| **Curriculum and appearance breadth** | Preserve the released K–5 scope and existing free appearance choices. Confirm the family’s grade fit in review. Additional free palettes and expressions from the concept sheets can follow independently. Fractions, decimals and expanded curriculum remain under `dk-7b293182`. |
| **Comet Rush timing** | Use eight returning ring objectives and a celebratory pace. Keep stars cosmetic and independent of shop currency. Avoid a hard cutoff that prevents completion while thinking. |
| **Board timing** | Review every slice on both portrait layouts and exercise ordinary local play on the mounted board when available. Family HQ launch, persistent return, fixed idle deadline and kiosk integration remain S3. Physical board acceptance stays outstanding until that hardware is exercised. |
| **Release ownership** | Assume signing lands independently at 0.1.4/code 5. S2 consumes the verified release channel and advances versions only when a slice is selected for distribution. No signing, CI, account, networking or shared-service work belongs in these slices. |

All essential slices remain in scope. A pending owner decision gates its affected visual or gameplay change while approved, independent slices can proceed.