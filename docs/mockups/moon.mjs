import { ink, ice, mint, gold, soft, repeat, group, use, path, line, box, dot, txt } from './art.mjs'
import { pixel } from './flight.mjs'

const oval = (x, y, rx, ry, fill) =>
  `<ellipse cx="${x}" cy="${y}" rx="${rx}" ry="${ry}" fill="${fill}"/>`

function landscape(h, horizon) {
  return (
    box(0, 0, 412, h, 'url(#sky)') +
    dot(120, horizon, 312, 'url(#cloud)') +
    repeat(80, (i) =>
      use('star', 10 + ((i * 179) % 392), 12 + ((i * 97) % (horizon - 12)), i % 7 ? 0.12 : 0.48),
    ) +
    group(
      75,
      horizon - 38,
      0.88,
      dot(0, 0, 122, 'url(#glow)') +
        dot(0, 0, 77, '#3476ed', mint, 3) +
        path(
          'M-73 -21Q-65 -55 -31 -68L-7 -53L-18 -41L-11 -25L-34 -20L-39 2L-54 -9Z M-37 7L-9 9L6 24L-15 54L-28 60L-23 30Z M32 -58L59 -43L69 -19L44 -12L43 13L18 9L13 -17L31 -29Z',
          mint,
        ) +
        path('M72 -23A75 75 0 0 1 -46 59Q43 53 72 -23', '#11125f65') +
        line('M-60 -29h29m-10 -6h32M-10 -7h48M15 24h40', ice, 5),
      -14,
    ) +
    group(
      0,
      horizon,
      1,
      path(
        'M0 6L26 -9L86 14L134 0L182 -38L213 -24L232 -28L265 0L339 -48L361 -41L412 -79V150H0Z',
        '#7362be',
        '#c3baff',
        3,
      ) +
        path(
          'M107 32L182 -38L166 -3L200 -10L230 28M260 8L339 -48L318 -16L334 -18L296 13M361 -41L412 -79L385 -38',
          '#bebaff',
        ) +
        path('M0 17Q93 44 226 8T412 -8V520H0Z', '#aaaadf', '#ebeaff', 4) +
        path(
          'M0 44L92 55L37 59L0 58M412 20L300 32L412 32M0 340L215 306L117 335L412 320V520H0Z',
          '#8585c6',
        ) +
        repeat(65, (i) => {
          const x = (i * 109) % 412,
            y = 49 + ((i * 59) % 370)
          return oval(x, y + 2, 2 + (i % 8), 2, '#6868ab') + oval(x, y, 1 + (i % 5), 1.5, '#dddfff')
        }),
    )
  )
}

function crater(x, y, answer, hit = false) {
  return group(
    x,
    y,
    1,
    oval(8, 23, 79, 29, '#58539099') +
      path(
        'M-76 4L-66 -21L-38 -35L14 -40L53 -32L74 -14L80 12L62 33L29 43L-31 42L-63 29Z',
        '#6563a4',
        ink,
        3,
      ) +
      path('M-76 4L-66 -21L-38 -35L14 -40L53 -32L74 -14L76 4L54 24L10 33L-41 27Z', 'url(#shell)') +
      oval(0, -3, 68, 32, hit ? mint : '#828cc7') +
      oval(0, -3, 62, 28, ink) +
      line('M-55 22l-6 6M-27 30l-4 9M43 28l5 7', '#464687', 3) +
      txt(0, 13, answer, 46, hit ? mint : ice) +
      (hit ? line('M27 -3l7 7l14 -16', mint, 5) : ''),
  )
}

const jumper =
  path('M-54 6L-96 60L-35 17Z', mint) +
  path('M-51 9L-78 44L-40 16Z', ice) +
  group(
    -37,
    -3,
    1,
    box(-12, -21, 24, 37, 'url(#orange)', 6, ink, 3) +
      box(-14, 10, 28, 9, '#4857ad', 3, ink, 3) +
      line('M-7 1h14', gold, 4),
    38,
  ) +
  line('M-8 20L-25 32L-38 25M9 21L24 33L24 47', ink, 19) +
  line('M-8 20L-25 32L-38 25M9 21L24 33L24 47', ice, 12) +
  group(-42, 24, 1, box(-10, -8, 23, 16, '#278dda', 5, ink, 3), -55) +
  box(15, 42, 27, 14, '#278dda', 5, ink, 3) +
  box(-18, -9, 38, 38, 'url(#shell)', 11, ink, 3) +
  dot(1, 16, 7, mint, ink, 3) +
  line('M-13 6L-30 10M14 5L32 20L46 15', ink, 17) +
  line('M-13 6L-30 10M14 5L32 20L46 15', ice, 10) +
  dot(47, 14, 9, 'url(#aqua)', ink, 3) +
  use('cadet', 1, -25, 1, 9)

const cell =
  dot(0, 0, 46, 'url(#glow)') +
  box(-8, -23, 16, 10, gold, 3, ink, 3) +
  box(-15, -18, 30, 39, 'url(#brass)', 6, ink, 3) +
  path('M3 -13L-10 4H-1L-4 16L10 -2H1Z', ink)

const roller =
  oval(4, 38, 54, 10, '#4a427f') +
  line('M41 -16h37M48 -4h62M43 12h23', ink, 4) +
  dot(0, 0, 39, ink) +
  repeat(12, (i) => group(0, 0, 1, box(-7, 32, 14, 9, '#555888', 2, ink, 2), i * 30)) +
  dot(0, 0, 29, '#ac263e', gold, 3) +
  use('pirate', 0, -1, 0.84, -12)

export function moon(h) {
  const wall = h < 800,
    top = wall ? 61 : 28,
    landing = h - 266
  return (
    landscape(h, landing - (wall ? 143 : 192)) +
    box(15, top, 311, 53, ink, 14, '#5164c0', 2) +
    txt(32, top + 21, 'MOON', 14, mint, 'start') +
    txt(32, top + 42, '2 / 6', 15, ice, 'start') +
    pixel(109, top + 14, 20, 5) +
    repeat(6, (i) => box(207 + i * 17, top + 18, 12, 17, i < 2 ? gold : '#394880', 3)) +
    box(332, top, 65, 65, 'url(#glass)', 14, soft, 2) +
    group(364, top + 32, 1, line('M-6 -10v21M7 -10v21', ice, 6)) +
    box(49, top + 75, 314, 75, ink, 23, '#5551a8', 2) +
    txt(206, top + 132, '5 + 3 = 8', 55) +
    group(
      0,
      landing,
      1,
      crater(85, -52, 6) +
        crater(109, 110, 9) +
        crater(305, 0, 8, true) +
        group(249, 88, 1, roller) +
        `<path d="M157 71Q191 -110 237 -110" fill="none" stroke="${ink}" stroke-width="7" stroke-dasharray="4 14"/>` +
        use('kettle', 151, -142, 0.84, -12) +
        group(264, -103, 1, jumper) +
        line('M327 -43l-6 -19M341 -49l-5 -22M354 -52l-5 -16', mint, 4) +
        group(327, -104, 1, cell, 17) +
        use('star', 352, -126, 1.1) +
        use('star', 313, -137, 0.7) +
        use('star', 361, -93, 0.65),
    ) +
    box(18, h - 87, 376, 64, ink, 19, mint, 2) +
    txt(206, h - 61, 'Tap a crater to hop', 21) +
    txt(206, h - 38, 'Jump over the roller!', 16, gold)
  )
}
