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
  jet,
} from './art.mjs'

const lanes = [77, 206, 335]
const digits = ['75557', '26227', '71747', '71717', '55711', '74717', '74757', '71111', '75757', '75717']
export function pixel(x, y, score, s) {
  return group(
    x,
    y,
    s,
    String(score)
      .padStart(4, '0')
      .split('')
      .map((n, i) =>
        repeat(5, (j) =>
          repeat(3, (k) => (digits[n][j] & (4 >> k) ? box(i * 4 + k, j, 0.94, 0.94, gold) : '')),
        ),
      )
      .join(''),
  )
}
const tag = (x, y, label, c = ice, w = 102) =>
  box(x - w / 2, y - 19, w, 34, ink, 10, c, 2) + txt(x, y + 4, label, 15, c)
const core = (x, y, trail = true) =>
  group(
    x,
    y,
    1,
    path('M-19 -27H19L29 -12V10L17 26H-17L-29 10V-12Z', '#655a94', ink, 4) +
      dot(0, 0, 20, ink, hot, 4) +
      path('M-13 -7H13L0 11Z', hot) +
      (trail ? line('M-17 -36v-20M0 -33v-27M17 -36v-17', hot, 4) : ''),
  )
export function flight(h, mode) {
  const wall = h < 800,
    rail = h - (wall ? 132 : 143),
    ship = rail - (wall ? 65 : 93)
  const boss = mode === 'boss',
    learn = ['miss', 'retry', 'reveal'].includes(mode),
    reveal = mode === 'reveal'
  const low = mode === 'still',
    dodged = mode === 'dodge',
    lost = mode === 'impact',
    charge = mode === 'charge'
  const danger = ['warning', 'boss', 'still', 'dodge', 'impact'].includes(mode)
  const y = wall ? 69 : 37,
    q = y + (wall ? 91 : 96),
    pods = wall ? 333 : 416,
    aim = mode === 'miss' ? 0 : reveal ? 2 : 1
  const player = dodged ? 2 : aim,
    x = lanes[player]
  const initial = mode === 'first',
    points = boss ? 92 : charge ? 34 : dodged ? 12 : danger || mode === 'split' ? 10 : 0
  let scene =
    sky(h, points > 0) +
    box(15, y - 8, 311, 53, ink, 14, '#5164c0', 2) +
    txt(32, y + 13, boss ? 'M03' : charge ? 'M02' : 'M01', 14, mint, 'start') +
    txt(32, y + 34, boss ? '9 / 12' : charge ? '3 / 12' : '1 / 6', 15, ice, 'start') +
    pixel(109, y + 6, points, 5) +
    repeat(6, (i) =>
      box(207 + i * 17, y + 10, 12, 17, i < (boss ? 5 : charge ? 2 : 1) ? gold : '#394880', 3),
    ) +
    box(332, y - 10, 65, 65, 'url(#glass)', 14, soft, 2) +
    line(`M357 ${y + 9}v21M370 ${y + 9}v21`, ice, 6)
  const equation = reveal || danger || charge || mode === 'split' ? '3 + 4 = 7' : '3 + 4'
  scene += box(49, q - 29, 314, 75, ink, 23, '#5551a8', 2) + txt(206, q + 28, equation, low ? 61 : 55)
  if (boss) {
    scene += group(
      206,
      pods - 62,
      1,
      [-1, 1]
        .map((k) =>
          group(
            k * 111,
            -6,
            1,
            box(-37, -22, 74, 56, 'url(#brass)', 11, ink, 4) +
              line('M-27 -10h54M-27 1h54M-27 12h54', ink, 5),
            k * 14,
          ),
        )
        .join('') +
        box(-107, -22, 214, 62, 'url(#orange)', 12, ink, 4) +
        repeat(9, (i) => dot(i * 24 - 96, 29, 7, i === 8 ? gold : ink, ice, 1.5)) +
        use('pirate', 0, -9, 1.52) +
        [-129, 0]
          .map(
            (dx) =>
              line(`M${dx} 31v52`, ink, 14) + line(`M${dx} 31v52`, gold, 6) + use('claw', dx, 85, 1.34),
          )
          .join('') +
        tag(128, -9, '8 / 9', gold, 70),
    )
  }
  lanes.forEach((cx, i) => {
    const target = i === aim,
      broken = i === 1 && (danger || charge || mode === 'split')
    const bad = danger && (i === 1 || (boss && i === 0)),
      safe = danger && !bad
    const py = pods - (initial ? (wall ? [6, 0, 5] : [33, 12, 26])[i] : 0),
      top = pods + (boss ? 56 : 51)
    if (!boss) {
      scene +=
        line(`M${cx} ${py - 88}v50`, ink, 10) +
        line(`M${cx} ${py - 88}v50`, gold, 4) +
        use('pirate', cx, py - (wall ? 83 : 90), wall ? 0.94 : 1.05) +
        (initial ? line(`M${cx - 41} ${py - 93}v32m82 -22v33`, soft, 2) : '')
      if (!broken) {
        if (target && !learn && !danger) scene += box(cx - 55, py - 47, 110, 94, '#27ffde33', 17, mint, 4)
        scene += use('pod', cx, py) + txt(cx, py + 16, [6, 7, 9][i], low ? 59 : 47)
        if (learn && (i === 0 || (reveal && i === 2)))
          scene +=
            line(`M${cx - 32} ${py - 27}l64 54m0 -54l-64 54`, ink, 12) +
            line(`M${cx - 32} ${py - 27}l64 54m0 -54l-64 54`, hot, 7)
        if (reveal && i === 1) scene += box(cx - 54, py - 47, 108, 94, 'none', 14, mint, 4)
      } else if (!low) {
        scene +=
          burst(cx, py, 0.71) +
          group(
            cx,
            py,
            1,
            [-1, 1]
              .map(
                (d) =>
                  `<g transform="scale(${d} 1)">` +
                  path('M21 -38H46L56 -22L50 32L26 39L37 8L23 -1L35 -19Z', 'url(#orange)', ink, 3) +
                  '</g>',
              )
              .join(''),
          )
      }
    }
    if (bad || safe)
      scene +=
        box(
          cx - 51,
          top,
          102,
          rail - top - 8,
          bad ? 'url(#bars)' : '#093f5666',
          12,
          bad ? hot : mint,
          3,
        ) + tag(cx, top + 22, bad ? '!  DROP' : '✓  SAFE', bad ? '#ff8b78' : mint, 92)
  })
  if (initial)
    scene += repeat(3, (i) =>
      i === 1
        ? ''
        : group(lanes[i], pods + (wall ? 75 : 90), 1, line('M-10 -6L0 2L10 -6M-10 5L0 13L10 5', gold, 4)),
    )
  if (!learn && !danger && !charge) {
    const bolt = mode === 'bolt' || mode === 'split'
    scene += line(`M206 ${ship - 32}V${pods + 40}`, mint, bolt ? 13 : 2)
    if (bolt)
      scene +=
        line(`M206 ${ship - 30}l-13 -46l23 -18l-10 -17V${pods + 37}`, ice, 5) +
        burst(206, pods + 54, 0.4, mint)
  }
  if ((danger || charge || mode === 'split') && !lost && !boss)
    scene += core(
      206,
      dodged ? ship + 8 : danger ? ship - (wall ? 73 : 99) : pods + 14,
      !low && (dodged || (danger && !wall)),
    )
  if (charge)
    scene +=
      repeat(3, (i) => line(`M${172 + i * 34} ${ship + 25}l-10 65`, gold, 7)) +
      dot(206, pods, 68, '#5efaff33', mint, 4) +
      tag(206, pods + 90, '3 HIT COMBO   •   WARP +0.6 s', mint, 284)
  if (learn) {
    const gy = pods + 64
    scene +=
      box(47, gy, 318, wall ? 69 : 105, ink, 18, soft, 2) +
      repeat(7, (i) =>
        dot(
          (mode === 'miss' ? 90 : 110) + i * 32 + (i > 2 && mode === 'miss' ? 40 : 0),
          gy + 23,
          11,
          i < 3 ? gold : mint,
        ),
      ) +
      (mode === 'miss' ? txt(190, gy + 31, '+', 22) : '') +
      txt(
        206,
        gy + (wall ? 57 : 76),
        reveal
          ? '7 in all. Watch the middle pod.'
          : mode === 'retry'
            ? 'Try one of the two left.'
            : 'Count both groups together.',
        16,
      )
  }
  if (dodged) scene += line(`M239 ${ship - 12}q54 35 87 5`, mint, 8) + burst(x, ship, 0.74, mint)
  if (lost) scene += burst(x, ship, 1.07, hot)
  scene += low ? use('ship', x, ship, 0.86) : jet(x, ship, 0.84, dodged ? 14 : 0)
  if (initial)
    scene += use('kettle', 72, ship - 15, 1.04, -10) + tag(303, ship - 55, 'Slide to aim', gold, 145)
  if (low)
    scene += repeat(4, (i) =>
      box(161 + i * 23, ship - (wall ? 115 : 146), 20, 9, i < 2 ? gold : ink, 2, ice),
    )
  if (mode === 'split' || dodged || lost)
    scene += tag(
      dodged ? 92 : 206,
      ship - 58,
      lost ? '+10 kept   •   +0 dodge' : dodged ? 'DODGE  +2' : 'HIT  +10',
      gold,
      lost ? 239 : 150,
    )
  const hint = {
    first: 'Release to fire',
    aim: 'Release to fire',
    bolt: 'Firing!',
    split: 'Core incoming!',
    warning: 'Slide out of the stripes!',
    dodge: 'Clear!',
    impact: 'Keep flying!',
    miss: 'Shots paused',
    retry: 'Aim again',
    reveal: '3 + 4 = 7',
    charge: 'Time warp active',
    boss: 'Escape right!',
    still: 'Move to a safe lane',
  }[mode]
  return (
    scene +
    box(7, rail - 9, 398, wall ? 113 : 110, ink, 18, '#6468c3', 2) +
    lanes
      .map((cx, i) => {
        const active = i === player
        return (
          box(
            cx - 60,
            rail,
            120,
            wall ? 72 : 66,
            active ? 'url(#aqua)' : 'url(#glass)',
            13,
            active ? ice : soft,
            2,
          ) +
          group(
            cx,
            rail + (wall ? 36 : 33),
            1,
            i === 1
              ? dot(0, 0, 13, 'none', active ? ink : ice, 4) + dot(0, 0, 5, active ? ink : ice)
              : line('M7 -12L-7 0L7 12', active ? ink : ice, 6),
            i === 2 ? 180 : 0,
          )
        )
      })
      .join('') +
    txt(206, rail + (wall ? 96 : 89), hint, 17, gold)
  )
}
