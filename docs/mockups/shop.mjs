import { box, dot, gold, group, hot, ice, ink, line, mint, path, txt, use } from './art.mjs'
import { companion, names } from './sidekicks.mjs'

const glasses =
  [-16, 16]
    .map((x) => dot(x, 3, 14, '#52ffeb33', mint, 4) + line('M' + (x - 9) + ' 0l5 -6', ice, 2))
    .join('') + line('M-3 2h6M30 2l7 -3M-30 2l-7 -3', mint, 4)
const hoops = [-35, 35]
  .map((x) => dot(x, 16, 7, 'none', ink, 6) + dot(x, 16, 7, 'none', gold, 4) + dot(x, 9, 3, ice))
  .join('')
const cap =
  path('M-39 -43Q-37 -86 0 -86Q37 -86 39 -43Q0 -66 -39 -43', hot, ink, 3) +
  dot(0, -86, 5, gold, ink, 2) +
  line('M-17 -56Q-17 -76 0 -84Q17 -76 17 -56', '#b42054', 3) +
  use('star', 0, -69, 0.85) +
  path('M-40 -42Q0 -66 42 -45L57 -37Q44 -31 27 -40Q0 -52 -40 -42', 'url(#brass)', ink, 3)
const extras = [
  ['Glasses', 60, glasses],
  ['Piercings', 80, hoops],
  ['Helmet hat', 100, cap],
]
const lock =
  line('M-4 0v-4a4 4 0 0 1 8 0v4', gold, 2) + box(-6, -1, 12, 9, gold, 2) + dot(0, 3, 1.5, ink)
function cost(price, y) {
  return price
    ? group(-30, y - 5, 0.9, lock) + txt(9, y, price + ' pts', 13, gold)
    : txt(0, y, '✓ Owned', 14, mint)
}

const prices = {
  Tempo: 0,
  Ripple: 140,
  Purl: 160,
  Fizz: 180,
  Bud: 200,
  Prism: 220,
  Nimbus: 240,
}
export function shop(h) {
  const wall = h < 800
  const top = wall ? 90 : 78
  const row = wall ? 133 : 166
  const start = top + (wall ? 50 : 74)
  const extrasY = start + 2 * row + (wall ? 44 : 65)
  const height = h - extrasY - (wall ? 103 : 150)
  const balance = 320
  const choice = 'Ripple'
  return (
    txt(18, top, 'POINTS SHOP', 26, gold, 'start') +
    box(273, top - 29, 122, 38, ink, 19, gold, 2) +
    dot(294, top - 10, 13, 'url(#brass)', ink, 2) +
    use('star', 294, top - 10, 0.9) +
    txt(347, top - 4, balance + ' pts', 16) +
    txt(18, start - 13, 'Sidekicks', 19, ice, 'start') +
    Object.entries(prices)
      .map(([name, price], slot) => {
        const selected = name === choice
        return group(
          (slot < 4 ? 65 : 112) + (slot % 4) * 94,
          start + Math.floor(slot / 4) * row,
          1,
          box(
            -43,
            0,
            86,
            row - 9,
            selected ? '#154c72' : '#0c1644',
            16,
            selected ? mint : '#465797',
            selected ? 3 : 1.5,
          ) +
            dot(0, (row - 52) / 2, 42, 'url(#cloud)') +
            group(0, (row - 52) / 2, wall ? 0.75 : 0.87, companion(names.indexOf(name))) +
            txt(0, row - 38, name, 15) +
            cost(price, row - 18),
        )
      })
      .join('') +
    txt(18, extrasY - 13, 'Cadet extras', 19, ice, 'start') +
    extras
      .map(([label, price, art], i) =>
        group(
          82 + i * 124,
          extrasY,
          1,
          box(-58, 0, 116, height, '#0c1644', 16, '#465797', 1.5) +
            group(0, (height - 43) * 0.59, wall ? 0.76 : 0.82, use('helmet', 0, 0) + art) +
            txt(0, height - 29, label, 15) +
            cost(price, height - 9),
        ),
      )
      .join('') +
    (wall
      ? ''
      : txt(206, h - 106, balance - prices[choice] + ' points left after unlocking ' + choice, 16, mint)) +
    box(33, h - 80, 346, 59, 'url(#brass)', 19, ice, 3) +
    txt(206, h - 43, 'Unlock ' + choice + '  •  ' + prices[choice] + ' pts', 21, ink)
  )
}
