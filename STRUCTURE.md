# Math Hyperdrive - structure

Math Hyperdrive is a local Android arcade game.

## Architecture at a glance

The native Android app opens into a ship hub. Later slices connect to a shared Worker + D1
server, following the sibling project Star Sling. See [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md).

## Layout

```
docs/             living docs, plans and Docket items
docs/mockups/     static portrait review sheets, SVG sources and headless PNG exporter
anu.commands.json ANU Android gates
knip.json         unused-code check configuration
src/android/      Gradle setup, catalog and wrapper
  releases/       APK provenance, staging, publication and public signing records
  app/            application build, version and Node packaging tests
    src/main/     manifest and resources
      kotlin/com/dirtyredz/astromath/
        MainActivity.kt, MathApp.kt   lifecycle and navigation
        hub/, players/, results/      ship and Tempo motion, pilot picker/editor, locker and debrief
        math/, game/                 curriculum and run rules
        cockpit/, learning/          flight simulation, art, input and teaching
        cockpit/Miss.kt              missed shot path and incoming asteroid timing
        cockpit/jump/                wave transition timing and art
        session/, storage/, audio/   PlayerSession, RunCommit, SQLite saves and sound
    src/test/     JVM tests mirroring main Kotlin packages, including native SQLite under Robolectric
scripts/owner/    owner-run PowerShell steps
scripts/ci-runner/ Windows runner setup and capacity hook
.github/workflows/ tag-triggered unsigned Android build
tests/releases/   draft asset recovery tests
src/script-run/   Node script wrapper (copied template)
```

**Enforced homes:**

- `docs/` - living docs, plans and Docket items
- `scripts/ci-runner/` - Windows runner setup and capacity hook
- `tests/releases/` - release script tests
- `.github/workflows/` - tag-triggered release build
- `scripts/owner/` - owner-run steps; `owner-run.ps1` 1.0.0 and its example, copied from `~/.claude/templates/scripts`
- `src/script-run/` - canonical Node script wrapper, `script-run` 1.1.0, copied verbatim; do not edit
- `knip.json` - unused-code check configuration
- `src/android/` and `anu.commands.json` - Android client, tests and remote build commands

## Where to find things

- Product plan: [docs/plans/astro-math-mvp.md](docs/plans/astro-math-mvp.md)
- Space arcade design: [action plan](docs/plans/astro-math-action.md) and [mockup review](docs/mockups/README.md)
- Local pilots and progression: [S2 plan](docs/plans/astro-math-s2.md)
- Work items: `dk list` (see [AGENTS.md](AGENTS.md))
- Commands and fast gate: [CLAUDE.md](CLAUDE.md)

## Structural debt

None recorded.

_Living doc - refresh with /project-docs when it drifts._
