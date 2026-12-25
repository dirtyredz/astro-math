import {
  ink,
  ice,
  mint,
  gold,
  sky,
  burst,
  repeat,
  group,
  use,
  path,
  line,
  box,
  dot,
  txt,
} from './art.mjs'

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
const glass = 'url(#glass)',
  brass = 'url(#brass)'
function catchGame(h, t) {
  const ground = h - 129
  return (
    sky(h) +
    group(
      206,
      t + 127,
      1,
      path('M-50 4L-90 153H90L50 4Z', '#62fffb33') +
        use('ship', 0, 0, 1.17) +
        use('kettle', 100, -12, 0.79) +
        box(-96, 42, 192, 57, ink, 14, mint, 3) +
        txt(0, 82, '5 + 3 = ?', 34),
    ) +
    [
      [77, t + 303, 6],
      [228, ground - 171, 8],
      [334, t + 247, 9],
    ]
      .map(([x, y, n]) =>
        group(
          x,
          y,
          1,
          line('M-15 -38v-25M0 -39v-42M15 -38v-14', mint, 4) +
            dot(0, 0, 33, brass, ink, 4) +
            txt(0, 13, n, 37, ink),
        ),
      )
      .join('') +
    group(
      0,
      ground,
      1,
      path('M0 -64L45 -95L114 -38L184 -14L307 -65L353 -35L412 -88V144H0Z', '#d45c62', ink, 4) +
        path('M0 -12Q88 -26 204 -6T412 -17V151H0Z', 'url(#orange)', gold, 5) +
        repeat(12, (i) => oval(i * 35, 11 + ((i * 37) % 98), 24, 5, '#b54251')) +
        oval(150, 10, 68, 11, '#8e3348') +
        line('M134 -29L118 0M157 -29L172 0M156 -42L214 -65', ink, 22) +
        line('M134 -29L118 0M157 -29L172 0M156 -42L214 -65', ice, 14) +
        box(121, -68, 46, 49, 'url(#shell)', 14, ink, 4) +
        use('cadet', 144, -83, 1.07) +
        path('M196 -94H260L244 -56H211Z', 'url(#aqua)', ink, 4) +
        box(191, -99, 74, 12, gold, 5, ink, 3),
    )
  )
}
function moon(h, t) {
  const gap = (h - t - 257) / 3
  return (
    landscape(h, h - 202) +
    [
      [107, 0, '2 + 5'],
      [296, 0.39, '3 + 3'],
      [105, 1.21, '4 + 4'],
      [295, 1.65, '6 + 1'],
      [106, 3, '5 + 2'],
    ]
      .map(([x, i, label]) =>
        group(
          x,
          t + 134 + i * gap,
          1,
          path('M-76 0L-49 32H47L76 0Z', 'url(#rock)', ink, 4) +
            line('M-31 27h62', mint, 5) +
            box(-76, -32, 152, 48, glass, 14, i === 3 ? mint : ice, 3) +
            txt(0, 2, label, 27, i === 3 ? mint : ice),
        ),
      )
      .join('') +
    group(159, h - 216, 1.04, jumper, -10) +
    use('kettle', 63, h - 258, 0.79, -15)
  )
}
function repair(h, t) {
  const y = (t + h) / 2 - 9
  return (
    sky(h) +
    group(
      206,
      y,
      1,
      box(-187, -240, 374, 477, glass, 26, '#647ccc', 5) +
        repeat(12, (i) =>
          group(0, -145, 1, box(-10, -80, 20, 32, i % 3 ? mint : gold, 5, ink, 3), i * 30),
        ) +
        dot(0, -149, 58, ink, mint, 4) +
        txt(0, -158, 'MAKE', 14, mint) +
        txt(0, -111, '9', 50) +
        use('kettle', -132, -150, 0.93, -13) +
        box(-155, -58, 310, 57, ink, 13, gold, 3) +
        txt(0, -18, '6   +   ?   =   9', 32) +
        [6, '+', 3, 4, '−', 2, 8, '+', 5]
          .map((n, i) =>
            group(
              (i % 3) * 104 - 104,
              45 + 70 * Math.floor(i / 3),
              1,
              box(-44, -26, 88, 55, i < 2 ? brass : 'url(#shell)', 12, ink, 4) + txt(0, 13, n, 32, ink),
            ),
          )
          .join(''),
    ) +
    ['Undo', 'Reset']
      .map(
        (n, i) =>
          box(25 + 187 * i, h - 76, 175, 54, glass, 15, mint, 2) + txt(112 + 187 * i, h - 42, n, 20),
      )
      .join('')
  )
}
function rush(h, t) {
  const y = (t + h) / 2 - 22
  return (
    sky(h) +
    group(
      206,
      y,
      1,
      repeat(7, (i) => dot(0, 0, 39 + i * i * 9, '#29169842', i % 2 ? '#9656ff' : '#50dffd', 3)) +
        burst(0, 0, 2.21, mint) +
        [
          [-110, -91, 1],
          [85, -136, 0.7],
          [9, 0, 0.68],
          [115, 71, 1.24],
          [-135, 90, 0.79],
        ]
          .map(([x, b, s]) =>
            group(
              x,
              b,
              s,
              dot(0, 0, 59, 'url(#glow)') +
                dot(0, 0, 34, brass, ink, 4) +
                dot(0, 0, 25, '#e47826', gold, 3) +
                use('star', 0, 0, 2.2),
            ),
          )
          .join('') +
        path('M-189 -208L-132 -220H132L189 -208L172 -177H-172Z', 'url(#orange)', ink, 4) +
        txt(0, -187, '★   BONUS STAGE   ★', 21, ink) +
        group(-20, 169, 1.2, jumper, -19) +
        use('kettle', 92, 180, 0.95, 12),
    )
  )
}
export function arcade(h, mode) {
  const top = h < 800 ? 62 : 26
  const [name, status, action, draw] = {
    catch: ['Planet Catch', '20 PTS', 'Slide to catch the answer', catchGame],
    moon: ['Moon Hop', '2 LEFT', 'Hop to sums that make 7', moon],
    repair: ['Reactor Repair', '0:42   •   30 PTS', '', repair],
    bonus: ['Comet Rush', '0:08   •   3 / 8', 'Steer through the stars', rush],
  }[mode]
  return (
    draw(h, top) +
    box(17, top, 378, 58, glass, 17, mint, 2) +
    txt(34, top + 37, name, 22, ice, 'start') +
    txt(377, top + 35, status, 15, gold, 'end') +
    (action ? box(24, h - 74, 364, 54, ink, 17, mint, 3) + txt(206, h - 40, action, 19) : '')
  )
}
