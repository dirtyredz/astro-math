# Math Hyperdrive · Ship arcade

[Open the gallery](index.html) locally. Select a frame for scalable SVG or its PNG link for native pixels. Revision 05 has 30 phone frames at 412 × 915 and 24 wall frames at 1080 × 1920. Names and scores are examples.

## Earned ranks · Proposal · dk-f987fad0

[Review the seven states](index.html#s14) on phone and portrait board. These are [proposed defaults](../plans/astro-math-ranks.md#chosen-scope) for owner review. All feedback stays visible with Motion OFF.

- [Guest](phone-ranks-new.png) and newly added pilots start at Cadet I in Kindergarten. Play starts immediately. [Maya](board-ranks-hub.png) has finished 12 of 18 questions and needs six more for Navigator IV. Each saved patrol fills six spaces, including corrected answers.
- Try the [compact locker](compact-ranks-customize.html). Appearance choices update the helmet. Rank and grade are earned. Sound and Motion apply to every pilot. Navigation and saving are illustrated.
- Compare [Cadet II](phone-ranks-promotion.png) with [Scout I](phone-ranks-grade.png). The score belongs to Kindergarten in both. Scout I replays in Grade 1. Higher grades revisit two earlier questions per patrol and introduce harder questions gradually.
- [Earlier records](compact-ranks-history.png) keep the old grade and scores beside the restart explanation. [Admiral IV](board-ranks-final.png) shows all 24 ranks complete after 432 questions. Pilots can still play for a personal best.

[ranks.mjs](ranks.mjs) supplies the 16 HTML/PNG pairs to the [standard exporter](#regenerate).

## Motion studies · dk-a714e477

Open either standalone preview locally. Pause or scrub to compare with the 412 × 915 phone and 1080 × 1920 board frames. Both previews start with Motion OFF if the system requests reduced motion.

- [Play between waves](motion-jump.html) · [Storyboard](index.html#s12). Score and energy land with the burst at 0 ms. Fragments clear by 400 ms. Streaks expand from 180–800 ms, the dashboard changes from 600–880 ms and the next rocks settle from 880–1,100 ms. Enable answers and start the full 25 s approach **only at 1,100 ms**. Motion OFF holds the solved sum and +10 for 360 ms, then cuts directly to the ready wave with all 25 s. The preview loops after a short hold.
- [Tap Tempo](motion-idle.html) · [Key frames](index.html#s13). One 4,000 ms loop lifts Tempo at 1,000 ms, blinks for 160 ms around 2,000 ms and dips at 3,000 ms. The rock drifts and two stars alternate brightness. Tap for a 720 ms hop and heart eyes while the loop continues. Motion OFF keeps the hub still and swaps only the eyes on tap.

Run `node docs/mockups/export.mjs --motion` to regenerate both players, the 24 HTML/PNG pairs and the gallery. [motion.mjs](motion.mjs) drives both the players and the stills.

## Revision 06 · S2-P local pilots

[Review the local pilots gallery](index.html#s11). The owner [approved the S2-P screens as shown](../plans/astro-math-s2.md#chosen-scope-overrides-everything-below). Each of the 13 views has a 412 × 915 phone, a 1080 × 1920 portrait board and a 360 × 800 compact phone export. Revision 05 studies remain available for reference.

- [Guest](phone-s2-guest.png) and [returning pilot](phone-s2-hub.png) open directly in the hub. Play starts Sum Patrol in one tap. For another recent pilot, tap Switch and then Fly. Tapping just their picture in [Recent pilots](compact-s2-recent.png) switches to their hub after [loading](board-s2-loading.png).
- The [locker](board-s2-locker.png) separates personal choices from shared Sound and Motion. Compare [Add](compact-s2-add.png) and [Edit](compact-s2-edit.png) with the keyboard up. The two Mayas use Sun and Moon from the [picture picker](phone-s2-picture.png).
- Try [grade and appearance](compact-s2-customize.html). The helmet preview matches Maya’s [cockpit portrait](board-s2-cockpit.png) at the initial settings. Only preview choices respond to input. Navigation, typing, play and saving are illustrated.
- A [failed save](phone-s2-error.png) keeps the pilot and score together for retry. [Personal results](phone-s2-results.png) and [device bests](board-s2-bests.png) show completed saves for the same grade and six-question patrol.

[players.mjs](players.mjs) draws these views. Run `node docs/mockups/export.mjs --players` for just these 39 frames and the index. Files use `{phone,board,compact}-s2-<view>.{html,png}`.

## Sum Patrol approach study

Open the [portrait storyboard](approach.html) or [overview PNG](approach.png). The first three phones show the same flight at 0, 12 and 24 seconds. The last two show alternate outcomes. Tapping 7 clears all three rocks. A wrong tap or 25 seconds without an answer costs one shield.

## Cockpit grip study

Compare the [enlarged grips](hands.png) or open the 412 × 915 phone views for [1 · Twin handles](hand-1.png), [2 · Center yoke](hand-2.png) and [3 · Compact grips](hand-3.png). All three show tap-to-fire. The earlier cockpit screens preserve the original control study.

Run `node docs/mockups/export.mjs --hands` to regenerate just these four frames and the gallery index. [hands.mjs](hands.mjs) draws the gloves and controls.

## Sidekicks and player setup

Start with the [seven sidekicks](sidekicks.png). Each numbered sheet pairs a large portrait with crops from the phone hub and cockpit. [Tempo](sidekick-7.png) starts on every crew. Unlock Ripple, Purl, Fizz, Bud, Prism and Nimbus with points.

Open [phone setup](phone-customize.html) or [wall setup](board-customize.html) to try hair, skin tone, emoji eyes and a grade from K through 5. The HTML updates the preview in place. Save and navigation are visual only. Reloading resets the choices.

The [phone shop](phone-shop.png) and [wall shop](board-shop.png) show Ripple selected, with Tempo already owned. The cadet models glasses, hoop earrings and a cap on the helmet. Balances and prices are examples. Purchases are visual only.

The gallery is a design snapshot. See [current features](../FEATURES.md) for the playable game.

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
