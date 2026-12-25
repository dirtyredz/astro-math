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
  soft,
  txt,
  use,
} from './art.mjs'
import { hub, cockpit } from './bridge.mjs'

const shell = 'url(#shell)',
  aqua = 'url(#aqua)',
  rose = 'url(#rock)',
  sun = 'url(#brass)',
  orange = 'url(#orange)'
const shape = (d, c) => path(d, c, ink, 2.6)
const mirror = (body) => body + '<g transform="scale(-1 1)">' + body + '</g>'
const eyes = (x, y, r = 6) =>
  mirror(dot(x, y, r, ink) + dot(x - 1, y - 2, r * 0.4, ice) + dot(x + 2, y + 2, r * 0.18, mint))
const grin = shape('M-6 0Q0 2 6 0Q5 9 0 9T-6 0', hot)
const cheeks = mirror(line('M19 8h5', '#ff829b', 4))
const spark = (x, y, s, c = ice) =>
  group(x, y, s, path('M0 -9Q1 -1 8 0Q1 1 0 9Q-1 1 -8 0Q-1 -1 0 -9', c))

function suit(fabric, trim, badge) {
  return (
    mirror(
      shape('M5 44L17 43L19 58L6 60Z', fabric) +
        shape('M4 56Q20 48 25 60Q29 68 5 66Z', trim) +
        line('M10 62h10', ice, 2) +
        shape('M11 29Q25 26 34 41L25 47L10 41Z', fabric) +
        shape('M26 40Q35 32 39 43Q42 53 30 52Q18 52 22 43Z', trim) +
        line('M26 42l3 2', ink, 2),
    ) +
    shape('M-13 19Q-26 44 -15 52Q0 58 15 52Q26 44 13 19Z', fabric) +
    box(-11, 32, 22, 18, trim, 8, ink, 2) +
    badge
  )
}

const concepts = [
  [
    'Zip',
    'A scarf for the solar wind',
    orange,
    mirror(
      shape('M10 -13Q22 -39 39 -40L32 -10Z', orange) + path('M22 -15L34 -32L29 -12Z', '#84325d'),
    ) +
      shape('M5 23Q34 5 48 14L40 19L45 27Q31 21 17 32Z', hot) +
      shape(
        'M-31 12Q-38 -23 -12 -27L-17 -35L1 -28L12 -35L10 -27Q38 -23 31 12Q0 40 -31 12',
        orange,
      ) +
      shape('M-31 -1Q-15 -7 0 8Q15 -7 31 -1L39 6L32 7L38 12Q0 40 -38 12L-32 7L-39 6Z', shell) +
      eyes(16, -4) +
      shape('M-5 6Q0 4 5 6L0 10Z', ink) +
      line('M-7 12Q-4 16 0 11Q4 16 7 12', ink, 2) +
      shape('M-22 21Q0 30 22 21L20 31Q0 40 -20 31Z', hot) +
      dot(0, 30, 6, gold, ink, 2) +
      spark(0, 30, 0.55),
  ],
  [
    'Ripple',
    'A kite from the star sea',
    aqua,
    line('M15 53C42 73 54 43 45 15', ink, 6) +
      line('M15 53C42 73 54 43 45 15', mint, 2) +
      spark(45, 15, 1, gold) +
      shape(
        'M0 -23C23 -24 34 -10 49 -32Q50 -3 29 11L7 27H-7L-29 11Q-50 -3 -49 -32C-34 -10 -23 -24 0 -23',
        aqua,
      ) +
      mirror(
        path('M26 -11Q34 -6 45 -21Q39 -6 30 -4Z', '#3071dc') +
          dot(29, 0, 2, mint) +
          dot(35, -5, 1.5, ice),
      ) +
      path('M-30 7Q0 -3 30 7Q0 47 -30 7', shell) +
      eyes(15, -2) +
      group(0, 6, 1, grin) +
      spark(0, -14, 0.8),
  ],
  [
    'Purl',
    'A pocketful of yarn',
    rose,
    mirror(shape('M7 -8C1 -50 29 -58 25 -31L21 -9Z', rose) + line('M15 -19L19 -35', '#ffd5f8', 5)) +
      shape('M-34 6C-34 -34 34 -34 34 6Q34 33 0 30Q-34 33 -34 6', rose) +
      mirror(
        line('M4 -14l4 3 4 -4M21 -6l4 3 2 -4', '#ffcffb', 2) +
          dot(16, 3, 6, ink) +
          dot(14, 1, 2, ice) +
          dot(18, 5, 1, mint),
      ) +
      dot(0, 13, 9, ice) +
      line('M-3 11h6l-3 3Z M0 14v3', ink, 2) +
      shape('M15 -24Q32 -38 32 -23T15 -20Q-1 -7 0 -22T15 -24', mint) +
      dot(15, -22, 5, gold, ink, 2),
  ],
  [
    'Fizz',
    'A bubble with its own moon',
    mint,
    group(
      0,
      0,
      1,
      '<ellipse rx="51" ry="12" fill="none" stroke="#ffafde" stroke-width="4"/>',
      -26,
    ) +
      dot(0, 0, 34, '#4147c9', ink, 3) +
      dot(0, 0, 31, 'url(#glow)', mint, 2) +
      line('M-24 -11Q-19 -23 -7 -25M3 -26l4 1', ice, 4) +
      eyes(14, -3, 7) +
      cheeks +
      group(0, 1, 1, grin) +
      group(0, 0, 1, line('M-51 0a51 12 0 0 0 102 0', '#ffafde', 4), -26) +
      dot(39, -12, 9, sun, ink, 2) +
      spark(-39, 18, 1.1) +
      spark(31, -31, 0.7),
  ],
  [
    'Bud',
    'A moon garden on the move',
    '#a0ed52',
    shape('M0 -6Q-36 -4 -40 -33Q-5 -39 0 -6', '#75cb40') +
      shape('M-1 -4Q-4 -41 34 -42Q37 -9 -1 -4', '#c5f757') +
      line('M-27 -26L0 -7L23 -33', '#378357', 3) +
      shape('M-29 0H29L24 27Q0 42 -24 27Z', orange) +
      box(-33, -9, 66, 13, '#ffac64', 5, ink, 3) +
      line('M-24 -3h12', ice, 3) +
      eyes(13, 14, 4.8) +
      group(0, 15, 0.8, grin) +
      repeat(5, (i) => group(-17, -21, 1, dot(0, -6, 5, '#ff87b8', ink, 1.5), 72 * i)) +
      dot(-17, -21, 5, gold),
  ],
  [
    'Prism',
    'A folded light beam',
    '#ff81ca',
    shape(
      'M-4 25L-42 41L-31 13L-46 -29L-15 -16L-6 -42L13 -18L41 -26L28 0L48 10L25 15L2 35Z',
      '#fa60a2',
    ) +
      path('M-46 -29L-7 9L-31 13Z M-6 -42L-15 -16L13 -18Z M-4 25L-42 41L-11 15Z', '#ffbac9') +
      shape('M-12 12L-15 -16L13 -18L28 0L25 15L2 35Z', sun) +
      path('M-12 12L25 15L2 35Z', '#ff8749') +
      path('M13 -18L41 -26L28 0Z', ice) +
      shape('M28 0L48 10L25 15Z', orange) +
      dot(14, -2, 6, ink) +
      dot(13, -4, 2, ice) +
      shape('M-10 22L-46 -29L-15 -16L3 6Z', rose) +
      path('M-46 -29L3 6L-15 -16Z', ice),
  ],
  [
    'Nimbus',
    'A very small thunderstorm',
    shell,

    shape(
      'M-26 22C-53 21 -51 -10 -30 -10Q-30 -29 -14 -25C-4 -49 28 -35 25 -14C52 -15 53 23 27 22Q15 32 3 21Q-15 34 -26 22',
      shell,
    ) +
      line('M-6 -22Q1 -32 10 -26', ice, 4) +
      mirror(line('M9 -1Q15 -13 21 -1', ink, 4) + spark(32, 32, 0.65, mint)) +
      cheeks +
      group(0, 2, 1.2, grin),
  ],
  [
    'Tempo',
    'A beat in zero gravity',
    hot,
    mirror(
      shape('M20 -1L39 -36L43 -14L29 7Z', hot) +
        box(29, -11, 14, 33, aqua, 6, ink, 3) +
        line('M36 -4v11', ice, 3),
    ) +
      shape('M-32 5Q-31 -32 0 -32Q31 -32 32 5V13L19 30H-19L-32 13Z', shell) +
      box(-28, -12, 56, 34, ink, 13) +
      mirror(line('M8 4l6 -6 6 6', mint, 4)) +
      line('M-4 12Q0 17 4 12', hot, 3) +
      line('M-8 -21h16', hot, 5),
  ],
]
const suits = [
  suit(orange, shell, spark(0, 41, 0.8, orange)),
  suit(aqua, shell, line('M-7 42q3 -6 7 0t7 0', '#2a6cda', 3)),
  suit(rose, '#ffc6ef', line('M-4 38l8 7m0 -7l-8 7', ink, 2)),
  suit('#5354db', mint, dot(0, 41, 5, sun, ink, 2)),
  suit('#65ba48', '#c5f757', path('M0 47Q-15 34 0 39Q15 34 0 47', '#257958')),
  suit(rose, sun, shape('M0 36L6 41L0 47L-6 41Z', hot)),
  suit(shell, aqua, shape('M-3 31L-9 43H-2L-5 51L10 38H3L7 31Z', sun)),
  suit(shell, aqua, box(-11, 32, 22, 18, ink, 8) + line('M-6 40v3M0 36v10M6 38v6', mint, 3)),
]
export function companion(i) {
  return group(0, -10, 0.86, suits[i] + concepts[i][3])
}
export const names = concepts.map(([name]) => name)
export const tempoDef =
  '<defs><g id="tempo">' + group(0, 0, 0.81, companion(names.indexOf('Tempo'))) + '</g></defs>'
export function sheet(index) {
  let body = box(0, 0, 412, 915, 'url(#sky)') + dot(206, 220, 270, 'url(#cloud)')
  const overview = index < 0
  body += txt(
    206,
    34,
    overview ? 'FLIGHT CREW   /   01 – 08' : 'FLIGHT CREW   /   0' + (index + 1),
    14,
    mint,
  )
  body += txt(206, 78, overview ? 'SIDEKICKS' : names[index], 38, gold)
  if (overview)
    return (
      body +
      repeat(8, (i) => {
        const [name, , color] = concepts[i]
        return group(
          110 + (i % 2) * 192,
          196 + Math.floor(i / 2) * 202,
          1,
          box(-89, -94, 178, 190, '#0c1644', 22, '#42559a', 2) +
            dot(0, -19, 72, 'url(#cloud)') +
            spark(-63, -58, 0.6, color) +
            spark(64, 19, 0.7) +
            group(0, -19, 1.39, companion(i)) +
            txt(0, 79, i + 1 + '  ' + name, 21, ice),
        )
      })
    )
  const [, caption, color] = concepts[index]
  const scene = (label, y, top, content) =>
    txt(22, y, label, 16, mint, 'start') +
    `<defs><g id="${label.replaceAll(' ', '')}">${content}</g></defs><svg x="0" y="${y + 12}" width="412" height="202" viewBox="0 ${top} 412 202" style="width:412px;height:202px;overflow:hidden"><use href="#${label.replaceAll(' ', '')}"/></svg>`
  return (
    body +
    `<defs><g id="friend">${group(0, 0, 0.81, companion(index))}</g></defs>` +
    dot(206, 244, 147, '#10194566', color, 2) +
    spark(59, 171, 1.6, color) +
    spark(359, 303, 1.4) +
    spark(339, 126, 0.8) +
    use('friend', 206, 244, 3.45) +
    txt(206, 426, caption, 17, soft) +
    scene('SHIP HUB', 454, 191, hub(915, 'friend')) +
    scene('COCKPIT', 694, 538, cockpit(915, 'aim', 'friend'))
  )
}
