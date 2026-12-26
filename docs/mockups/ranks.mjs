import {
  box,
  dot,
  gold,
  group,
  ice,
  ink,
  line,
  mint,
  path,
  repeat,
  sky,
  soft,
  txt,
  use,
} from './art.mjs'
import { canopy, rock } from './bridge.mjs'
import { appearance } from './customize.mjs'
import { badge } from './players.mjs'
import { button, title } from './screens.mjs'

export const rankSheets = [
  'ranks-new Guest · Cadet I · Kindergarten · 0 of 18',
  'ranks-hub Maya · Navigator III · Grade 2 · 6 to go',
  'ranks-customize Pilot locker · Appearance and shared settings',
  'ranks-promotion Cadet I to Cadet II · Kindergarten',
  'ranks-grade Cadet IV to Scout I · Next flight in Grade 1',
  'ranks-history Earlier records · Fresh start at Cadet I',
  'ranks-final Admiral IV · Grade 5 · All 24 ranks complete',
]
const glass = 'url(#glass)'
const edge = '#657bcc'
const center = (y, t, size = 18, color = ice) =>
  txt(206, y, t, size, color, 'middle', 'stroke="#080e32" stroke-width="4" paint-order="stroke"')
const panel = (y, h, color = edge) => box(22, y, 368, h, glass, 22, color, 2)
const pair = (y, left) => button(y, left, '', 24, 176) + button(y, 'Device bests', '', 212, 176)

function wings(x, y, s, level) {
  return group(
    x,
    y,
    s,
    [-1, 1]
      .map(
        (k) =>
          `<g transform="scale(${k} 1)">` +
          path('M18 -18L84 -31L72 -10L29 3L61 -3L48 12L20 18Z', 'url(#brass)', ink, 4) +
          line('M30 -14L74 -23', ice, 3) +
          '</g>',
      )
      .join('') +
      path('M0 -38L34 -21L30 17L0 40L-30 17L-34 -21Z', 'url(#brass)', ink, 4) +
      path('M0 -29L26 -16L23 13L0 30L-23 13L-26 -16Z', ink, ice, 2) +
      path('M0 -22L6 -10L19 -8L9 2L12 15L0 9L-12 15L-9 2L-19 -8L-6 -10Z', 'url(#brass)') +
      repeat(((level - 1) % 4) + 1, (i) =>
        dot(13 * i - 6.5 * ((level - 1) % 4), 23, 4, mint, ink, 1.5),
      ),
  )
}

function meter(y, count, next) {
  return group(
    0,
    y,
    1,
    txt(42, 0, `${count}/18 questions`, 17, ice, 'start') +
      txt(370, 0, `${18 - count} to ${next}`, 16, mint, 'end') +
      repeat(18, (i) =>
        box(
          44 + 18 * i + 2 * Math.floor(i / 6),
          13,
          15,
          17,
          i < count ? 'url(#aqua)' : ink,
          4,
          i < count ? ice : edge,
          1.4,
        ),
      ),
  )
}

function hub(h, mode) {
  const final = mode === 'ranks-final'
  const fresh = mode === 'ranks-new'
  const [level, rank, grade] = final
    ? [24, 'Admiral IV', 'Grade 5']
    : fresh
      ? [1, 'Cadet I', 'Kindergarten']
      : [11, 'Navigator III', 'Grade 2']
  const y = h - 382
  return (
    canopy(h) +
    center(46, title, 30, gold) +
    panel(68, 78, mint) +
    badge(fresh ? 2 : 0, 68, 107, 0.86) +
    txt(111, 116, fresh ? 'Guest' : 'Maya', 25, ice, 'start') +
    txt(363, 114, 'Switch ›', 19, mint, 'end') +
    group(
      206,
      (146 + y) / 2,
      h < 800 ? 1 : 1.32,
      dot(0, 0, 123, 'url(#glow)') +
        rock(-104, -21, 0.4, 17) +
        use('helmet', 0, final ? -13 : 0, 1.26) +
        use('tempo', 114, 21, 0.94, 9) +
        use('star', -86, 47, 1.2) +
        use('star', 84, -57, 0.9) +
        (final ? wings(0, 55, 0.85, 24) : ''),
    ) +
    group(
      0,
      y,
      1,
      path('M0 -32L83 0H329L412 -32V390H0Z', glass, ink, 5) +
        line('M0 -22L83 9H329L412 -22', edge, 6) +
        line('M128 9H284', mint, 4) +
        center(54, rank, 31, gold) +
        center(84, `Level ${level} of 24  ·  ${grade}`, 18) +
        (final
          ? center(127, 'All 24 ranks complete!', 23, mint) +
            center(160, 'Keep flying for a new best.', 17)
          : meter(121, fresh ? 0 : 12, fresh ? 'Cadet II' : 'Navigator IV')) +
        center(205, 'SUM PATROL', 24) +
        button(225, 'PLAY  ▶', 'go') +
        pair(301, 'Locker'),
    )
  )
}
function locker(h) {
  const large = h > 800
  const y = large ? 119 : 110
  const end = large ? 685 : 490
  return (
    sky(h, true) +
    center(43, 'Pilot locker', 29, gold) +
    panel(61, end - 73) +
    group(0, y, 1, appearance(large)) +
    txt(132, y - 15, 'Maya', 22, ice, 'start') +
    txt(363, y - 15, 'Edit ›', 17, mint, 'end') +
    txt(132, y + 13, 'Navigator III', 19, gold, 'start') +
    txt(132, y + 36, 'Level 11  ·  Grade 2', 16, soft, 'start') +
    box(65, end - 6, 282, 32, ink, 14) +
    center(end + 16, 'For everyone on this device', 16, soft) +
    button(end + 32, 'Sound   ON', 'on', 24, 176) +
    button(end + 32, 'Motion   OFF', '', 212, 176) +
    button(end + 111, 'Switch pilot', '', 24, 176) +
    button(end + 111, 'Save', 'go', 212, 176) +
    center(end + 207, '‹  Back to hub', 18, mint)
  )
}

function promotion(h, grade) {
  const gap = (h - 732) / 4
  const y = 222 + gap * 2
  return (
    sky(h, true) +
    center(47 + gap, 'Patrol complete!', 30, gold) +
    panel(71 + gap, 140) +
    center(103 + gap, 'Sum Patrol  ·  Kindergarten', 18) +
    badge(0, 70, 148 + gap, 0.8) +
    txt(108, 155 + gap, 'Maya', 21, ice, 'start') +
    txt(360, 160 + gap, '50 / 60', 35, gold, 'end') +
    center(191 + gap, '6 questions done  ·  Personal best 50', 16, mint) +
    group(
      0,
      y,
      1,
      dot(206, 67, 122, 'url(#glow)') +
        repeat(12, (i) => group(206, 65, 1, line('M0 -54V-66', i % 2 ? mint : gold, 4), i * 30)) +
        wings(206, 65, 1.26, grade ? 5 : 2) +
        use('star', 68, 38, 1.3) +
        use('star', 338, 83, 1.6) +
        center(156, grade ? 'Grade up!' : 'Rank up!', 34, gold) +
        center(194, grade ? 'Cadet IV  →  Scout I' : 'Cadet I  →  Cadet II', 25) +
        center(
          225,
          grade ? 'Level 5 of 24  ·  Grade 1' : 'Level 2 of 24  ·  Kindergarten',
          18,
          mint,
        ) +
        panel(247, 83) +
        meter(279, 0, grade ? 'Scout II' : 'Cadet III'),
    ) +
    button(h - 152, grade ? 'Play again  ·  Grade 1  ▶' : 'Play again  ▶', 'go') +
    pair(h - 77, 'Hub')
  )
}

function history(h) {
  const gap = (h - 732) / 4
  const row = (y, grade, score) =>
    txt(48, y, grade, 18, ice, 'start') + txt(364, y, score + ' / 60', 20, gold, 'end')
  return (
    sky(h, true) +
    center(49 + gap, 'My records', 31, gold) +
    group(
      0,
      74 + gap,
      1,
      panel(0, 217, mint) +
        badge(0, 70, 46, 0.87) +
        txt(113, 54, 'Alexandria', 23, ice, 'start') +
        line('M44 91H368', edge, 2) +
        center(128, 'Cadet I  ·  Level 1 of 24', 22, gold) +
        center(159, 'Kindergarten  ·  0/18 questions', 17) +
        center(193, 'No ranked score yet', 16, soft),
    ) +
    group(
      0,
      314 + gap * 2,
      1,
      panel(0, 239) +
        center(39, 'Earlier records', 24, gold) +
        center(72, 'Sum Patrol  ·  Grade 4 before the update', 16, soft) +
        row(118, 'Grade 2', 40) +
        row(155, 'Grade 3', 60) +
        row(192, 'Grade 4', 50) +
        line('M44 213H368', edge, 2),
    ) +
    box(22, 561 + gap * 2, 368, 40, ink, 16) +
    center(587 + gap * 2, 'Everyone starts at Cadet I now.', 16, mint) +
    button(h - 117, 'PLAY  ▶', 'go') +
    center(h - 21, '‹  Back to hub', 17)
  )
}

export function rankScreen(h, mode) {
  if (mode === 'ranks-customize') return locker(h)
  if (mode === 'ranks-history') return history(h)
  if (mode === 'ranks-grade' || mode === 'ranks-promotion')
    return promotion(h, mode === 'ranks-grade')
  return hub(h, mode)
}
