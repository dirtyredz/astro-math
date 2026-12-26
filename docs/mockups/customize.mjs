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

const skin = 'var(--skin)',
  hair = 'var(--hair)'
const styles = [
  '',
  path('M-34 0Q-37 -37 0 -37T34 0L26 -14Q0 -24 -26 -14Z', hair),
  path('M-34 6Q-48 -41 -4 -38L21 -45L16 -36L36 -40L29 -30Q41 -22 32 6L23 -13Q-4 -6 -14 -17Z', hair),
  repeat(9, (i) => dot(-30 + i * 7.5, -14 - 14 * Math.sin((i * Math.PI) / 8), 11, hair)),
  dot(-32, -27, 18, hair) +
    dot(32, -27, 18, hair) +
    path('M-34 0Q-38 -39 0 -39T34 0Q10 -7 0 -22Q-10 -7 -34 0', hair) +
    line('M-36 -13l9 -6M36 -13l-9 -6', gold, 4),
  path('M-34 18L-43 23Q-48 -40 0 -40T43 23L34 18L27 -10H8L5 -19L3 -10H-26Z', hair),
]
const eye = box(-4, -6, 8, 12, ink, 4)
const arc = line('M-6 2Q0 -7 6 2', ink, 3.5)
const pair = (a, b = a) => group(-15, 3, 1, a) + group(15, 3, 1, b)
const expressions = [
  pair(eye),
  pair(eye, arc),
  pair(arc),
  pair(line('M-5 -5L2 0L-5 5', ink, 3.5), line('M5 -5L-2 0L5 5', ink, 3.5)),
  pair(line('M-6 0h12', ink, 4)),
  pair(path('M0 7C-14 -2 -5 -10 0 -5C5 -10 14 -2 0 7', hot, ink, 1.5)),
]
const head =
  dot(-32, 7, 7, skin, ink, 2) +
  dot(32, 7, 7, skin, ink, 2) +
  box(-34, -34, 68, 69, skin, 29, ink, 2)
const rows = [
  ['Hair style', 'style', styles, 4],
  [
    'Hair colour',
    'hair',
    ['#18142b', '#532e28', '#91421e', '#ea7235', '#ffd55d', '#f4f8ff', '#af63ff', '#ff518f'],
    1,
  ],
  [
    'Skin tone',
    'skin',
    ['#ffe2cf', '#f9c59d', '#e9a470', '#cc8050', '#a85c38', '#85462e', '#613321', '#402326'],
    4,
  ],
  ['Eye style', 'eyes', expressions, 0],
  ['Grade', 'grade', ['K', '1', '2', '3', '4', '5'], 1],
]
const vars = rows
  .filter((row) => row[2][0].startsWith('#'))
  .map(([, key, items, i]) => '--' + key + ':' + items[i])
  .join(';')
function helmet(interactive = false) {
  const layers = (key, items) => {
    const selected = rows.find((row) => row[1] === key)[3]
    if (!interactive) return items[selected]
    return items
      .map(
        (art, i) =>
          `<g data-part="${key}" data-index="${i}" visibility="${selected === i ? 'visible' : 'hidden'}">${art}</g>`,
      )
      .join('')
  }
  return (
    box(-64, -6, 128, 34, '#4c66bc', 9, ink, 4) +
    dot(0, 0, 57, 'url(#shell)', ink, 4) +
    path('M-16 -55L-11 -43H11L16 -55Z', hot) +
    box(-49, -40, 98, 83, ink, 37, '#487dca', 3) +
    '<g clip-path="url(#visor)">' +
    head +
    layers('style', styles) +
    '</g>' +
    layers('eyes', expressions) +
    path('M-9 18H9Q0 33 -9 18', hot, ink, 2) +
    line('M-6 19h12', ice, 2) +
    box(-14, 45, 28, 6, '#3578c7', 3)
  )
}
export const cadetDefs =
  '<defs><clipPath id="visor">' +
  box(-47, -38, 94, 79, ice, 35) +
  '</clipPath><g id="helmet" style="' +
  vars +
  '">' +
  helmet() +
  '</g><g id="cadet">' +
  use('helmet', 0, 0, 0.54) +
  '</g></defs>'
function options([label, key, items, selected], y, large = false) {
  const columns = large && items.length === 8 ? 4 : items.length
  const step = 360 / columns
  return (
    txt(26, y - (large ? 36 : 31), label, 16, ice, 'start') +
    items
      .map((value, i) => {
        const icon =
          key === 'style'
            ? group(0, 2, 0.43, head + value)
            : key === 'eyes'
              ? box(-22, -15, 44, 30, gold, 14) + group(0, -2, 0.78, value)
              : key === 'grade'
                ? txt(0, 7, value, 20)
                : dot(0, 0, 15, value, soft, 1.3)
        return group(
          26 + step * ((i % columns) + 0.5),
          y + Math.floor(i / columns) * 60,
          1,
          `<g data-choice="${key}" data-index="${i}" data-value="${value.startsWith('#') ? value : i}" role="button" tabindex="0" aria-label="${label} ${key === 'grade' ? value : i + 1}" aria-pressed="${selected === i}">` +
            box(
              -step / 2 + 3,
              large ? -28 : -20,
              step - 6,
              large ? 56 : 40,
              '#223677',
              12,
              '#5366ac',
              1.5,
            ) +
            icon +
            group(
              step / 2 - 6,
              -16,
              1,
              dot(0, 0, 8, mint, ink, 1.5) + line('M-3 0l2 3 5 -6', ink, 2),
            ) +
            '</g>',
        )
      })
      .join('')
  )
}
export function customize(h, pilot = '') {
  const wall = h < 800
  const large = pilot && !wall
  return preview(
    txt(206, pilot ? 44 : wall ? 87 : 52, pilot || 'CUSTOMIZE', 32, gold) +
      group(
        206,
        large ? 134 : wall ? 191 : 194,
        large ? 1.22 : wall ? 1.29 : 1.8,
        dot(0, 0, 65, '#111b53', mint, 2) + helmet(true),
      ) +
      use('star', 84, 168, 1) +
      use('star', 313, 131, 0.72) +
      box(
        12,
        large ? 218 : wall ? 290 : 332,
        388,
        large ? 602 : wall ? 365 : 485,
        '#0a1234ed',
        22,
        '#465797',
        2,
      ) +
      rows
        .map((row, i) =>
          large
            ? options(row, [288, 380, 532, 684, 776][i], true)
            : options(row, wall ? 344 + i * 71 : 400 + i * 95),
        )
        .join('') +
      box(46, h - 72, 320, 54, 'url(#brass)', 17, ice, 3) +
      txt(206, h - 37, 'SAVE CADET', 22, ink),
  )
}
function preview(body) {
  return (
    `<g id="setup" style="${vars}"><style>
 [data-choice]{cursor:pointer}
 [aria-pressed=false]>g:last-child{display:none}
 [aria-pressed=true]>rect:first-child{stroke:#52ffeb;stroke-width:3;fill:#165279}
 </style>` +
    body +
    '</g>' +
    `<script>
 const setup=document.getElementById('setup')
 function choose(button){
 const {choice,index,value}=button.dataset
 for(const option of setup.querySelectorAll('[data-choice="'+choice+'"]'))
 option.setAttribute('aria-pressed',option===button)
 for(const part of setup.querySelectorAll('[data-part="'+choice+'"]'))
 part.setAttribute('visibility',part.dataset.index===index?'visible':'hidden')
 if(value.startsWith('#'))setup.style.setProperty('--'+choice,value)
 }
 for(const button of setup.querySelectorAll('[data-choice]')){
 button.onclick=()=>choose(button)
 button.onkeydown=e=>{if(e.key==='Enter'||e.key===' '){e.preventDefault();choose(button)}}
 }
 </script>`
  )
}

export function appearance(large) {
  return preview(
    group(78, 0, 0.75, helmet(true)) +
      rows
        .filter(([, key]) => key !== 'grade')
        .map((row, i) =>
          options(row, (large ? [119, 211, 363, 515] : [103, 180, 257, 334])[i], large),
        )
        .join(''),
  )
}
