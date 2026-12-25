# Astro Math (working title)

Portrait-first kids' math arcade game. Nothing is built yet; a native Android app and a Cloudflare
Worker + D1 server are planned, following `~/projects/star-sling`.
See `STRUCTURE.md`, `docs/`. Work items: Docket (`dk`); the rules are in `AGENTS.md`:

@AGENTS.md

- Original game: nothing from Math Blaster.
- Nothing is built before the owner approves the plan and mockups.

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
