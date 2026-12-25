import {
  ink,
  ice,
  mint,
  gold,
  hot,
  soft,
  defs,
  group,
  use,
  path,
  line,
  dot,
  box,
  txt,
  repeat,
  pixel,
  burst,
} from './art.mjs'
import { canopy, rock, dashboard } from './bridge.mjs'
import { tempoDef } from './sidekicks.mjs'

const steel = '#535da9'
const glass = 'url(#glass)'
const outline = 'paint-order="stroke" stroke="' + ink + '" stroke-width="7"'

export function instruments(clear, damage, prompt) {
  const edge = damage ? hot : mint
  return (
    box(122, 0, 168, 75, glass, 14, edge, 3) +
    txt(206, 21, 'SUM PATROL', 13, edge) +
    (prompt ?? txt(206, 59, clear || damage ? '3 + 4 = 7' : '3 + 4 = ?', 31)) +
    txt(61, 32, 'SHIELDS', 14, mint) +
    box(14, 38, 94, 32, ink, 8, steel, 2) +
    repeat(damage ? 2 : 3, (i) =>
      group(
        32 + i * 29,
        54,
        1,
        path('M0 -12L11 -8L10 1Q9 8 0 13Q-9 8 -10 1L-11 -8Z', mint) +
          path('M0 -8L7 -5L6 1Q5 5 0 9Z', '#1665bd') +
          line('M-7 0L-7 -5L-2 -7', ice, 2),
      ),
    ) +
    (damage ? line('M84 48L96 60M84 60L96 48', hot, 4) : '') +
    txt(351, 32, 'ENERGY', 14, gold) +
    box(304, 40, 94, 27, ink, 8, steel, 2) +
    repeat(6, (i) => box(309 + i * 14.3, 45, 12, 17, i < (clear ? 3 : 2) ? gold : steel, 3))
  )
}

export function hud(clear, question = '3 / 6') {
  return (
    box(12, 25, 222, 68, glass, 21, mint, 3) +
    txt(54, 64, 'SCORE', 15, soft) +
    pixel(93, 39, clear ? 30 : 20, 8) +
    box(244, 25, 94, 58, ink, 14, mint, 2) +
    txt(291, 46, 'SUM PATROL', 12, mint) +
    txt(291, 72, question, 22) +
    box(350, 25, 48, 48, ink, 15, soft, 2) +
    line('M368 41v16M380 41v16', ice, 5)
  )
}

export function asteroid(n, scale, angle) {
  const radius = scale * 63
  const size = 25 + scale * 22
  return (
    dot(0, 0, radius * 1.55, 'url(#glow)') +
    dot(0, 0, radius, ink, mint, 2.5) +
    rock(0, 0, scale, angle) +
    txt(0, size * 0.35, n, size, ice, 'middle', outline)
  )
}

export function explosion(i) {
  return (
    dot(0, 0, 103, 'url(#glow)') +
    burst(0, 0, 0.86, gold) +
    repeat(7, (j) =>
      group(
        0,
        0,
        1,
        rock(0, -55 - ((j * 7) % 24), 0.11 + (j % 3) * 0.055, j * 70),
        j * 51 + i * 20,
      ),
    ) +
    path(
      'M-48 3L-19 -12L-28 -37L-4 -25L16 -49L18 -21L43 -15L24 4L43 31L11 21L-10 46L-17 20L-43 25L-26 8Z',
      'url(#orange)',
      gold,
      4,
    ) +
    dot(0, 0, 18, ice)
  )
}

function impact() {
  const arc = 'M35 553Q206 464 377 553'
  return (
    dot(206, 464, 172, 'url(#cloud)') +
    burst(206, 505, 1.28, hot) +
    group(206, 417, 1, asteroid(8, 1.48, -26)) +
    path(arc + 'V620Q206 540 35 620Z', '#ff506441') +
    line(arc, hot, 18) +
    line(arc, gold, 8) +
    line(arc, ice, 3) +
    line('M206 510L184 535L189 544L163 560M206 510L227 527L223 537L243 549', ice, 4) +
    burst(206, 508, 0.57)
  )
}

function fragments(x, y, landed) {
  const angle = (Math.atan2(y - 483, x - 206) * 180) / Math.PI
  const distance = Math.hypot(x - 206, y - 483)
  return group(
    206,
    483,
    1,
    group(
      landed ? distance - 48 : distance - 86,
      0,
      1,
      path('M-62 0L0 -13V13Z', '#ff993d99') +
        line('M-48 0H0M-37 -12L-15 -10M-29 13L-15 10', gold, 3) +
        rock(-35, 9, 0.13, 35) +
        rock(-21, -15, 0.17, 75) +
        rock(0, 0, 0.32, 15),
    ),
    angle,
  )
}

function flight(t, phase) {
  const damage = phase === 'miss'
  const clear = phase === 'clear'
  const correct = phase === 'hit' || phase === 'split' || clear
  const targets = [
    [125 - 44 * t, 328 + 69 * t, 8],
    [206, 364 + 119 * t, 7],
    [287 + 44 * t, 295 + 47 * t, 5],
  ]
  const trails = repeat(46, (i) => {
    const d = 55 + ((i * 73 + t * 134) % 221)
    return group(
      206,
      280,
      1,
      path(
        'M-1 -' + d + 'l1 -' + d * 0.15 + ' 1 ' + d * 0.15 + 'Z',
        i % 3 ? '#b9ceff80' : '#52ffebaf',
      ),
      i * 137.5,
    )
  })
  const action = damage
    ? impact()
    : targets
        .map(([x, y, n], i) => {
          const target = group(x, y, 1, asteroid(n, 0.5 + 0.48 * t, i * 55 - 25 + 18 * t))
          if (!correct) return target
          if (n !== 7) {
            if (phase === 'hit') return target
            return clear
              ? fragments(x, y, true) + group(x, y, 1, explosion(i))
              : target + fragments(x, y, false)
          }
          if (phase === 'split') return group(x, y, 0.55, explosion(i))
          if (clear) return ''
          const ray = 'M206 675V526'
          return (
            target +
            line(ray, mint, 10) +
            line(ray, ice, 4) +
            line('M206 526L183 508L186 492L154 474M206 526L232 503L228 488L258 466', gold, 4) +
            burst(206, 526, 0.44) +
            dot(206, 526, 12, ice)
          )
        })
        .join('')
  const message = clear ? 'All clear!  +10' : damage ? 'Shield hit!  −1' : ''
  return (
    canopy(915, trails) +
    hud(clear) +
    action +
    use('tempo', 56, 611, 0.84, -9) +
    (message
      ? box(91, 593, 230, 41, ink, 15, damage ? hot : mint, 2) +
        txt(206, 621, message, 21, damage ? gold : ice)
      : '') +
    dashboard(
      915,
      damage ? 'miss' : 'aim',
      0,
      instruments(correct, damage),
      damage ? 'Try again' : correct ? 'Sum Patrol' : 'Tap a number to fire',
    )
  )
}

const frames = [
  ['00 s', 'First sight', 0],
  ['12 s', 'Closing in', 0.5],
  ['24 s', 'Near impact', 1],
  ['TAP 7', 'One shot hits 7', 1, 'hit'],
  ['CHAIN REACTION', 'Fragments fly outward', 1, 'split'],
  ['ALL CLEAR', 'Fragments destroy 8 and 5', 1, 'clear'],
  ['TAP 8 OR WAIT 25 s', 'One shield lost', 1, 'miss'],
]
export const width = 432 * frames.length + 60,
  height = 1130
export const overview = `<!doctype html><html lang="en"><meta charset="utf-8">
<meta name="viewport" content="width=device-width,initial-scale=1">
<title>Sum Patrol · Asteroid approach</title>
<style>body{margin:0;background:#090f26}svg{display:block;width:100%;height:auto;font:900 16px 'Arial Black',Arial,sans-serif;stroke-linejoin:round;stroke-linecap:round}</style>
<svg xmlns="http://www.w3.org/2000/svg" width="${width}" height="${height}" viewBox="0 0 ${width} ${height}" role="img" aria-label="Sum Patrol. Three numbered asteroids grow over 25 seconds. Tap seven to fire one shot. Seven breaks apart and its fragments destroy eight and five. A wrong answer or timeout costs one shield.">
${defs}${tempoDef}<defs><clipPath id="phone"><rect width="412" height="915" rx="23"/></clipPath></defs>
${
  txt(40, 64, 'SUM PATROL', 45, gold, 'start') +
  txt(418, 62, 'Asteroid approach', 32, ice, 'start') +
  txt(width - 40, 60, 'PHONE   /   412 × 915', 20, soft, 'end') +
  line('M40 91H1316', steel, 2) +
  line('M1348 91H' + (width - 40), steel, 2)
}
${frames
  .map(([key, title, t, phase], i) => {
    const color = phase === 'miss' ? hot : phase ? gold : mint
    return group(
      40 + 432 * i,
      0,
      1,
      txt(0, 128, key, 19, color, 'start') +
        txt(0, 163, title, 26, ice, 'start') +
        box(-1, 184, 414, 917, ink, 24, steel, 2) +
        '<g transform="translate(0 185)" clip-path="url(#phone)">' +
        flight(t, phase) +
        '</g>',
    )
  })
  .join('')}
</svg></html>`
