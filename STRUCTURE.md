# Astro Math (working title) - structure

No game, app or server code exists yet. The repo holds docs, tooling and the owner's script templates.

## Architecture at a glance

Planned, not built: a native Android app (phone and family wall board) and a Cloudflare Worker + D1
server, following the sibling project Star Sling. See [docs/ARCHITECTURE.md](docs/ARCHITECTURE.md).

## Layout

```
docs/             living docs, plans and Docket items
docs/mockups/     static portrait review sheets, SVG sources and headless PNG exporter
scripts/owner/    owner-run PowerShell steps
src/script-run/   Node script wrapper (copied template)
```

**Enforced homes:**

- `docs/` - living docs, plans and Docket items
- `scripts/owner/` - owner-run steps; `owner-run.ps1` 1.0.0 and its example, copied from `~/.claude/templates/scripts`
- `src/script-run/` - canonical Node script wrapper, `script-run` 1.1.0, copied verbatim; do not edit
- `knip.json` - unused-code check configuration

Homes for the Worker, its database migrations and the Android app get declared when the plan places them.

## Where to find things

- Product plan: [docs/plans/astro-math-mvp.md](docs/plans/astro-math-mvp.md)
- Space arcade design: [action plan](docs/plans/astro-math-action.md) and [mockup review](docs/mockups/README.md)
- Work items: `dk list` (see [AGENTS.md](AGENTS.md))
- Commands and fast gate: [CLAUDE.md](CLAUDE.md)

## Structural debt

None recorded.

_Living doc - refresh with /project-docs when it drifts._
