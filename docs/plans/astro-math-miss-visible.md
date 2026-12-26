# v0.1.7: a missed shot a person can see (dk-ac61970e, dk-e9befd93)

## Owner asks (verbatim)

| # | Owner's words | Real-data check | Status |
|---|---|---|---|
| 1 | "when missing an astroid, show shooting but missing and letting the androids hit you" | On the installed v0.1.7, a wrong answer shows the ship firing, the shot passing the asteroid, then the asteroid hitting and a shield lost. | kept |
| 2 | "clicking the wrong answer is not shooting and missing at all its just having the asteroid fly at me right away" (on installed v0.1.6) | The owner sees the shot at normal speed before the asteroid moves. | kept |

Supervisor requirements (Skippy, not owner words): bolt visible about 0.8-1.2 s; app version shown in the UI.

## Cause

Diagnosis: `~/projects/.worktrees/astro-math/diagnosis-ac61970e/report.md`. The bolt lives 400 ms, leaves the
console after about 120 ms and clears the rock at about 250 ms, so it reads as nothing. A long frame gap can
also skip it entirely. The owner has Motion ON and no Android animation or battery settings.

## Plan

Files: `cockpit/Miss.kt`, `cockpit/CockpitEngine.kt`, `cockpit/AsteroidArt.kt` (only if the layering needs it),
the Locker screen, their tests, `app` version, `app/packaging.test.mjs`, the docs that state the timing.

- Motion ON: the shot phase lasts 1000 ms. The tail stays joined to the muzzle the whole time. The head travels
  to past the rock in about 450 ms, then holds. The rocks do not approach during the shot. The existing 600 ms
  approach and impact follow (impact at 1600 ms).
- Motion OFF: the still beam holds 900 ms, then the hit.
- Stall resilience (Skippy): the shot clock starts at the first drawn MISS frame and each drawn frame advances it
  by at most 100 ms, so a stall before or during the shot cannot consume it. The asteroid holds until the beam has
  been drawn for its full duration. Motion OFF starts its hold at the first draw. No shield change before impact,
  and exactly one. If the shot uses anything that loads lazily (shader, bitmap, text layout), prewarm it at level
  load; if nothing does, say so in the report.
- Keep the pilot card and console from covering the beam.
- Show the installed version (`v0.1.7`, read from the package, not typed twice) on the Locker screen.
- Version 0.1.7, code 8. Packaging version floor moves to 7.
- Unchanged: correct-shot, timeout, score, one shield per wrong answer, input lock during the miss.

Out of scope: the cockpit redesign (v0.1.8), settings and update buttons.

Acceptance: the validation below, plus one shield lost at impact and unchanged retry flow.

Fast gate: the root `CLAUDE.md` fast gate on Valhalla; `fastCheck` and `androidDebug` on ANU, serially.

## Validation

- **Metric:** time the beam is on screen and joined to the console after a wrong tap; time from tap to rock
  movement and to shield loss.
- **Method:** ANU emulator phone and board, Motion ON and OFF, `screenrecord` of one wrong tap each, frame
  timestamps with ffprobe. After signing, repeat one phone Motion ON clip on the signed release APK.
- **Target:** Motion ON beam 0.8-1.2 s, head past the rock, rock still until the beam ends, then shield loss.
  Motion OFF beam at least 0.8 s before shield loss. A wrong retry behaves the same. Version label reads 0.1.7.
- **Stall probe:** repeat the Motion ON phone clip with an injected ~1 s process stall at the tap (the
  diagnosis's method). Target: the beam still shows about 1 s and misses before the impact.
- **Baseline:** released v0.1.6, 0.16-0.39 s of detached bolt, no version label.

**Amended target (2026-12-26, after the first validator run FAILED on the upper bound; approved by Skippy):** the
bolt is visible at least 0.8 s and at most 1.5 s, passes a still rock, then exactly one shield is lost; the same
with the injected 1 s stall. It replaces the Motion ON 0.8-1.2 s bound above; Motion OFF stays at least 0.8 s.
Reason: 1.2 s was an arbitrary number, the owner ask is visibility, and the emulator's slow frames stretch wall time.
