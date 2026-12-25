import { box, dot, gold, group, ice, ink, line, mint, path, repeat, txt, use } from './art.mjs'

export const grips = ['Twin handles', 'Center yoke', 'Compact grips']
const shell = 'url(#shell)'
const glass = 'url(#glass)'
const steel = '#535da9'
const outline = (d, fill) => path(d, fill, ink, 4)

function glove() {
  // The thumb passes behind the barrel. The knuckles overlap its near face.
  const thumb =
    outline('M12 30L31 21Q40 18 42 10C45 1 60 3 60 15Q60 31 45 38Q34 44 17 46Z', shell) +
    line('M42 25q5 1 7 5', '#477cca', 3)
  const barrel =
    box(-63, -16, 126, 32, glass, 9, ink, 4) +
    line('M-58 -9H58', steel, 4) +
    [-55, 46].map((x) => box(x, -18, 9, 36, 'url(#aqua)', 4, ink, 3)).join('')
  const sleeve =
    outline('M-36 32L17 46L3 159H-104Z', shell) +
    outline('M-60 78L-49 56L19 75L15 97Z', '#3c70ce') +
    outline('M-53 56L-41 28L24 46L18 78Z', 'url(#aqua)') +
    dot(-35, 52, 7, gold, ink, 3)
  const hand =
    outline(
      'M-38 32Q-43 19 -39 -5Q-36 -23 -22 -16Q-14 -32 -2 -22Q9 -35 19 -21Q35 -29 39 -12L38 6Q37 14 33 17Q35 30 22 43L13 55Q-19 53 -43 39Z',
      shell,
    ) +
    line('M-22 -16Q-26 -8 -24 6M-2 -22Q-6 -13 -5 3M19 -21Q15 -14 16 3', ink, 3.5) +
    line('M33 17Q29 12 22 11', ink, 3) +
    line('M-29 22l21 6M-31 30l13 4', '#477cca', 4) +
    line('M-34 -6l4 -2M-18 -11l7 -2M2 -14l7 -1M23 -12h8', ice, 4) +
    line('M-35 5l5 -1M-18 2l7 -1M2 0h7M23 1l8 1', '#80afea', 2.5)
  return sleeve + thumb + barrel + hand
}

const layouts = [
  { x: 87, y: 112, scale: 1, angle: 12 },
  { x: 106, y: 112, scale: 0.94, angle: -6 },
  { x: 72, y: 130, scale: 0.72, angle: 8 },
]

export function controls(index) {
  const { x, y, scale, angle } = layouts[index]
  const mount = [
    outline('M112 104L168 128L151 197H115L136 142L103 131Z', steel),
    outline('M127 95H206V124H127Z', steel) + line('M147 103H185', mint, 4),
    outline('M0 111H82V146H0Z', steel) + line('M0 120H40', mint, 4),
  ][index]
  const side = mount + group(x, y, scale, glove(), angle)
  const hub =
    (index === 1 ? box(184, 117, 44, 85, shell, 8, ink, 5) : '') +
    group(206, index === 1 ? 117 : 142, 1,
      dot(0, 0, 34, glass, ink, 5) +
      dot(0, 0, 23, ink, mint, 3) +
      use('star', 0, 0, 1.6))
  return side + '<g transform="translate(412 0) scale(-1 1)">' + side + '</g>' + hub
}

export function comparison() {
  return (
    box(0, 0, 412, 915, 'url(#sky)') +
    txt(206, 32, 'SUM PATROL   /   COCKPIT', 14, mint) +
    txt(206, 75, 'PILOT GRIPS', 36, gold) +
    repeat(3, (i) => {
      const { scale, angle } = layouts[i]
      return group(
        0,
        100 + i * 270,
        1,
        box(14, 0, 384, 250, '#111c50', 22, steel, 2) +
          dot(43, 29, 16, gold) +
          txt(43, 36, i + 1, 20, ink) +
          txt(71, 36, grips[i], 21, ice, 'start') +
          `<svg x="20" y="52" width="372" height="190" style="width:372px;height:190px;overflow:hidden" viewBox="-93 -35 186 95">${group(0, 0, scale, glove(), angle)}</svg>`,
      )
    })
  )
}
