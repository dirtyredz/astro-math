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
  soft,
  txt,
  use,
} from './art.mjs'
import { bridge, deck, flightScreen } from './flight.mjs'
import { appearance } from './customize.mjs'
import { badge } from './players.mjs'
import { button, title } from './screens.mjs'

export const rankSheets = [
  'ranks-new Guest · Cadet I',
  'ranks-customize Pilot locker · Earned grade',
  'ranks-grade Cadet IV to Scout I · Grade 1',
  'ranks-final Fleet Admiral IV · All 52 complete',
  'ranks-history Before ranks · Personal bests',
  'ranks-steps Worked correction · Negative values',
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

function meter(y, next) {
  return (
    center(y, '0/36 questions  ·  Next up: ' + next, 16, mint) +
    repeat(6, (i) => box(44 + 55 * i, y + 14, 49, 18, ink, 5, edge, 2)) +
    center(y + 59, 'Each patrol adds 6 questions.', 16, soft)
  )
}
function hub(h, final) {
  const y = h - 394
  return (
    bridge(h) +
    center(46, title, 30, gold) +
    panel(68, 78, mint) +
    badge(final ? 0 : 2, 68, 107, 0.86) +
    txt(111, 116, final ? 'Maya' : 'Guest', 25, ice, 'start') +
    txt(363, 114, 'Switch ›', 19, mint, 'end') +
    group(
      206,
      (142 + y) / 2,
      h < 800 ? 0.95 : 1.28,
      dot(0, 0, 123, 'url(#glow)') +
        use('helmet', 0, -12, 1.18) +
        use('tempo', 108, 12, 0.94, 9) +
        wings(0, 50, 0.83, final ? 52 : 1),
    ) +
    deck(
      y,
      center(56, final ? 'Fleet Admiral IV' : 'Cadet I', 31, gold) +
        center(85, final ? 'Level 52 of 52  ·  Grade 12' : 'Level 1 of 52  ·  Kindergarten', 18) +
        (final
          ? center(137, 'All 52 ranks complete!', 23, mint) +
            center(172, 'Keep flying for a new best.', 17)
          : meter(122, 'Cadet II')) +
        center(217, 'SUM PATROL', 22) +
        button(232, 'PLAY  ▶', 'go') +
        pair(310, 'Locker'),
    )
  )
}
function locker(h) {
  const large = h > 800
  const y = large ? 119 : 110
  const end = large ? 685 : 490
  return (
    bridge(h) +
    center(43, 'Pilot locker', 29, gold) +
    panel(61, end - 73) +
    group(0, y, 1, appearance(large)) +
    txt(132, y - 15, 'Maya', 22, ice, 'start') +
    txt(363, y - 15, 'Edit ›', 17, mint, 'end') +
    txt(132, y + 13, 'Navigator III', 19, gold, 'start') +
    txt(132, y + 36, 'Level 11  ·  Grade 2', 16, soft, 'start') +
    deck(end + 14, '') +
    box(65, end - 6, 282, 32, ink, 14) +
    center(end + 16, 'For everyone on this device', 16, soft) +
    button(end + 32, 'Sound   ON', 'on', 24, 176) +
    button(end + 32, 'Motion   OFF', '', 212, 176) +
    button(end + 111, 'Switch pilot', '', 24, 176) +
    button(end + 111, 'Save', 'go', 212, 176) +
    center(end + 207, '‹  Back to hub', 18, mint)
  )
}

function promotion(h) {
  const y = h - 405
  return (
    bridge(h) +
    center(53, 'Patrol complete!', 32, gold) +
    center(94, 'Kindergarten  ·  50 / 60', 20) +
    group(
      206,
      (y + 117) / 2,
      h < 800 ? 1.55 : 2,
      dot(0, 0, 109, 'url(#glow)') +
        wings(0, 0, 1, 5) +
        use('star', -50, -43, 1.1) +
        use('star', 54, 29, 0.8),
    ) +
    deck(
      y,
      center(55, 'RANK UP', 18, mint) +
        center(104, 'Cadet IV  ›  Scout I', 29, gold) +
        center(139, 'Level 5 of 52  ·  Grade 1', 19) +
        meter(182, 'Scout II') +
        button(266, 'Play again  ·  Grade 1  ▶', 'go') +
        pair(337, 'Hub'),
    )
  )
}
function history(h) {
  const gap = (h - 732) / 4
  const row = (y, grade, score) =>
    txt(48, y, grade, 18, ice, 'start') + txt(364, y, score + ' / 60', 20, gold, 'end')
  return (
    bridge(h) +
    center(49 + gap, 'My records', 31, gold) +
    group(
      0,
      74 + gap,
      1,
      panel(0, 217, mint) +
        badge(0, 70, 46, 0.87) +
        txt(113, 54, 'Alexandria', 23, ice, 'start') +
        line('M44 91H368', edge, 2) +
        center(128, 'Cadet I  ·  Level 1 of 52', 22, gold) +
        center(159, 'Kindergarten  ·  0/36 questions', 17) +
        center(193, 'No ranked score yet', 16, soft),
    ) +
    group(
      0,
      314 + gap * 2,
      1,
      panel(0, 239) +
        center(39, 'Before ranks', 24, gold) +
        center(72, 'Sum Patrol  ·  Grade 4 before the update', 16, soft) +
        row(118, 'Grade 2', 40) +
        row(155, 'Grade 3', 60) +
        row(192, 'Grade 4', 50) +
        line('M44 213H368', edge, 2),
    ) +
    deck(h - 130, '') +
    box(22, 561 + gap * 2, 368, 40, ink, 16) +
    center(587 + gap * 2, 'Everyone starts at Cadet I now.', 16, mint) +
    button(h - 117, 'PLAY  ▶', 'go') +
    center(h - 21, '‹  Back to hub', 17)
  )
}

export function rankScreen(h, mode) {
  if (mode === 'ranks-customize') return locker(h)
  if (mode === 'ranks-history') return history(h)
  if (mode === 'ranks-grade') return promotion(h)
  if (mode === 'ranks-steps') return flightScreen(h, mode)
  return hub(h, mode === 'ranks-final')
}
