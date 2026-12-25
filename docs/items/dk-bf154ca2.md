---
id: dk-bf154ca2
type: task
created: 2026-12-25
status: todo
since: 2026-12-25
area:
priority: P2
rank: zw
parent:
fixes: []
blocked_by: []
relates: []
---
# Unify the shot timeline so drawing, score and accessibility text agree


From the v0.1.3 review lenses (all P2).

- The chain-reaction thirds are timed twice (cockpit/FlightGeometry.kt:35, cockpit/AsteroidArt.kt:87): give one place the stage and its progress.
- CockpitScreen.kt:57 accessibility text announces "Shield hit!" and "All clear!" before the impact and the clear are drawn; share the milestone with FlightCanvas.
- docs/plans/astro-math-approach.md and astro-math-action.md keep superseded sequence steps below the Chosen scope.
