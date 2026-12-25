# Nova Station · portrait review

[Open the eleven sheets](index.html) locally. Select a frame for scalable inline SVG or its PNG link for native pixels. The gallery contains 26 phone frames at 412 × 915, one compact check at 360 × 800 and 28 wall frames at 1080 × 1920. Names, ranks and scores are illustrative. This is static artwork.

## Review path

1. **Start and players.** Compare the tilted and level title treatments. The name remains provisional. Guest and recent pilots launch in one tap. Players → pilot takes two. Add and Edit show the keyboard and picture picker separately.
2. **Mission select.** Grade and skill selectors sit above three missions. Choose a completed mission to replay or launch the next one. The boss unlocks after nine first answers out of twelve.
3. **First attack.** Follow the descending pods. Slide across the bottom rail to steer, then release to shoot. Tapping a lane also fires. The pods hover until the player answers. Compare the compact phone here.
4. **Shot and dodge.** Read through impact and the striped warning. Move out of the fired lane for two extra points. The last frame is the alternate collision outcome. The ten earned points stay.
5. **Learning.** A miss stops danger. Three gold and four cyan lights come together. Retry with the remaining pods. A second miss reveals seven and moves on safely.
6. **Arcade progression.** The third hit charges time warp. On the boss, two claws threaten striped lanes. The check mark identifies the escape. Nine broken rivets restore station power.
7. **Pause and accessibility.** Compare the controls and resumed low-motion view. Segments replace moving impact cues. The equation stays untimed.
8. **Results and local scores.** Five correct first shots and four dodges earn 58 of 72. Replay takes one tap. Next mission and device bests remain available offline.
9. **Family HQ.** The tile opens the title screen. On the standing 22-inch wall the skiff sits above the lower rail. Back to Family HQ stays at the top of every game screen. The warning shows 15 seconds left on a 180-second input deadline. Return, Android Back and timeout retain completed scores and discard the unfinished run.
10. **Connected preview.** Consented private scores appear on both devices. The signed-in, opted-in phone shows public aliases. Under-13 and unknown-age installations cannot access World. Credentials and public standings stay off the wall.
11. **Moon surface.** Compare the [phone](phone-moon.png) and [wall](board-moon.png) landings. The cadet hops over a scrap-pirate roller and scoops a power cell from crater 8. The check mark and completed sum appear on landing.

## 90s space arcade cues

- A cadet rank, numbered mission briefing and debrief frame a rescue story. A dented kettle drone flies alongside the cadet’s rounded skiff.
- Chunky bevels and a hand-plotted pixel score recall arcade cabinets. Light CRT lines appear only on the title and results. Equations and pod numbers use solid modern lettering.
- Layered planets, neon stars, angled exhaust, split casings, electric wakes and the station lighting up carry the action. The winch pirates and two-claw salvage rig share orange armour and dark visors.

## Regenerate

Edit `title` in [screens.mjs](screens.mjs) once. From the repository root on Windows with Node 22 and local Chrome or Edge, run

```powershell
node docs/mockups/export.mjs
```

The script writes the index, standalone HTML and PNGs. It drives a temporary headless profile over loopback, checks text bounds and PNG sizes, then removes the profile. The art uses SVG paths and installed system fonts. [art.mjs](art.mjs) draws the cast and scenery. [flight.mjs](flight.mjs) composes flight encounters. [moon.mjs](moon.mjs) draws the jetpack hop. Check both lockups and the HQ tile after renaming.

## Review record

Revision 02 · 2026-12-25 · pending owner review. Confirm the visual direction, steering and retry sequence, wall reach, sharing presentation and scope against the [action design](../plans/astro-math-action.md). Physical reach and play feel remain untested. Detailed connected flows have later review gates.
