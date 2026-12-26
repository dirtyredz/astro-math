import {
  box,
  dot,
  gold,
  group,
  hot,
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
import { canopy, dashboard, rock } from './bridge.mjs'
import { asteroid, hud, instruments } from './approach.mjs'
import { customize } from './customize.mjs'
import { button, title } from './screens.mjs'

export const pilotSheets = [
  's2-guest First launch · Guest',
  's2-hub Returning pilot',
  's2-recent Recent pilots · matching names',
  's2-locker Pilot locker',
  's2-add Add pilot · keyboard',
  's2-edit Edit pilot · keyboard',
  's2-picture Choose a picture',
  's2-customize Grade and appearance',
  's2-cockpit Cadet and Tempo',
  's2-results Personal best',
  's2-bests Device bests',
  's2-loading Loading a pilot',
  's2-error Retry a save',
]
const glass = 'url(#glass)'
const edge = '#657bcc'
const center = (y, label, size = 18, color = ice) =>
  txt(
    206,
    y,
    label,
    size,
    color,
    'middle',
    'stroke="#080e32" stroke-width="5" paint-order="stroke"',
  )
const panel = (y, height, stroke = edge) => box(22, y, 368, height, glass, 22, stroke, 2)
const heading = (y, label) => center(y, title, 17, mint) + center(y + 43, label, 32, gold)
const pair = (y, left, right) => button(y, left, '', 24, 176) + button(y, right, '', 212, 176)

const pictures = [
  [
    'Sun',
    gold,
    repeat(8, (i) => group(0, 0, 1, path('M-5 -16L0 -26L5 -16Z', gold), 45 * i)) +
      dot(0, 0, 14, 'url(#brass)') +
      dot(-5, -2, 2, ink) +
      dot(5, -2, 2, ink) +
      line('M-5 5Q0 10 5 5', ink, 2),
  ],
  [
    'Moon',
    '#cfacff',
    path('M12 -21A24 24 0 1 0 20 14Q-10 12 12 -21Z', 'url(#shell)') + use('star', 15, -6, 0.8),
  ],
  ['Ship', mint, use('ship', 0, 0, 0.37, -17)],
  ['Rock', '#fc95ed', rock(0, 0, 0.38, 24)],
  ['Bolt', hot, path('M-1 -22H15L4 -5H17L-12 24L-4 4H-16Z', 'url(#orange)', gold, 2)],
  [
    'Orbit',
    '#88ceff',
    dot(0, 0, 17, 'url(#rock)', ice, 1.5) + line('M-17 -3Q-41 18 0 6T17 -8', mint, 3),
  ],
]
export function badge(i, x, y, s = 1) {
  const [, color, art] = pictures[i]
  return group(x, y, s, dot(0, 0, 31, ink, color, 3) + art)
}
const pilots = ['Maya', 'Maya', 'Guest']
function identity(i, y, detail, tag, selected = false) {
  return (
    panel(y, 90, selected ? mint : edge) +
    badge(i, 70, y + 45) +
    txt(118, y + 40, pilots[i], 25, ice, 'start') +
    txt(118, y + 66, detail, 16, soft, 'start') +
    txt(368, y + 53, tag, 19, selected ? mint : gold, 'end')
  )
}

export function hub(h, i, scene = {}) {
  const y = h - 328
  const cy = (y + 138) / 2
  return (
    canopy(h) +
    center(50, title, 30, gold) +
    identity(i, 76, 'Grade 1', 'Switch ›', true) +
    group(
      206,
      cy,
      h < 800 ? 1 : 1.18,
      dot(0, 0, 120, 'url(#glow)') +
        (scene.rock ?? rock(-108, -20, 0.39, 17)) +
        use('helmet', 0, 0, 1.18) +
        (scene.tempo ?? use('tempo', 121, 30, 0.92, 9)) +
        (scene.stars ?? use('star', -88, 43, 1.2) + use('star', 85, -58, 0.9)),
    ) +
    group(
      0,
      y,
      1,
      path('M0 -35L86 0H326L412 -35V330H0Z', glass, ink, 5) +
        line('M0 -26L86 9H326L412 -26', edge, 6) +
        line('M128 9H284', mint, 4) +
        center(64, 'SUM PATROL', 32) +
        center(98, 'Tap the answer on a space rock!', 17, soft) +
        button(129, 'PLAY  ▶', 'go') +
        pair(211, 'Locker', 'Device bests'),
    )
  )
}

function recent(y) {
  return (
    heading(y, 'Recent pilots') +
    center(y + 85, 'Tap a picture to switch or Fly to start.', 16) +
    identity(0, y + 120, 'Sun  ·  Grade 1', '✓ Active', true) +
    identity(1, y + 228, 'Moon  ·  Grade 1', '') +
    button(y + 244, 'Fly ▶', 'on', 262, 112) +
    identity(2, y + 336, 'Ship  ·  Grade 1', '') +
    button(y + 352, 'Fly ▶', 'on', 262, 112) +
    button(y + 463, '+  Add pilot', 'go') +
    button(y + 542, 'Back to hub')
  )
}

function locker(y) {
  return (
    heading(y, 'Pilot locker') +
    identity(0, y + 76, 'Sun  ·  Grade 1', 'Edit ›', true) +
    button(y + 184, 'Grade and appearance') +
    button(y + 261, 'Switch pilot') +
    panel(y + 352, 150) +
    center(y + 388, 'For everyone on this device', 17, soft) +
    button(y + 414, 'Sound   ON', 'on', 40, 158) +
    button(y + 414, 'Motion   OFF', '', 214, 158) +
    button(y + 542, 'Back to hub', 'go')
  )
}

function keyboard(y) {
  const key = (x, top, w, label, go = false) =>
    box(x, top, w, 48, go ? mint : '#354673', 9) +
    txt(x + w / 2, top + 31, label, 18, go ? ink : ice)
  return group(
    0,
    y,
    1,
    box(0, 0, 412, 264, ink, 16, edge, 2) +
      ['QWERTYUIOP', 'ASDFGHJKL', 'ZXCVBNM']
        .map((letters, row) =>
          repeat(letters.length, (i) =>
            key(8 + (10 - letters.length) * 20 + i * 40, 16 + row * 58, 36, letters[i]),
          ),
        )
        .join('') +
      key(8, 132, 55, '↑') +
      key(349, 132, 55, '⌫') +
      key(8, 190, 74, '?123') +
      key(90, 190, 212, 'Space') +
      key(310, 190, 94, 'Done', true),
  )
}

function editor(h, edit) {
  const y = (h - 732) * 0.5
  return (
    heading(y + 36, edit ? 'Edit pilot' : 'Add pilot') +
    panel(y + 104, 112) +
    badge(edit ? 0 : 4, 86, y + 160, 1.38) +
    button(y + 130, 'Change picture', '', 150, 219) +
    txt(27, y + 255, 'Nickname', 18, soft, 'start') +
    box(24, y + 271, 364, 66, ink, 16, mint, 3) +
    txt(44, y + 314, edit ? 'Maya' : 'Rio', 27, ice, 'start') +
    group(edit ? 125 : 96, y + 304, 1, line('M0 -18v36', mint, 3)) +
    button(y + 366, 'Cancel', '', 24, 138) +
    button(y + 366, edit ? 'Save' : 'Add pilot', 'go', 175, 213) +
    keyboard(h - 264)
  )
}

function picker(y) {
  return (
    heading(y, 'Pick a picture') +
    center(y + 90, 'Look for it beside your name.') +
    repeat(6, (i) =>
      group(
        86 + 120 * (i % 3),
        y + 202 + 158 * Math.floor(i / 3),
        1,
        box(-54, -70, 108, 140, glass, 20, i === 0 ? mint : edge, 3) +
          badge(i, 0, -12, 1.25) +
          txt(0, 50, pictures[i][0], 18) +
          (i === 0 ? dot(39, -54, 14, mint, ink, 2) + line('M32 -54l5 5 9 -10', ink, 3) : ''),
      ),
    ) +
    button(y + 466, 'Use Sun', 'go') +
    button(y + 542, 'Cancel')
  )
}

export function patrol(h, scene = {}) {
  const y = h - 310
  return (
    canopy(h, scene.trails) +
    (scene.hud ?? hud(false)) +
    (scene.field ??
      group(94, y * 0.49, 1, asteroid(6, 0.83, -24)) +
        group(206, y * 0.72, 1, asteroid(7, 0.95, 10)) +
        group(318, y * 0.49, 1, asteroid(8, 0.83, 35))) +
    group(
      0,
      y,
      1,
      box(25, -39, 185, 75, glass, 24, edge, 2) +
        use('helmet', 67, -2, 0.48) +
        txt(147, 6, 'Maya', 21, mint) +
        use('tempo', 355, -3, 0.84, -9),
    ) +
    dashboard(
      h,
      'aim',
      0,
      scene.panel ?? instruments(false, false),
      scene.caption ?? 'Tap a number to fire',
    )
  )
}

const mission = 'Sum Patrol  ·  Grade 1  ·  6 questions'
function results(y) {
  return (
    heading(y, 'Patrol complete!') +
    center(y + 87, mission, 17) +
    panel(y + 124, 304, mint) +
    badge(0, 206, y + 186, 1.35) +
    center(y + 265, 'Maya', 25) +
    center(y + 336, '50 / 60', 56, gold) +
    center(y + 391, 'New personal best!', 23, mint) +
    button(y + 466, 'Play again', 'go') +
    pair(y + 542, 'Hub', 'Device bests')
  )
}

function bests(y) {
  return (
    heading(y, 'Device bests') +
    center(y + 87, mission, 17) +
    identity(1, y + 124, 'Moon', '60 / 60') +
    identity(0, y + 232, 'Sun  ·  You', '50 / 60', true) +
    identity(2, y + 340, 'Ship', '30 / 60') +
    box(56, y + 458, 300, 44, ink, 18) +
    center(y + 487, 'Best score for each pilot', 18, soft) +
    button(y + 542, 'Back to hub')
  )
}

function pending(y, error) {
  return (
    heading(y, error ? 'Couldn’t save' : 'Loading pilot') +
    panel(y + 124, 302, error ? hot : mint) +
    badge(error ? 0 : 1, 206, y + 216, 1.85) +
    center(y + 328, error ? 'Maya  ·  Sun' : 'Maya  ·  Moon', 25) +
    (error
      ? center(y + 377, 'Sum Patrol  ·  50 points', 20, gold) +
        box(42, y + 451, 328, 44, ink, 18) +
        center(y + 480, 'Try saving this score again.') +
        button(y + 524, 'Retry save', 'go')
      : center(y + 379, 'Getting your ship ready…', 18, mint) +
        dot(206, y + 529, 77, ink, edge, 2) +
        use('tempo', 206, y + 529, 1.6))
  )
}

export function pilotScreen(h, mode) {
  if (mode === 's2-cockpit') return patrol(h)
  if (mode === 's2-hub' || mode === 's2-guest') return hub(h, mode === 's2-hub' ? 0 : 2)
  const y = (h - 570) / 2
  const screens = {
    's2-recent': () => recent(y),
    's2-locker': () => locker(y),
    's2-add': () => editor(h, false),
    's2-edit': () => editor(h, true),
    's2-picture': () => picker(y),
    's2-customize': () => customize(h, 'Maya · Sun'),
    's2-results': () => results(y),
    's2-bests': () => bests(y),
    's2-loading': () => pending(y, false),
    's2-error': () => pending(y, true),
  }
  return sky(h, true) + screens[mode]()
}
