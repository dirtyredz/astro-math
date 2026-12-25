# Math Hyperdrive · Ship arcade

[Open the gallery](index.html) locally. Select a frame for scalable SVG or its PNG link for native pixels. Revision 05 has 30 phone frames at 412 × 915 and 24 wall frames at 1080 × 1920. These designs await owner review. Names and scores are examples.

## Sidekicks and player setup

Start with the [seven sidekicks](sidekicks.png). Each numbered sheet pairs a large portrait with crops from the phone hub and cockpit. [Tempo](sidekick-7.png) starts on every crew. Unlock Ripple, Purl, Fizz, Bud, Prism and Nimbus with points.

Open [phone setup](phone-customize.html) or [wall setup](board-customize.html) to try hair, skin tone, emoji eyes and a grade from K through 5. The HTML updates the preview in place. Save and navigation are visual only. Reloading resets the choices.

The [phone shop](phone-shop.png) and [wall shop](board-shop.png) show Ripple selected, with Tempo already owned. The cadet models glasses, hoop earrings and a cap on the helmet. Balances and prices are examples. Purchases are visual only.

## First slice

Only the ship hub and Sum Patrol are planned for the first local game. All sums stay within 10. This review replaces the lane-shooter flow in the earlier [action plan](../plans/astro-math-action.md).

1. **Board the ship.** Choose Guest or a recent pilot on the title screen. The [phone hub](phone-hub.png) and [wall hub](board-hub.png) show the active pilot and five stations. Tap Play once to enter the cockpit. The other stations are marked Coming Soon.
2. **Aim and fire.** Look through the canopy at the incoming pods. Drag the lower control with one thumb to move the crosshair, then release to shoot. The [hit](phone-hit.png) shows the third first-try answer raising the score from 20 to 30.
3. **Try again.** The [alternate miss](board-miss.png) pauses danger. Count three gold lights and four blue lights to see why eight is one too many. Try again without a timer.
4. **Block an asteroid.** Between sums, hold the same control to shield the ship. The score, shield and fuel stay on the dashboard.
5. **Finish a patrol.** The example run awards ten points for each of five first answers and shows the sixth solved with help. Replay, return to the hub or check device scores.

## Later stations

Each concept gets one frame per display. Introduce them one at a time.

- **Planet Catch** lets the cadet slide under a hovering ship to catch eight for five plus three.
- **Moon Hop** sends the cadet toward two more platforms that add up to seven.
- **Reactor Repair** uses number and operator columns to build nine, with a timer, Undo and Reset.
- **Comet Rush** is a timed bonus flight through a tunnel of stars.

## Supporting screens

Compare the two title treatments, pilot selection, keyboard, picture picker, pause controls and device bests. Physical reach and play feel still need testing.

On the wall, Back to Family HQ stays at the top of each game screen. The warning shows the final 15 seconds of the 180-second idle period. Return, Android Back and timeout keep completed scores and discard unfinished play.

Connected previews remain separate from local play. Private family scores require consent. Only signed-in, eligible phones that opt in show public aliases. Under-13 and unknown-age installations have no World access. Credentials and public standings stay off the wall.

## Regenerate

With Node 22 and local Chrome or Edge on Windows, run from the repository root

```powershell
node docs/mockups/export.mjs
```

The exporter creates the index, standalone HTML and PNGs with a temporary headless browser profile. It checks text bounds and image dimensions. Inspect every PNG for overlap after export.

[sidekicks.mjs](sidekicks.mjs) draws the comparison sheets. [customize.mjs](customize.mjs) draws the shared cadet and setup controls. [shop.mjs](shop.mjs) draws the points shop. [art.mjs](art.mjs) draws the cast, scenery and pixel digits. [bridge.mjs](bridge.mjs) draws the hub and cockpit. [arcade.mjs](arcade.mjs) draws the four previews. [screens.mjs](screens.mjs) owns the title, supporting screens and wall return control.
