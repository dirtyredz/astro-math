# Decisions

## 2026-12-25 - Local pilots

The [approved S2-P scope](plans/astro-math-s2.md#chosen-scope-overrides-everything-below)
keeps guest play one tap away. Local IDs let children share a nickname, change pictures
and rename a pilot without losing scores. Grade and appearance belong to each pilot.
Sound and Motion stay shared so switching pilots cannot re-enable either setting.

## 2026-12-25 - Remove the committed debug keystore

With the release identity provisioned and `signing.lineage` recorded, nothing needs the old
key. Debug builds use the default Android debug key. History keeps the public key; the owner
accepted rotating away from it instead of rewriting history.

## 2026-12-25 - Preserve family installs through v3 rotation

Keep `com.dirtyredz.astromath.debug` permanently for releases so Android can update the
existing installation and retain its data. Raise minSdk to 28 for v3 rotation and isolate
development builds under `.dev`. API 26 and 27 cannot follow this migration.

The owner chose a dedicated self-hosted Windows runner for unsigned builds on reviewed
release tags. Keep fork workflow approval enabled and restrict tag creation to trusted
maintainers. A persistent runner can be compromised by untrusted workflow code even with
a tag filter. Never approve untrusted jobs on it. Signing stays with the vault broker.

## 2026-12-25 - Follow the Star Sling pattern

**Why:** Owner ask: same pattern for the board, accounts, family boards and worldwide scoreboard.
**Rejected:** not recorded.

## 2026-12-25 - Portrait-first

**Why:** Owner ask: it must work on vertical devices (board and phones), not wide desktop screens.
**Rejected:** a wide, desktop-style layout.

## 2026-12-25 - An original game

**Why:** Supervisor constraint: nothing from Math Blaster (name, characters, art, music, levels, look).
The owner chose Math Hyperdrive for now. The package identifier remains provisional.
**Rejected:** copying or imitating the original.

## 2026-12-25 - S1 crew

The owner chose Tempo (concept 8) as the starting sidekick. Keep hair inside the helmet
and use small, single-colour emoji eyes. Other sidekicks and accessories wait for S2.

## 2026-12-25 - S1 cockpit

The owner approved the [asteroid approach](plans/astro-math-approach.md#chosen-scope)
after phone playtests. Each attempt now lasts 25 active seconds across K–5. A wrong tap
or timeout costs a shield. A single correct shot sends fragments into the other two
asteroids so the player clears the field without a separate dodge. Only first answers score.
The v0.1.1 playtest supersedes the action plan's recharge and music rules. Three impacts
restart the patrol. Keep sound effects and leave background music for a later design.
Compose Canvas provides the pseudo-3D flight view. Profile the
phone before reconsidering the renderer. See the [approved scope](plans/astro-math-action.md#chosen-scope).

Grade sets the question mix and separates local records. Default to grade 1 for instant play.
Family HQ's fixed 180-second idle deadline belongs to S3 board mode only.
