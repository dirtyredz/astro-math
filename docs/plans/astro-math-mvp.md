## Owner asks (verbatim)

**Approval gate — nothing is built until the owner approves this plan and both the phone and portrait wall-board mockups.** Star Sling's design approvals do not extend to this game.

Source for all rows is the owner, 2026-12-25 at approximately 1:10 PM CT, relayed in the task brief. The quotation is split at individual asks without correcting the wording.

| # | Owner's words (verbatim, with source) | Slice | Real-data acceptance check | Status |
|---|---|---|---|---|
| 1 | "Start a new project, working on makeing a game like the old Math Blasters game," — owner | S1–S3 | A family member plays an original arithmetic action game on the owner's phone, completes a level, earns a score and attempts another level. Review the running game and asset inventory for originality. | kept |
| 2 | "ensure it works for vertical devices like the board and phones not wide like desktops for which the game was originally made." — owner | S1–S4 | Play complete rounds on the owner's phone and mounted 22-inch portrait board. Verify readable questions, reachable answers, unobstructed feedback, player selection and results without rotating either device. | kept |
| 3 | "Its going to follow the same pattern for starsling for being used on the board" — owner | S3–S4 | Launch the signed application from Family HQ under normal kiosk restrictions. Return through the persistent button, Android Back and three minutes of inactivity. Confirm completed scores survive. | kept |
| 4 | "and having accounts" — owner | S5, S7 | Protect several actual players on one phone. Recover the account on a clean phone and compare every synchronized player, best, level and skill progress. Revoke the original phone and confirm access stops. | kept |
| 5 | "family boards" — owner | S5–S7 | Join the family's occupied board from another installation, exchange earned scores in both directions, play an existing shared name, exercise equal member powers and recover the board after its creator leaves. | kept |
| 6 | "and world wide scoreboard." — owner | S5, S7–S9 | Eligible signed-in players from separate households complete ranked turns and see one another's accepted scores. An under-13 installation cannot read or submit World scores, including after sign-in. | kept |

## Chosen scope

Written by the project lead after the plan-trimmer pass. **Where this differs from the text below, this section wins.** No owner ask is cut or narrowed: all six rows stay, spread across the slices.

**Redesign (2026-12-25): [astro-math-action.md](astro-math-action.md) replaces this plan's game concept, art, sound, names, gameplay slices, mockup list and first slice**, including the rows below about them. Its own Chosen scope wins: first slice is the ship hub plus the cockpit shooter. The connected-service, privacy and release decisions here stand. Working name: Math Hyperdrive.

| Item | Ruling | Why |
|---|---|---|
| First mockup round | **Kept, scoped:** S1–S4 screens on phone and wall, plus one preview sheet of the family board and World. Detailed account, family and World flows are mocked and approved before their own slices. Owner confirms this when approving. | The first playable should not wait on screens built much later. |
| S1: one local run on the phone | **Build first** | Smallest real game: addition within 10, three leaves, six questions, bonus tap, retry then reveal, replay, saved best, mute. |
| S1: wide or rotated window handling, wall sizing, `fixtureMode`, geometry/feedback/sound tests | **Deferred** to S3 (`fixtureMode` to S5) | Nothing in S1 needs them. S1's wall layout is judged from the mockups. |
| S2: local players and a short level list across + − × ÷ by grade | **Kept, reduced** | Few levels per grade, not 36. Grades offered depend on the children's ages. |
| S2: adaptive difficulty | **Kept, simple:** one step up or down from recent first answers | No missed-fact mixing or reassessment windows until real play asks for them. |
| S2: relaxed practice mode | **Cut** | Arithmetic is already untimed; missing the bonus costs nothing. |
| Fractions, decimals, place value, K counting | **Deferred** | Add once the players' ages are known and the core loop is liked. |
| S3: six garden variations, tutorial screens, separate skill map | **Cut to** one or two gardens, a first-turn hint and the level list | The target is play without reading. |
| S3 board session, S4 signed APK and Family HQ handoff | **Kept** | Required by the board ask. Copies Star Sling. |
| S5–S8 shared service, family boards, accounts, World | **Kept as direction; each gets its own plan when it starts** | Star Sling's account service is not built yet. Privacy gates, deletion, revocation and Star Sling compatibility tests stay mandatory. |
| S6 membership generations, removal history; S5 compatibility matrix, per-game switches, game registry; Star Sling module extraction | **Cut** from this plan | Machinery for problems not yet seen; extraction belongs to Star Sling's lead. |
| S8 ranked anti-cheat | Server recomputes the score; anything more follows Star Sling | One shared standard. |
| S7 Google sign-in | **Decided in the S7 plan** | The recovery key already meets the accounts ask; a child-directed finding may bar it. |
| S9 | Privacy, deletion and moderation gate is **kept** before World opens to other households. Play bundle and store signing are **deferred** until Star Sling's Play path ships. | No ask requires the store. |
| S10 extras | **Deferred** | Optional. |

**S1 validation (replaces "Immediate portrait play" for S1):** on the owner's phone in airplane mode, at most two taps to the first question, one tap to replay, nothing clipped or unreachable, and a six-question turn completes. The pre-change baseline is "no playable app".

**Before S1 starts:** the owner approves this plan and the phone and wall mockups.

## Goal

Build **Astro Math** (working title), an original portrait-first Android arithmetic arcade game in which a child can immediately play offline, improve at appropriately challenging skills and return for another short run. Use the same application on phones and the Family HQ wall board, with optional recoverable accounts, private family competition and an explicitly joined worldwide competition.

Diagnosis: none (greenfield product with no reported defect).

### Product identity

Keep **Astro Math** in planning and review materials until the owner chooses a name. An existing Android game is already listed as [Times Tables Game: Astro Math](https://play.google.com/store/apps/details?id=com.betterstudy.astro.math), making the working title a particularly poor release candidate.

| Proposed name | Direction | Collision risk |
|---|---|---|
| **Sumwing Grove** | Recommended. Connects arithmetic, flight and the game's illuminated garden. | Unverified. Check similar spellings, stores, domains and trademarks. |
| **Dewskip Digits** | Emphasizes the short jumping action and number play. | Unverified. The component words are common. |
| **Mothlight Math** | Makes the subject and main character immediately apparent. | Unverified. Check existing uses of Mothlight in entertainment. |

These are creative proposals without trademark clearance. Settle the permanent application ID, public release identity and service identifier before provisioning or distributing an installable release.

### Comparable games and felt target

The following comparisons use published product descriptions. Portrait support and listed mechanics are documented by their publishers or distributors. Hands-on performance, learning outcomes and current device compatibility are unverified.

| Game | Documented experience | Lesson for this game |
|---|---|---|
| [PopMath Original](https://apps.apple.com/us/app/popmath-original/id364173598) | Portrait-capable arithmetic matching, operation selection and progressively harder levels. | Make each answer produce a satisfying physical response. Let families choose the skill being practiced. |
| [Number Math Game: Math Puzzle](https://play.google.com/store/apps/details?id=com.samaria.mrmustachio.nsl) | Portrait, one-touch grid challenges with changing rules and time pressure. | Keep the action understandable with one hand. Increase challenge without continually introducing new controls. |
| [Mathematic](https://www.gamepix.com/play/mathematic) | Portrait-capable timed arithmetic with time gained and lost through answers. | Offer a score worth chasing while keeping beginners' practice free of forced timeouts. |

**Felt target.** A child can start playing in two taps or fewer, understand the first action without an adult reading instructions, finish a typical turn in roughly a minute and replay with one tap. An incorrect answer teaches the next move. A confident player can chase a perfect run without selecting harder material simply to earn more points. A parent can join the family competition without creating an account.

## Placement

### Existing tree and reference findings

Astro Math now has onboarding commit `2a23eae`, including `CLAUDE.md`, `STRUCTURE.md`, living docs, Node tooling and script templates. There is no game, Android build or server implementation to extract.

Update `STRUCTURE.md`'s enforced Layout before introducing the corresponding homes. Preserve `src/script-run/` verbatim and keep owner-operated steps in `scripts/owner/` under the existing conventions. Declare new homes for Android, release tooling, CI, mockups and tests as their slices land.

The reference is Star Sling main at `dc56c2b`, its private-board branch `work/dk-14706238/s2d` at `cb821ba`, and account mockups `work/dk-7fed9e04/smockups` at `07b6de9`.

| Area | Actually present | Consequence |
|---|---|---|
| Android | Native Kotlin/Compose application, local SQLite scores, player pictures, sound, kiosk session and signed APK pipeline. | Reuse the engineering pattern and board contract. Create original game code and presentation. |
| Production-shaped server | `src/worker/{index,access,scores,pictures}.ts`, D1 migrations 0001–0005, installation bearer tokens, one name-keyed scoreboard and game-specific score validation. | No reusable account service exists on main today. Do not register Astro players against these routes. |
| Private boards | Unmerged S2 branch implements membership, invitations, moderation and migration 0006. Its invitation and removal powers remain creator-specific. | The branch needs the amendments in the accounts plan before reuse. Its broad legacy admission and incomplete sharing switch are unsuitable defaults. |
| Accounts and World | `docs/plans/star-sling-accounts.md` and approved account mockups describe the intended system. Account recovery, device ages and World remain planned. | Treat the shared service as an explicit dependency. The latest owner answers override contradictory early draft sections and the mockup README's pending-review label. |
| Board | Star Sling's `MainActivity`, `board/BoardSession.kt` and Family HQ's actual launcher implement a fixed three-minute return contract. | The earlier Android plan's configurable timeout is historical. Family HQ already has Star Sling-specific integration that does not automatically cover another package. |
| Orientation | Existing game mockups include a 1080 × 1920 board. Account mockups use 960 × 540 landscape wall screens. Family HQ's `docs/GOTCHAS.md` confirms a mounted 1080 × 1920 portrait board. | Redesign every wall screen for portrait. |
| CI | Star Sling's `anu.commands.json` declares `fastCheck`, `androidDebug` and `androidStaging`. Main lacks the staging build type found on the private-board branch. | Add each remote command alongside its actual build target. Play distribution is still planned there. |

### Shared server decision

**Use one shared Cloudflare Worker and D1 deployment for accounts, private boards and both games' separately scoped data.** Extend the service being developed by Star Sling's lead. Keep the Android applications independent.

This choice gives the family one account, one recovery mechanism and one set of board memberships. It avoids creating two competing credential systems and avoids synchronization between duplicate membership databases.

The shared service owns these boundaries.

| Shared resource | Scope |
|---|---|
| Account, credential verification, recovery, session revocation and deletion | Shared identity. Each application receives its own installation credential and session. |
| Device age, consent and product enrollment | Recorded per application installation. No automatic transfer of permission between games. |
| Private board and membership | Shared board identity and equal member powers. An installation explicitly joins or enables access through the approved flow. |
| Player | Stable opaque identity, independent of display spelling. Shared board access and ownership of a personal save remain distinct. |
| Progress, selected picture and personal best | Keyed by game and player. Each game owns its progress format, rules version and original picture catalogue. |
| Family score and World participation | Keyed by game, competition and player. Joining World in one game grants no enrollment in the other. |
| World aliases, accepted runs and ranks | Separate per-game collections. Never mix balloon totals with arithmetic results. |

**Star Sling lead handoff, outside this repository.** Agree the versioned contract in `docs/shared-service.md` before S5. The following are proposed homes in the service repository, reconciled against its integrated account branches by its lead.

- `src/worker/{index,routes,access,limits,maintenance}.ts` — extract dispatch, authentication, limits and cleanup from the original entry point and access module. Preserve every published Star Sling route and response.
- `src/worker/accounts/{accounts,sessions,google,recoveryKeys,consent,deletion}.ts` — implement the planned shared identity lifecycle, scoped application clients and permitted provider audiences.
- `src/worker/boards/{membership,invitations,players,moderation}.ts` — extract reusable board operations from S2's `boards.ts` and moderation handlers. Implement current-member authorization, equal powers, removal generations and shared-board recovery.
- `src/worker/games/{registry,progress}.ts` — maintain the allowed games and versioned save envelopes. Validate authorization and size before dispatching to a game's rules.
- `src/worker/games/math/{progress,runs,scoring}.ts` — validate the arithmetic game's progress, issued challenges and scores independently of Star Sling's timing rules.
- `src/worker/world/{participation,words,standings,ranks,moderation}.ts` — scope enrollment, aliases, rankings and visibility by game and competition.
- `db/migrations/` — additive migrations for account, membership, game enrollment, progress, scores, receipts and deletion state. Allocate numbers against the merged tree. Preserve 0001–0005 and existing Star Sling data.
- `tests/worker/` — compatibility, authorization, lifecycle and arithmetic contract tests. Extend deployment, moderation and staging tooling under `scripts/cloudflare/` and bindings in `wrangler.toml`.

Star Sling's existing caller chain is `GameViewModel` → `ScoreRepository` and `PictureRepository` → `ScoreApi`. Its private-board branch adds `SharingSession`, `BoardApi`, `BoardStore` and `BoardScreen`. Its lead must adapt these callers to the shared identity and product boundaries while retaining legacy client compatibility. Existing score authentication, `timingVersion` formats and the `?totals=1` projection stay intact.

The shared service must never accept an arbitrary client-supplied game identifier as authorization. Bind the game to the issued session and check current membership, eligibility, consent and deletion state on every relevant operation.

**Tradeoff.** Releases and outages of one shared service affect both games. This also places arithmetic-specific server validation under another lead's deployment authority. Accept that dependency for the first two games, with isolated staging, separate rollout switches and compatibility tests. Do not introduce a shared Android library or general game platform before comparable implementations reveal real duplication.

If Star Sling's lead cannot support this contract, continue the local and signed board releases. Return the server choice to the owner before introducing a separate account deployment. No second Worker, D1 binding or independent credential store is planned in Astro Math.

### Astro Math files

`A/` denotes `src/android/app/src/main/kotlin/<approved-package-path>/`. `T/` denotes its matching `src/android/app/src/test/kotlin/<approved-package-path>/`. Brace groups enumerate individual files.

| Path | Responsibility and reason |
|---|---|
| `STRUCTURE.md`, `CLAUDE.md`, `README.md` | Enforced homes, developer gates, installation and handoff instructions. |
| `docs/plans/astro-math-mvp.md`, `docs/shared-service.md`, `docs/family-hq-handoff.md`, `docs/privacy.md` | Product specification, service contract, board contract and reviewed data lifecycle. |
| `docs/mockups/{index,phone-*,board-*}.html`, corresponding PNGs and `README.md` | Original static design reviews with approval records, separate from production rendering. |
| `src/android/{settings.gradle.kts,build.gradle.kts,gradle.properties,gradlew,gradlew.bat}`, `src/android/gradle/{libs.versions.toml,wrapper/*}` | Pinned Android toolchain, wrapper and aggregate headless check. |
| `src/android/app/{build.gradle.kts,version.properties}`, `src/android/app/src/main/AndroidManifest.xml` | Application identity, variants, minimum SDK, versions and minimal permissions. |
| `A/{MainActivity,MathApp}.kt` | Activity lifecycle and Compose navigation only. |
| `A/board/{BoardSession,BoardChrome}.kt` | Board launch, input deadline, exit and persistent return controls. |
| `A/game/{RunEngine,RunRules,RunScore,LevelCatalog}.kt` | Pure run state, action timing, scoring and authored level progression. |
| `A/math/{SkillCatalog,ProblemGenerator,Distractors,Mastery}.kt` | Grade bands, solvable questions, distinct plausible choices and bounded adaptation. Independent of drawings and Android. |
| `A/session/{GameViewModel,PlayerSession,RunCommit}.kt` | Screen state, selected identity and durable completion. Keep network coordination outside the ViewModel. |
| `A/play/{PlayScreen,PlayfieldCanvas,PlayfieldGeometry,CharacterArt,PlantArt,Feedback}.kt` | Touch, drawing, shared geometry, original characters, scenery and feedback. |
| `A/audio/{GameAudio,SoundCues}.kt`, `src/android/app/src/main/res/raw/` | Lifecycle-aware original effects and committed audio files. |
| `A/players/{Player,PlayerPicker,PlayerEditor,PictureCatalog}.kt` | Local identities, recent players and original selectable icons. |
| `A/levels/{LevelScreen,SkillScreen}.kt`, `A/results/ResultScreen.kt` | Skill choice, progress map and replay or switch-player decisions. |
| `A/storage/{GameDatabase,GameSchema,PlayerStore,ProgressStore,ScoreStore}.kt` | Transactional SQLite storage, migrations and separate player, progress and score queries. |
| `A/settings/{SettingsScreen,GameSettings,HowToPlayScreen}.kt` | Sound, accessibility, practice preferences and visual tutorial. |
| `A/network/{ApiClient,InstallationStore,SyncCoordinator}.kt` | Scoped transport, protected installation credentials and event-driven synchronization. |
| `A/family/{FamilyApi,FamilyStore,FamilyRepository,JoinScreen,BoardScreen,MemberScreen}.kt` | Private-board access, scoped cache, invitations and moderation. |
| `A/account/{AccountApi,AccountSession,SaveRepository,AccountScreen,RecoveryScreen,RestoreScreen,DeletionScreen}.kt` | Optional account, explicit protection, recovery, conflict preview and deletion. |
| `A/privacy/{DeviceEligibility,SharingControls,PrivacyScreen,ConsentScreen}.kt` | Device-level restrictions, adult actions, consent and withdrawal. |
| `A/scores/{DeviceScoresScreen,FamilyScoresScreen,ScoreStatus}.kt` | Local and private standings with honest synchronization states. |
| `A/world/{WorldApi,WorldStore,WorldRepository,WordBuilder,WorldJoinScreen,WorldScoresScreen}.kt` | Independent competitive enrollment, ranked attempts, aliases and bounded standings. |
| `src/android/app/src/main/res/{values/*,drawable/*,mipmap-*/*}` | Strings, accessible theme, app icon and original static assets. |
| `anu.commands.json`, `.github/workflows/android-release.yml` | ANU command definitions and trusted tag release workflow. |
| `src/android/releases/{contract,stage,draft-assets,publish}.mjs`, `src/android/releases/signing-certificate.json` | Unsigned provenance, publisher and public signing certificate pin. |
| `scripts/android/install.ps1`, `scripts/release/provision.ps1`, `scripts/ci-runner/install.ps1` | Explicit-device installation, owner-approved signing setup and isolated ANU runner provisioning. |
| `tests/releases/*.test.mjs`, `tests/contracts/*.test.mjs`, `T/` | Publisher checks, shared-service consumer contract checks and Android headless tests. |
| `package.json`, `package-lock.json`, `knip.json`, `.prettierignore`, `.gitignore` | Integrate new tests and tooling without dropping the existing wrapper gate. Exclude generated build artifacts. |

Keep code files below approximately 800 lines. Split orchestration, persistence or rendering by responsibility before reaching that point. No new general-purpose utility module.

## Sequence

### Before S1 — design and approval gate — essential

Produce review materials only. No application scaffolding, assets for production, server implementation, provisioning or builds before both approvals.

Use Star Sling's account mockup branch as a reference for flow coverage. The original presentation here should feel like an illuminated nocturnal garden made from cut paper, with deep green and indigo shadows, warm lanterns, cream numerals and a small courier moth with folded leaf-shaped wings. Each successful flight brings another plant to life. Avoid borrowed characters, spacecraft, weapons, music, layouts, balloon mechanics and recognizable game imagery.

Create static HTML/SVG sheets with headless PNG exports. Review phone at 412 × 915 plus a compact 360 × 800 check, and the wall at 1080 × 1920. Show both approved sizes for every applicable flow.

| Review sheet | Required states |
|---|---|
| Entry and players | First launch, instant guest play, recent players, add/edit player, picture choice, keyboard open, switch player. |
| Learning | Grade and skill choice, illustrated tutorial, practice settings, locked and completed levels. |
| Gameplay | First question, correct flight, bonus timing, wrong answer and explanation, second chance, level transition, pause and reduced motion. |
| Results | Completed run, personal best, skill progress, replay, next level and offline save. |
| Standings | Device, Family and World eligibility states, empty lists, ties, current player, pending synchronization and network failure. |
| Family | Create, enter code, join occupied board, duplicate spelling, shared player selection, invitation, moderation, removal, reporting, sharing switch and leave. |
| Accounts on phones | Protect saves, credential choices, age and consent, conflicting saves, recovery, all-player restoration, lost-device revocation and deletion. |
| World on eligible phones | Sign-in requirement, separate opt-in, alias builder and preview, ranked start, accepted and rejected results, rankings, report, hide and withdraw. |
| Privacy and settings | Sound, accessibility, help, parent controls, retention summary, deletion request and version. |
| Family HQ wall-specific | Tile destination, standing-height picker, reachable controls, restricted scores, adult sharing settings, persistent return, idle warning and exit. Keep personal credentials and recovery keys off the wall. |

Show the wall version of every local and private family screen. Annotate deliberately unavailable phone-only flows and the wall's restricted experience.

Owner approves the product direction, layout, interaction, age and sharing presentation, and both device sets. Record approval and the reviewed revisions.

### S1 — one small playable local run — essential

First implementation slice. Deliver a small debug APK with one complete game loop.

1. Declare the Android and test homes. Establish one Kotlin/Compose app, Gradle wrapper, SDK 36/JDK 21 ANU profile, debug suffix and `fastCheck`/`androidDebug`. Follow Star Sling's minimum SDK 26 and JVM 17 baseline unless the device inventory requires another choice.
2. Implement addition within 10, three answer choices and a six-question garden level. Use a single local guest. Give each answer a stable position until resolution.
3. The moth carries a glowing drop. A question appears above three numbered leaves. Tapping the correct leaf launches the moth and lights its flower. During flight, a shrinking light ring signals one optional second tap on that leaf for a bonus. Arithmetic controls progression. Missing the bonus never loses the answer.
4. A wrong choice dims that leaf, shows a brief visual explanation using grouped lights and allows another attempt. Reveal the solution after a second miss. Continue the run without lives or a game-over penalty.
5. Award 10 points for a first-answer success and 2 for its successful bonus. A corrected answer advances without points. Ignore additional touches after a choice has committed. End after six resolved questions, show the score out of 72 and offer one-tap replay.
6. Use elapsed resumed time for the bonus, initially a 1.2-second flight with a visible 450-millisecond opportunity. Keep visuals, hit detection and scoring on the same timeline. Pause when backgrounded.
7. Render the approved original moth, leaves and first garden. Play one correct-answer cue and one completion cue, with mute. Save the guest best locally.

Keep the question and flight area above the answer controls. Put answer pads in the lower portion of the portrait view with generous separation. Use at least 56 dp phone targets and larger standing-height wall controls. Respect cutouts and system insets. On wider or rotated windows preserve the portrait play column and extend scenery into surplus space.

**Exit check.** A family member completes and replays an actual six-question turn in airplane mode on the phone. The build contains no server endpoint, installation registration, accounts, authorization prompt or network permission.

### S2 — local family play and adaptive learning — essential

Extend the S1 callers through `PlayerSession`, `RunCommit` and the SQLite stores.

- Add multiple local players, original selectable pictures and separate stable IDs. A matching name never merges identities automatically.
- Commit completed score, skill progress and recent-player order together before showing results. Retain completed runs through process death and upgrades. Discard interrupted runs without changing mastery.
- Provide six levels per grade band, with a six-question introductory level and subsequent twelve-question runs. Teach one skill, mix it with earlier material, then finish the band with a review. Unlock the next level after at least five of six or nine of twelve first-answer successes. Allow replay and an explicit easier skill choice.
- Give players a relaxed practice mode with no bonus deadline. Keep practice and competitive records separate.

| Grade band | Starting material | Later material |
|---|---|---|
| K | Count illustrated groups to 5, match numerals | Count to 10, compare groups, make 5 |
| 1 | Addition and subtraction within 10 | Within 20, missing addends |
| 2 | Place value and tens | Addition and subtraction within 100, regrouping |
| 3 | Equal groups, multiplication by 2, 5 and 10 | Remaining facts through 10 × 10 and exact division |
| 4 | Multi-digit addition and subtraction | Larger multiplication, exact division, equivalent visual fractions |
| 5 | Fraction comparison and common denominators | Decimal place value, addition and subtraction to hundredths |

These are proposed US-oriented skill bands for the MVP. Avoid claiming curriculum certification. Grade choice controls content only and never establishes age eligibility.

**Adaptive rule.** Track the last ten first attempts per player and skill. After ten, advance one difficulty step at eight or more correct, step back at five or fewer, otherwise hold. Reassess after five additional attempts. Keep progression inside the selected band unless the player chooses another. Mix one previously missed fact into every four questions where available. Never raise difficulty because of motor speed. Provide an illustrated hint after repeated mistakes.

Generate exact, unique answers and plausible distinct distractors. Exclude negative beginner results, division by zero, accidental remainders and equivalent fraction duplicates. Use integer representations for decimal and fraction calculations.

### S3 — finished portrait experience and board session — essential

- Complete the illustrated gardens, original picture set, transitions, results, skill map and tutorial. A completed level illuminates a new section of the garden. Six environment variations can reuse the same drawing primitives.
- Finish original short sounds for launch, answer, bonus, correction, level completion and personal best. Keep cues gentle, controlled by media volume, individually distinguishable without depending on pitch alone, and silent while backgrounded or muted.
- Support reduced motion, large readable mathematical symbols, clear focus and accessibility labels, shape-plus-colour feedback, and no reliance on sound to play.
- On the wall, enlarge numbers and invitation controls and keep primary actions within the lower reachable area. Reserve the upper area for the prompt and decorative progress. Keep the return action away from answer targets.
- Have `MainActivity` open `BoardSession` only for the boolean `<applicationId>.extra.BOARD_MODE` extra. While active, display **Back to Family HQ** on every screen and keep the screen awake while visible.
- Reset a fixed 180-second elapsed-time deadline on touch, key and text input. The return action, Android Back and deadline finish the activity. Preserve committed scores and discard the current unfinished run. Phone launches have ordinary navigation and no kiosk timeout.
- Make the app usable across configuration changes without forcing a desktop layout or using a landscape-only lock.

### S4 — signed local release and Family HQ handoff — essential

Deliver the same signed APK to the phone and wall before making the online system a requirement.

1. Establish an isolated ANU release runner outside its purgeable CI workspace. Admit trusted reviewed `vX.Y.Z` tags from main only. Keep fork workflows off the runner.
2. Provision a **new** signing identity and broker profile for this application. Commit only the public certificate pin. Skippy owns provisioning and signing approval.
3. ANU verifies the tag, runs the Android gate and stages the unsigned APK with repository, source SHA, tag, version, run ID, attempt and SHA-256 in matching run artifacts and a draft.
4. Skippy invokes the onepassword tool `sign_android_release_profile` with the new profile, tag and successful run ID. The publisher verifies provenance, package, forward version and signing certificate, signs off ANU, verifies the downloaded draft and publishes the APK with `SHA256SUMS`.
5. Install in place on the phone and through the board's authorized maintenance process. Verify the signer, installed version, saved progress and restored kiosk state.

**Family HQ lead handoff.** Supply `docs/family-hq-handoff.md` with the final package and activity, explicit boolean extra, approved tile icon and label, release repository, stable tag convention, APK filename, checksum filename, certificate fingerprint and return contract.

Request that its lead provide the tile, package visibility, allowlist, permission readback, managed/locked launch checks, update coordination and visible failure handling. Launch the explicit `<applicationId>/.MainActivity` from the resumed Family HQ activity in its existing task without `NEW_TASK`. Family HQ stays underneath. Astro Math never starts or stops lock task, changes device ownership or manages kiosk policy.

No Family HQ files are changed under this plan. Its current Star Sling launcher and pinned updater are package-specific. Physical kiosk acceptance depends on its lead shipping the integration.

**Tradeoff.** Direct phone installation is manual initially. This avoids embedding an updater before distribution channels are settled.

### S5 — shared service and child-privacy foundation — essential

This slice depends on the Star Sling lead accepting the shared contract. Local S1–S4 work remains independently releasable.

1. Agree application audiences, versioned requests, opaque IDs, progress schema, invitation semantics, deletion generations, error states, rate limits and independent per-game switches. Document the compatibility matrix.
2. Have the service lead supply isolated staging, incremental D1 migrations, scoped credentials, the amended family permissions and arithmetic service handlers. Require old Star Sling client regression tests before enabling any shared deployment.
3. Add a separate staging Android build with an isolated origin. Fixture mode stays completely local. Do not ship staging credentials or endpoints in release.
4. Introduce `InstallationStore`, `ApiClient`, device eligibility and sharing controls. A fresh installation makes no account, score, provider or analytics request before the corresponding deliberate online action.
5. Complete a data-flow and audience review before enabling child-connected features. Treat this children's arithmetic game as primarily child-directed for the initial privacy design. Obtain a documented determination before relying on mixed-audience exceptions.

**Privacy requirements**

- Apply Star Sling's device-level bands Under 13, 13–17 and 18+. Never infer age from a name, grade, picture or score. Unknown eligibility receives restricted treatment. Changing players does not change the installation's status.
- Under-13 installations can participate in private family boards through the approved consent path. Block World reads, enrollment, submissions and cached views regardless of account state. Enforce server-side as well as in the UI.
- A device age screen and adult settings gate alone do not establish parental consent. Resolve collection of installation identifiers, typed nicknames, progress and board disclosure before enabling them. Implement verifiable parental consent where required, including separate disclosure permission where applicable. Keep local play available while consent is absent or withdrawn.
- No advertising, behavioral analytics, third-party tracking, chat, public typed names, location, contact imports, microphone, camera or unnecessary identifiers. Review every SDK and actual network destination.
- Store only consented identifiers, protected account references, selected pictures, minimal progress, earned bests and necessary moderation or abuse records. Keep individual practice answers and learning history local wherever possible.
- Publish understandable parent notices, security responsibilities, retention schedule, review and deletion mechanisms. Target immediate visibility removal and revocation, with active-system erasure within 30 days subject to the approved retention policy. Document backups and legally necessary exceptions.
- Verify the design against the [FTC COPPA compliance plan](https://www.ftc.gov/business-guidance/resources/childrens-online-privacy-protection-rule-six-step-compliance-plan-your-business), [COPPA FAQ](https://www.ftc.gov/business-guidance/resources/complying-coppa-frequently-asked-questions), [Google Play Families policies](https://support.google.com/googleplay/android-developer/answer/9893335?hl=en) and [Google API Services User Data Policy](https://developers.google.com/terms/api-services-user-data-policy).

**Release gate.** Consent and audience classification are unresolved product obligations. No real child data leaves the application until the actual implementation and disclosures have passed review. A primarily child-directed classification may preclude Google Sign-In here even if Star Sling supports it.

### S6 — private family boards and offline synchronization — essential

Connect the family screens to the shared service. Keep private membership usable without a personal account.

1. Create or join one active family board per installation through a hashed, single-use, 15-minute invitation. Reject expired or reused codes without changing existing membership.
2. Display the shared roster after joining. Any current member device can play any shared name, invite another installation, moderate, remove names and leave. No creator privileges or hand-approved personal links.
3. Keep personal saves separate. An unrelated installation typing the same spelling gains no private access. A joined device selecting that shared name gains board play, never account ownership or personal recovery access.
4. Support filtered private nicknames, terms, adult sharing controls, report, hide and removal. Make operator reports independent of member removal. Disabling sharing stops every relevant write, including picture changes.
5. Store shared board data on the service. Creator departure or account deletion leaves the board available to other members. A new installation rejoins through another member's code. A player's deletion removes their entries while preserving everyone else's.
6. Bind each run to the original player, game, board, rules version and membership generation. Persist offline improvements transactionally. Flush on eligible completion, foreground, standings entry or manual refresh. Coalesce requests and perform HTTP outside SQLite transactions.
7. Show saved-on-device, waiting-to-share, shared and rejected states. A delayed reply cannot clear a newer improvement. Leave, revocation, removal or consent withdrawal invalidates pending writes and scoped caches. Never re-register silently into a revoked membership.

Family rankings compare matching challenge formats and grade tracks. Display personal improvements and completed levels separately. A kindergarten practice result is never compared directly with a fifth-grade competitive result.

### S7 — optional accounts, protected saves and recovery — essential

Add personal protection without changing the guest launch.

- Offer account creation and recovery through the shared service's recovery key. Offer equivalent Google authentication only where the approved audience classification and provider terms allow it. No Google-only functionality.
- Confirm that a recovery key has been saved. Store protected verification material on the service, keep credentials in protected device storage and provide revocable sessions. Avoid secrets in logs, backups or shared screens.
- Preview local and remote players before attaching a save. Require a deliberate choice for conflicting identities. Never merge by name. Preserve unrelated local-only players.
- Restore **all** players protected by the account, with synchronized pictures, bests, level unlocks and bounded mastery summaries. Display outstanding local changes separately. Explain what cannot be recovered before data has synchronized.
- Provide lost-device revocation, sign-out, player deletion, account deletion and an accessible public deletion-request route. Distinguish deletion of a game's participation from deletion of a shared account, including the consequences for Star Sling.
- Keep account management and recovery keys on phones. The wall uses family access and local players. Board membership never restores personal account data.

### S8 — worldwide competition — essential

Introduce World as its own explicit, signed-in competition.

1. Require eligible device status, a valid account session and explicit enrollment. An eligible signed-out phone may show the sign-in explanation. Restricted installations receive no World content or cached standings.
2. Choose an original public alias from reviewed garden-themed word banks with preview and reroll. Publish only the alias, approved picture, accepted score and rank. Never expose a private nickname, household, grade enrollment, account identifier or location.
3. Offer a fixed twelve-question challenge per selected skill track and rules version. Use a common reviewed difficulty distribution and equivalent server-issued questions. No adaptive substitutions, skipped starts or carried scores in ranked runs.
4. Use the same 10-point arithmetic and 2-point action rule, yielding a maximum of 144. Keep separate personal, family and competitive records. The challenge label describes the mathematics without identifying a player's age.
5. Issue a short-lived, single-use ranked attempt bound to the player, session, game, challenge and rules version. Validate answers, ordering, elapsed-time plausibility and bonus claims on the service. Recompute the score and accept idempotent retries. Such checks reduce implausible submissions without proving honest play.
6. An unissued offline run remains local. A completed issued attempt may retry within its documented validity window. Show acceptance before changing rank. Never promote historical practice scores automatically.
7. Provide one indexed leading page of at most 100 entries plus the player's own rank. Equal scores share rank. Include reporting, hiding, withdrawal and moderation. Bound request rates, body sizes and database reads.
8. Keep adaptive progress independent of competition. A rank or leaderboard position never determines a child's learning level.

**Tradeoff.** The small score range produces ties. Shared ranks and difficulty-specific boards preserve a comprehensible scoring rule and avoid rewarding faster reading over correct arithmetic.

### S9 — controlled public release — essential

- Verify account deletion in-app and through the published web path against [Google Play's account deletion requirements](https://support.google.com/googleplay/android-developer/answer/13327111?hl=en).
- Complete consent, audience, privacy policy, Data safety, content rating, SDK inventory, moderation, support and launch-country review. Inspect real traffic from restricted devices and eligible signed-in devices.
- Add a Play distribution variant with no self-installer, package-install permission or direct-release updater. Add ANU's Play check and unsigned AAB build.
- Establish the Play upload credential and compatible distribution signing choice before enrollment. Star Sling's current publisher handles APKs. AAB signing requires a reviewed publisher path and the appropriate broker profile. Follow [Android's Play App Signing guidance](https://developer.android.com/studio/publish/app-signing).
- Run a closed household pilot followed by limited external testing. Monitor moderation, recovery failures, unfair scores, service cost and child privacy. Expand only after the service and app rollout switches have been exercised.
- Preserve the direct signed board path. Support rollback through disabling individual online features and publishing a higher version with the original signing identity. Never depend on destructive D1 rollback.

### S10 — subsequent enhancements — optional

Add original background music with independent controls, direct-phone update checking, additional garden collections, expanded curriculum and more competitive formats after observing real play. Revisit stronger competitive integrity controls if pilot evidence warrants them.

## Tests

Mirror production packages in `T/`. Use deterministic generators and clocks for automated coverage. These tests support engineering confidence. The owner acceptance checks use real completed play and installations.

| Test home | Coverage |
|---|---|
| `T/game/{RunEngine,RunRules,RunScore,LevelCatalog}Test.kt` | Correct and corrected answers, scoring bounds, duplicate touches, bonus boundaries, pause, lifecycle interruption, replay and unlock rules. |
| `T/math/{ProblemGenerator,Distractors,Mastery}Test.kt` | Every grade and skill, unique correct answer, valid distractors, exact arithmetic, mastered and struggling sequences, bounded difficulty and previously missed facts. |
| `T/play/{PlayfieldGeometry,Feedback}Test.kt` | Portrait compact phone and wall dimensions, insets, visible target correspondence, overlapping input and reduced motion. |
| `T/audio/SoundCuesTest.kt` | One cue per transition, mute, backgrounding, interruption and resume. |
| `T/storage/{GameSchema,PlayerStore,ProgressStore,ScoreStore}Test.kt` | Fresh database, every upgrade path, transaction failure, isolated player IDs, saved maxima and deletion. |
| `T/board/BoardSessionTest.kt` | Opt-in extra, exact idle boundary, touch/key/text reset, immediate exits, no phone timeout and retained completed turns. |
| `T/session/{PlayerSession,RunCommit}Test.kt` | Switches during completion, interrupted runs, identity binding and saved results before retry. |
| `T/network/SyncCoordinatorTest.kt` | No guest traffic, offline queue, coalescing, delayed acknowledgment, rejection, revocation and consent withdrawal. |
| `T/family/{FamilyRepository,FamilyStore}Test.kt` | Joining, membership changes, equal powers, stale updates, shared name use, removal, board survival and household isolation. |
| `T/account/{AccountSession,SaveRepository,Recovery}Test.kt` | Multiple players, recovery-key route, permitted provider route, conflicts, lost-device revocation, deletion and no accidental board ownership. |
| `T/privacy/{DeviceEligibility,SharingControls}Test.kt` | Device bands, unknown state, child signed-in state, changing player without changing eligibility, consent restrictions and cache removal. |
| `T/world/{WordBuilder,WorldRepository,WorldRanking}Test.kt` | Reviewed aliases, issued runs, replay, rejection, ties, bounded pages, withdrawal, offline behavior and separation from practice. |
| `tests/contracts/*.test.mjs` | Versioned service requests and responses, game separation, unsupported versions and privacy-safe errors against the agreed service contract. |
| `tests/releases/*.test.mjs` | Wrong signer, package mismatch, stale version, altered artifact, mismatched provenance, interrupted publication and checksum verification. |

The shared-service lead owns additional Worker tests for legacy Star Sling compatibility, all authorization combinations, invitation redemption, arithmetic score recomputation, cross-game isolation, stale membership generations, moderation, consent, erasure and D1 migration preservation.

## Verification

No implementation, build or runtime test has been performed for this plan. The implementer runs the following gates as their corresponding files land.

### Repository gate

Use Node 22 from the repository root. Preserve the documented order in Astro Math's `CLAUDE.md`.

1. `npm ci`
2. `npm run lint`
3. `npm run format:check`
4. `npm run check:unused`
5. `npm test`
6. `dk check`

Run `powershell -File scripts/owner/owner-run.test.ps1` when owner scripts change. Add `typescript` and `npm run typecheck` with the first TypeScript source in this repository. Preserve the existing `src/script-run/script-run.test.mjs` coverage when extending `npm test`.

### Android through ANU

**No Gradle, emulator or windowed tests on Valhalla. Heavy ANU jobs run one at a time, including release workflows.**

Commit the command definitions, use `anu_sync` for the intended repository revision, wait for success through `anu_job`, then submit each `anu_run` command in sequence. Inspect its terminal status, revision, reports, omissions and artifacts before starting the next.

| ANU command | Required work |
|---|---|
| `fastCheck` | `fastCheck -PfixtureMode=true --no-daemon` for Kotlin compilation, lint and headless JVM tests. |
| `androidDebug` | `:app:assembleDebug -PfixtureMode=true --no-daemon` for completely local play. |
| `androidStaging` | `:app:assembleStaging :app:lintStaging -PfixtureMode=false --no-daemon` after the isolated variant exists. |
| `androidPlayCheck` | Play compilation, lint, unit tests, merged-manifest inspection and unsigned bundle after S9. |
| Release workflow | Trusted tag, `fastCheck`, then `:app:assembleRelease -PunsignedRelease=true --no-daemon --no-configuration-cache --no-build-cache` on ANU. |

The commands above describe the remote Gradle tasks. Fixture builds cannot establish cross-device acceptance.

### Shared service and devices

The service lead runs Star Sling's documented Worker gate, including typecheck, lint, formatting, unused checks, tests, local D1 migration and `npx --offline wrangler deploy --dry-run`. Confirm the deployment script's dry-run behavior before use. Actual migration and deployment require the approved owner path. Exercise old Star Sling clients and both games against isolated staging before production enablement.

Preview the verified signed installation with `.\scripts\android\install.ps1 -Serial <serial> -Apk <signed-apk>`. Use the approved live installation path for the identified physical device. Confirm in-place upgrade, installed identity and lock-task restoration on the wall.

Verify portrait play, keyboard visibility, accessibility, muted play, pause, process restart, rapid replay, multiple players, disconnected operation and return to Family HQ on the real devices. Confirm no service requests during ordinary guest play.

## Validation

The independent `validator` agent owns these measurements under `agents/validator.md`. The orchestrator records the pre-change baseline before developer dispatch. The current greenfield baseline has no playable application. Record that fact without inventing comparative performance numbers.

### Immediate portrait play

- Claim: A family member can start and finish a short arithmetic action game comfortably on both portrait devices.
- Metric: Taps to first playable question, completed-run seconds, replay taps, clipped or unreachable controls.
- Method: Install the candidate on the owner's phone and mounted 22-inch 1080 × 1920 board. Use a fresh local player in airplane mode. Have family members play the introductory level and a twelve-question level at an appropriate skill band. Record actual taps and elapsed time, including one wrong answer and retry. Repeat with larger text and muted audio.
- Runs: Three per SHA per device for timing. One per device for deterministic layout and accessibility checks.
- Target: At most two taps to begin and one to replay, no clipped or unreachable essential controls, a typical twelve-question turn with median duration at most 90 seconds for a player familiar with the material. No forced arithmetic timeout.
- Baseline: pending

### Learning and offline retention

- Claim: The game responds to real performance without losing progress or confusing family members.
- Metric: Observed difficulty transitions, retained player records and lost completed turns.
- Method: On the phone, have two players complete separate runs, including sufficiently successful and struggling sequences to cross the documented adaptation thresholds. Record actual first attempts, restart offline, switch players and install the next signed version in place. Compare displayed progress against the recorded turns.
- Runs: One deterministic sequence per SHA.
- Target: Difficulty follows the stated rule, never changes because of bonus timing, and zero completed turns or unrelated player records are lost.
- Baseline: pending

### Family HQ integration

- Claim: The game behaves as a contained Family HQ activity.
- Metric: Successful launch and returns, elapsed idle seconds, unintended kiosk escapes and retained completed scores.
- Method: Use the signed candidate and the FCC lead's integrated release on the actual locked board. Launch from the tile, complete a run, exit by button and Android Back, then wait without input during an unfinished run. Repeat after key and text input. Verify the hub, kiosk restrictions and saved scores after every return.
- Runs: Three per SHA for idle timing. One per deterministic exit path.
- Target: All launches and exits succeed, idle exit occurs within 180–185 seconds of the last input, no kiosk escape, no abandoned-run score and no lost completed score.
- Baseline: pending

### Shared family and account recovery

- Claim: Authorized family members can share earned scores and recover their own protected progress without exposing another household's data.
- Metric: Join time in seconds, recovered player count, score discrepancies, unauthorized records returned and lost improvements.
- Method: Use the physical board, two phones and a separate consenting household on the connected candidate. Join using an actual member-issued code. Earn and exchange scores, improve offline and reconnect. Recover multiple protected players on a clean installation. Exercise equal member actions, creator departure, new-device rejoin, player deletion and revoked-device retry. Verify the existing Star Sling standings independently before and after.
- Runs: Three per SHA for join timing. One complete deterministic lifecycle per SHA.
- Target: Median join within 30 seconds after consent prerequisites, all synchronized players and improvements restored, zero cross-household disclosures, zero unintended Star Sling changes and no resurrection of removed entries.
- Baseline: pending

### World and child privacy

- Claim: World ranks real eligible turns while excluding restricted installations and protecting player information.
- Metric: Accepted eligible results, incorrect ranks, unauthorized reads or writes, unintended network recipients and visible deleted entries.
- Method: With reviewed consent and actual participating households, complete ranked turns on two eligible phones. Compare accepted scores and ranks on both devices. Exercise signed-out, unknown and under-13 installation states, including an authorized restricted account session. Inspect actual network destinations and service authorization results. Withdraw a World entry, delete a protected player and reconnect a previously offline installation. Verify the published deletion lifecycle separately.
- Runs: One deterministic eligibility and deletion sequence per SHA.
- Target: Correct accepted scores and tie ranks, zero restricted World reads or submissions, zero public private names, zero unintended guest traffic, immediate removal from active visibility and erasure within the approved deadline.
- Baseline: pending

## Docs

| Living document | Update |
|---|---|
| `STRUCTURE.md` | Declare every enforced source, test, CI, release and mockup home before use. Explain the shared server's external ownership. |
| `docs/ARCHITECTURE.md` | Record game lifecycle, deterministic scoring, adaptive learning, local transactions, shared identity boundaries, synchronization and kiosk contract. |
| `docs/DECISIONS.md` | Record approved name, original mechanic, portrait direction, scoring, grade bands, shared deployment, age rules and signing channel decisions. |
| `docs/FEATURES.md` | Describe actual shipped play, skill choices, family powers, recovery coverage, privacy controls and World eligibility. Keep proposed features identified separately. |
| `docs/GOTCHAS.md` | Record portrait wall dimensions, fixed idle timeout, local-only fixtures, service dependencies, consent restrictions, migration requirements and signing continuity. |
| `docs/shared-service.md` | Maintain the versioned API, data ownership, authorization matrix, retry semantics, rollout switches and cross-game compatibility obligations. |
| `docs/family-hq-handoff.md` | Maintain the approved launch, return, installation, update and physical acceptance contract for the FCC lead. |
| `docs/privacy.md` | Maintain data inventory, SDK review, consent determination, retention, deletion, parental access and public policy links. |
| `CLAUDE.md`, `README.md` | Update verified local gates, ANU-only Android commands, release procedure, owner operations and troubleshooting. |
| `docs/ROADMAP.md`, `docs/BACKLOG.md` | Reflect approved release order and deferred enhancements. Track implementation through Docket. |

## Open questions / assumptions

| Decision | Planning assumption |
|---|---|
| Final name and theme | Recommend Sumwing Grove with the nocturnal garden and courier moth. Retain Astro Math until owner selection. Complete clearance before locking permanent identifiers. |
| Grade coverage | Begin with K–5 arithmetic and visual fractions, with an addition-within-10 first playable slice. Validate difficulty with the actual family before expanding the curriculum. |
| Arcade pressure | Arithmetic remains untimed. The optional second tap supplies the reflex challenge and a bounded bonus. Review this mechanic in the approved mockups and first playable. |
| Shared backend | Recommend one Worker/D1 service owned by the Star Sling lead. Its acceptance and delivery schedule remain open. S1–S4 do not depend on that schedule. |
| Cross-game board enrollment | Reuse the board identity and invitation system with explicit enrollment in the second game. Do not silently expose existing rosters or enroll players in another game's World. |
| Device eligibility and provider access | Carry forward Star Sling's settled device rules and equivalent recovery-key access. Treat Google availability as conditional on the actual child-directed service determination. |
| Wall access | Follow Star Sling's restricted wall experience with local and Family play, equal board management powers and no personal credential entry. World competition resides on eligible signed-in phones. |
| Last remaining board device | The current-member rule leaves nobody to issue a code once every member installation is lost. Preserve the agreed privacy boundary and disclose that limitation until the owner settles a recovery mechanism. |
| Equal-power moderation | Recommend reversible member removal with a visible action history. Personal data deletion remains irreversible. Confirm the removal retention period alongside the privacy policy. |
| Launch countries and consent | Assume an initial US household pilot. Obtain a documented privacy review before child-connected features and assess additional jurisdictions before expansion. |
| Release order | Approve the plan and both mockup sets first, then local playable, complete local family game, signed wall integration, shared private boards, recovery, World and controlled public distribution. |