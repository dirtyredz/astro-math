# Gotchas

- **Math Blaster is off limits** -> this is an original game -> take no name, character, art, music,
  level or look from it.
- Tempo occupies the S1 sidekick slot. Ignore the old `eyes` colour preference.
  The `emoji` flag still selects hearts instead of dots.
  Keep asteroid hit areas at least 58 × 58 dp after scaling the 412 × 915 canvas.
  On narrow screens widen early spacing in the shared projection so taps stay distinct.
  Never carry frame overshoot into a new question or the 1,500 ms game-over interval.
  Six first hits earn 60. Older bests store only totals. Display whole tens capped at 60
  without rewriting records. An old 60 could represent five first hits plus bonuses or six hits.
- Math Hyperdrive uses provisional ID `com.dirtyredz.astromath` with debug suffix `.debug`.
  Reconfirm before signed distribution.
- Android rejects updates signed by a different key. 0.1.0 and 0.1.1 used different debug
  certificates despite increasing version codes. Moving from either to 0.1.2 requires
  uninstalling once, losing local saves. Keep the debug ID and project-debug.keystore stable.
  Anyone can sign with this public key. Only install trusted test builds and never use it
  for production. See dk-18199fe3 for release migration.
- Raise versionCode above the last published code and update the floor in packaging.test.mjs.
  ANU owns Android verification. The Node gate does not compile Kotlin or validate an APK.
- **`src/script-run/` is a verbatim template copy** -> local edits are lost on the next copy -> change the
  canonical file in `~/.claude/templates/scripts`.

_Living doc - refresh with /project-docs when it drifts._
