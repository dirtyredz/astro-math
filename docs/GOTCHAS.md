# Gotchas

- **Math Blaster is off limits** -> this is an original game -> take no name, character, art, music,
  level or look from it.
- SQLite v2 imports `cadet` preferences even if patrol.db never existed. Ignore the old
  `eyes` colour. Map `emoji` to hearts or dots. Preserve legacy palette indices when
  changing display order. Only `muted` and `reduced` stay live in preferences.
  Never seed completion receipts from legacy bests.
- Tempo occupies the sidekick slot.
  Keep asteroid hit areas at least 58 × 58 dp after scaling the 412 × 915 canvas.
  On narrow screens widen early spacing in the shared projection so taps stay distinct.
  Never carry frame overshoot into a new question or the 1,500 ms game-over interval.
  Six first hits earn 60. Older bests store only totals. Display whole tens capped at 60
  without rewriting records. An old 60 could represent five first hits plus bonuses or six hits.
- Release ID `com.dirtyredz.astromath.debug` preserves 0.1.2 (code 3) installs.
  Debug builds now use `com.dirtyredz.astromath.dev`. The unrelated 0.1.0 and 0.1.1
  certificates cannot follow this rotation.
- The 0.1.2 certificate SHA-256 is
  `8fa7ea2a18666f3eb362709ac4064a1d2ec79652d1944ad6205a4bc44506a8db`.
  Anyone can sign competing updates for unmigrated installs with that public debug key.
  It is gone from the tree but stays in git history. Never use it again.
- Debug builds use the machine's default Android debug key. A `.dev` install signed with a
  different key must be uninstalled first, which deletes its local saves.
- Dry-run `scripts/owner/provision-signing.ps1` before one-time owner provisioning.
  `signing.lineage` cannot be recreated without the removed debug key. Retain it on
  every release and keep rotation at API 28. Only legacy `vX.Y.Z-sN` tags skip signed
  history checks. Verify an in-place update with saved cadet and grade bests on owner
  devices before rollout (dk-18199fe3).
- Raise versionCode above the last published code and update the floor in packaging.test.mjs.
  ANU owns Android verification. The Node gate does not compile Kotlin or validate an APK.
- **`src/script-run/` is a verbatim template copy** -> local edits are lost on the next copy -> change the
  canonical file in `~/.claude/templates/scripts`.

_Living doc - refresh with /project-docs when it drifts._
