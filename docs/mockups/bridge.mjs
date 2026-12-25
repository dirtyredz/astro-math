import { controls } from './hands.mjs'
import {
  ink,
  ice,
  mint,
  gold,
  hot,
  soft,
  repeat,
  group,
  use,
  path,
  line,
  box,
  dot,
  txt,
  sky,
  burst,
  pixel,
} from './art.mjs'

const steel = '#535da9',
  glass = 'url(#glass)',
  shell = 'url(#shell)',
  brass = 'url(#brass)'
const sides = (body) => body + '<g transform="translate(412 0) scale(-1 1)">' + body + '</g>'
export function canopy(h, trails = '') {
  return (
    sky(h) +
    trails +
    sides(
      path(`M0 0H166L104 55L39 99L16 173V${h - 312}L65 ${h - 242}H0Z`, glass, ink, 6) +
        line('M0 128L26 86L91 43L117 0', steel, 14) +
        line('M9 132L31 91L98 46', mint, 3) +
        path('M0 180L49 108L106 72L57 127Z', '#b2dfff28') +
        dot(17, 57, 6, ink, steel, 3) +
        line(`M6 ${h - 368}v48l36 59`, steel, 7),
    )
  )
}
export function rock(x, y, s, r = 0) {
  return group(
    x,
    y,
    s,
    path('M-56 -9L-30 -49L12 -56L47 -31L57 13L20 52L-24 47L-49 24Z', '#8274bc', ink, 5) +
      path('M-54 -9L-29 -47L11 -54L45 -30L5 -36L-28 -19L-46 21Z', '#dbc1ff') +
      path('M-45 23L-15 28L20 11L45 -29L54 12L19 50L-23 45Z', '#413570') +
      [
        [-18, -9, 13],
        [15, -25, 7],
        [19, 19, 10],
        [-22, 24, 5],
      ]
        .map(([a, b, c]) => dot(a, b + 3, c, '#c4a4ed') + dot(a, b, c, '#48386f'))
        .join(''),
    r,
  )
}
const sight = (x, y, s, c = mint) =>
  group(
    x,
    y,
    s,
    dot(0, 0, 58, 'none', ink, 5) +
      dot(0, 0, 58, 'none', c, 3) +
      repeat(4, (i) =>
        group(0, 0, 1, line('M0 -70V-46', ink, 8) + line('M0 -70V-46', c, 4), 90 * i),
      ),
  )
function glove() {
  return (
    path('M8 186L77 104L136 143L118 190Z', shell, ink, 5) +
    path('M36 150L53 131L122 171L116 189Z', '#3c70ce', ink, 3) +
    path('M53 128L82 91L127 93L147 139L122 168Z', 'url(#aqua)', ink, 5) +
    box(74, 81, 63, 64, shell, 21, ink, 4) +
    repeat(3, (i) => box(87 + i * 17, 71 + i * 2, 20, 36, shell, 10, ink, 3)) +
    path('M111 109Q135 87 147 96Q160 110 133 126L126 139', shell, ink, 4) +
    line('M85 116l16 10M81 124l15 9', '#477cca', 4) +
    dot(78, 148, 7, gold, ink, 3)
  )
}
export function dashboard(h, mode, grip, instruments, caption) {
  const hazard = mode === 'hazard',
    miss = mode === 'miss'
  return group(
    0,
    h - 250,
    1,
    path('M-6 -31L100 0L124 -17H288L312 0L418 -31V260H-6Z', glass, ink, 6) +
      sides(
        line('M-5 -23L97 8L124 -10H206', steel, 7) +
          line('M1 -17L80 7', mint, 3) +
          path('M0 89L67 76L108 93L149 183H0Z', steel, ink, 5) +
          repeat(grip >= 0 ? grip + 1 : 3, (i) =>
            box(7 + 18 * i, 98 - 3 * i, 12, 10, i === 1 ? gold : mint, 3, ink, 2),
          ),
      ) +
      (instruments ??
        box(122, 0, 168, 75, ink, 14, steel, 3) +
          txt(206, 19, 'S C O R E', 13, soft) +
          pixel(146, 25, ['hit', 'hazard'].includes(mode) ? 30 : 20, 8) +
          [mint, gold]
            .map((c, i) =>
              group(
                61 + i * 290,
                0,
                1,
                txt(0, 32, i ? 'FUEL' : 'SHIELD', 14, c) +
                  box(-47, 40, 94, 27, ink, 8, steel, 2) +
                  repeat(5, (j) => box(-41 + j * 17, 45, 14, 17, j < (i ? 3 : 5) ? c : steel, 3)),
              ),
            )
            .join('')) +
      dot(206, 173, 80, ink, steel, 6) +
      dot(206, 173, 61, glass, mint, 3) +
      (grip >= 0
        ? controls(grip)
        : box(185, 112, 42, 80, shell, 9, ink, 5) +
          box(73, 89, 266, 38, ink, 15, steel, 4) +
          box(158, 81, 96, 69, glass, 19, ink, 5) +
          dot(206, 115, 26, hot, ink, 4) +
          dot(206, 111, 20, 'url(#orange)', ice, 2) +
          path('M206 99l12 17h-24Z', ice) +
          sides(group(0, 11, 1, glove()))) +
      box(-3, 180, 418, 79, ink, 5, steel, 4) +
      box(23, 191, 366, 47, miss ? brass : 'url(#aqua)', 18, ice, 2) +
      txt(
        206,
        221,
        caption ??
          (grip >= 0
            ? 'Tap an answer to fire'
            : miss
              ? 'Try again  ↻'
              : hazard
                ? 'Hold to shield'
                : 'Drag to aim  •  Release to fire'),
        18,
        ink,
      ),
  )
}
function target(x, y, s, n) {
  return group(
    x,
    y,
    s,
    dot(0, 0, 87, 'url(#glow)') +
      path('M-39 -15L0 -90L39 -15Z', '#74ffff45') +
      use('pod', 0, 0) +
      txt(0, 17, n, 48),
  )
}
export function cockpit(h, mode, buddy = 'tempo') {
  const grip = mode.startsWith('hand-') ? Number(mode.slice(5)) - 1 : -1
  const top = h < 800 ? 64 : 25,
    base = h - 250,
    center = top + (base - top) * 0.55
  const hit = mode === 'hit',
    wrong = mode === 'miss',
    danger = mode === 'hazard'
  const prompt = hit ? '3 + 4 = 7' : danger ? 'INCOMING!' : '3 + 4 = ?'
  let view = rock(85, center - 104, 0.36, -22) + rock(350, base - 82, 0.45, 8)
  if (h > 800 && !wrong) view += rock(123, 182, 0.22, 15) + rock(277, 510, 0.28, -23)
  if (danger) {
    view +=
      burst(206, center, 1.24, hot) +
      rock(205, center, 1.55, 13) +
      dot(206, center, 34, ink, hot, 4) +
      txt(206, center + 19, '!', 55, gold)
  } else if (wrong) {
    view +=
      box(39, center - 100, 334, 208, glass, 24, gold, 3) +
      txt(206, center - 59, '8 is one too many', 23, gold) +
      repeat(7, (i) => dot(86 + i * 40, center - 11, 15, i < 3 ? gold : mint, ice, 2)) +
      line(`M70 ${center + 15}v6h112v-6m16 0v6h144v-6`, soft, 3) +
      txt(126, center + 47, 3, 23, gold) +
      txt(270, center + 47, 4, 23, mint) +
      txt(206, center + 90, '3 + 4 = 7', 32)
  } else {
    view += target(88, center + 60, 0.81, 8) + target(310, center - 58, 0.69, 5)
    if (hit)
      view +=
        burst(197, center, 1.01) +
        dot(197, center, 54, ink, gold, 4) +
        txt(197, center + 12, '+10', 36, gold)
    else view += target(197, center, 1, 7) + sight(197, center, 1)
    if (mode === 'bolt' || hit)
      view += sides(
        line(`M5 ${base - 16}L184 ${center + 39}`, mint, 10) +
          line(`M5 ${base - 16}L184 ${center + 39}`, ice, 4),
      )
  }
  return (
    canopy(h) +
    view +
    box(76, top, 260, 68, glass, 20, danger ? hot : mint, 3) +
    txt(206, top + 47, prompt, danger ? 36 : 42, danger ? gold : ice) +
    box(350, top, 48, 48, ink, 14, soft, 2) +
    line(`M368 ${top + 16}v16m12 0v-16`, ice, 5) +
    box(92, base - 72, 228, 41, ink, 14, danger ? hot : mint, 2) +
    txt(
      206,
      base - 45,
      danger
        ? 'Block the asteroid!'
        : wrong
          ? 'Count the lights'
          : hit
            ? 'Direct hit!'
            : 'SUM PATROL   •   3 / 6',
      17,
      danger ? gold : ice,
    ) +
    use(buddy, 56, base - 54, 0.84, -9) +
    dashboard(h, mode, grip) +
    (grip >= 0 ? dot(38, 49, 20, gold, ink, 3) + txt(38, 57, grip + 1, 23, ink) : '')
  )
}
const starCoin =
  dot(0, 0, 30, brass, ink, 4) + dot(0, 0, 22, '#dd721e', gold, 3) + use('star', 0, 0, 1.8)
export function hub(h, buddy = 'tempo') {
  const y = h - 335,
    top = h < 800 ? 65 : 27
  const stations = [
    [
      'Planet Catch',
      use('ship', 0, -12, 0.44) + path('M-23 14Q0 42 23 14Z', mint, ink, 3) + dot(0, 11, 7, gold),
    ],
    ['Moon Hop', rock(-8, 10, 0.38) + use('cadet', 10, -10, 0.61, 14)],
    ['Reactor Repair', dot(0, 0, 30, glass, mint, 3) + txt(0, 10, '±', 34, gold)],
    ['Comet Rush', starCoin],
  ]
  return (
    canopy(h) +
    box(17, top, 378, 61, glass, 18, steel, 3) +
    use('cadet', 54, top + 31, 0.77) +
    txt(91, top + 38, 'Maya ▾', 20, ice, 'start') +
    txt(370, top + 37, 'SHIP HUB', 18, mint, 'end') +
    group(
      206,
      (top + 65 + y - 100) / 2,
      1,
      rock(-111, -13, 0.42) +
        target(0, 0, 0.8, 7) +
        sight(0, 0, 0.84) +
        use(buddy, 115, 23, 0.92, 10),
    ) +
    group(
      0,
      y,
      1,
      path('M-5 -127L102 -84H310L417 -127V351H-5Z', 'url(#glass)', ink, 6) +
        sides(
          line('M0 -119L104 -76H206', steel, 8) +
            line('M4 -110L87 -76', mint, 4) +
            path('M0 295L141 58H194L151 335H0Z', '#455499', ink, 5) +
            repeat(4, (i) => box(9 + 17 * i, -85 + i * 5, 11, 10, i % 2 ? mint : gold, 2, ink, 2)),
        ) +
        box(81, -95, 250, 105, ink, 19, mint, 3) +
        txt(206, -61, 'SUM PATROL', 29, gold) +
        txt(206, -37, 'Cockpit  •  Addition to 10', 15) +
        box(46, -22, 320, 57, brass, 18, ice, 3) +
        txt(206, 15, 'PLAY  ▶', 24, ink) +
        stations
          .map(([name, icon], i) =>
            group(
              110 + 192 * (i % 2),
              116 + 139 * Math.floor(i / 2),
              1,
              path('M-87 50L-79 -46L-62 -61H62L79 -46L87 50L76 64H-76Z', steel, ink, 4) +
                box(-74, -50, 148, 86, glass, 13, ink, 3) +
                group(0, -22, 0.84, icon) +
                txt(0, 25, name, 16) +
                box(-70, 39, 140, 20, ink, 7) +
                txt(0, 54, 'COMING SOON', 12, soft),
            ),
          )
          .join(''),
    )
  )
}
