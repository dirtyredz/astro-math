# Astro Math (working title)

Math Hyperdrive is a portrait-first kids' math arcade game. S1 is an offline native Android app.
Later slices will use Star Sling's shared Worker and D1 service.
See `STRUCTURE.md`, `docs/`. Work items: Docket (`dk`); the rules are in `AGENTS.md`:

@AGENTS.md

- Original game: nothing from Math Blaster.
- The approval under Chosen scope in docs/plans/astro-math-action.md covers S1.

## Fast gate

From the repo root (Node 22):

```powershell
npm ci
npm run lint
npm run format:check
npm run check:unused
npm test
dk check
```

`powershell -File scripts/owner/owner-run.test.ps1` when `scripts/owner/` changes.
Add typecheck (and `typescript`) with the first TypeScript file.

knip ignores unused exports in `script-run.mjs` only: it is a verbatim template copy whose API is wider than this repo uses.

Android checks run on ANU only. Use `anu_sync`, await success with `anu_job`, then submit
`fastCheck` and `androidDebug` serially with `anu_run`. Check revision, reports and APK.
Never run Gradle, an emulator or windowed tests on Valhalla.
