import {
  ink,
  ice,
  mint,
  gold,
  soft,
  repeat,
  group,
  use,
  line,
  box,
  dot,
  txt,
  sky,
  burst,
  jet,
} from './art.mjs'
import { flight, pixel } from './flight.mjs'
import { moon } from './moon.mjs'

export const title = 'Math Hyperdrive'
const mid = (y, t, s = 17, c = ice) => txt(206, y, t, s, c)
const slab = (x, y, w, h, fill, b) =>
  box(x, y + 5, w, h, ink, 15, ink, 3) +
  box(x, y, w, h, fill, 15, b, 2) +
  line(`M${x + 16} ${y + 4}h${w - 32}`, '#ffffff50', 3)
function button(y, t, style = '', x = 24, w = 364) {
  return (
    slab(
      x,
      y,
      w,
      57,
      style === 'go' ? 'url(#brass)' : style ? 'url(#aqua)' : 'url(#glass)',
      style ? ice : '#686ec8',
    ) + txt(x + w / 2, y + 36, t, style === 'go' ? 21 : 17, style ? ink : ice)
  )
}
const outline = 'stroke="#080e32" stroke-width="6" paint-order="stroke"'
const caption = (y, t) => txt(206, y, t, 14, mint, 'middle', outline)
const panel = (y, height) => box(22, y, 368, height, '#080e32f5', 20, '#656dcc', 2)
const stamp = (y, t, size = 32) => txt(206, y, t, size, ice, 'middle', outline)
const portraits = ['cadet', 'kettle', 'pirate', 'ship']
const avatar = (x, y, i, s = 1) =>
  dot(x, y, 28 * s, ink, mint, 2) + use(portraits[i], x, y, [0.72, 0.66, 0.65, 0.39][i] * s)
const logo = (y, alt) =>
  group(
    206,
    y,
    1,
    title
      .toUpperCase()
      .split(/ (?=\S+$)/)
      .map((word, i) => {
        const width = i === 0 ? 280 : 326
        return [9, 0]
          .map((d) =>
            txt(
              0,
              i * 69 + d,
              word,
              84,
              d ? ink : i === Number(alt) ? 'url(#shell)' : 'url(#brass)',
              'middle',
              `textLength="${width}" lengthAdjust="spacingAndGlyphs" stroke="${d ? '#5137c8' : ink}" stroke-width="${d ? 13 : 8}" paint-order="stroke" transform="skewX(-10)"`,
            ),
          )
          .join('')
      })
      .join(''),
    alt ? 0 : -7,
  )
const scan = (h) => box(0, 0, 412, h, 'url(#crt)')
function home(h, alt) {
  const y = h - 284,
    wall = h < 800
  return (
    caption(wall ? 85 : 76, '★   CADET   /   MISSION 01   ★') +
    logo(wall ? 177 : 197, alt) +
    group(
      206,
      y - (wall ? 102 : 169),
      wall ? 0.9 : 1.31,
      burst(0, 0, 1.45, mint) +
        jet(-7, 0, 1.44, alt ? -16 : 17) +
        use('kettle', 103, -36, 1.05, 14) +
        use('pirate', -110, -48, 0.84, -12),
    ) +
    scan(h) +
    txt(206, y - 20, 'Restore power to Nova Station!', 17, ice, 'middle', outline) +
    button(y, 'PLAY AS GUEST  ▶', 'go') +
    button(y + 75, 'Maya', '', 24, 177) +
    button(y + 75, 'Leo', '', 211, 177) +
    avatar(54, y + 104, 0, 0.77) +
    avatar(241, y + 104, 1, 0.77) +
    button(y + 148, 'Players', '', 24, 116) +
    button(y + 148, 'Missions', '', 148, 116) +
    button(y + 148, 'Scores', '', 272, 116)
  )
}
function players(y, mode) {
  if (mode === 'switch')
    return (
      stamp(y, 'Choose a pilot') +
      caption(y + 36, 'TAP A PILOT TO LAUNCH') +
      ['Maya', 'Leo', 'Nia']
        .map(
          (t, i) =>
            button(y + 80 + i * 80, t, i === 0 ? 'on' : '', 24, 253) +
            avatar(65, y + 109 + i * 80, i, 0.85) +
            button(y + 80 + i * 80, 'Edit', '', 287, 101),
        )
        .join('') +
      button(y + 345, '+  Add player', 'go') +
      button(y + 422, 'Back')
    )
  if (mode === 'edit')
    return (
      stamp(y, 'Edit pilot') +
      avatar(206, y + 100, 0, 1.95) +
      button(y + 181, 'Maya     ✎') +
      caption(y + 276, 'CHOOSE A PICTURE') +
      repeat(
        4,
        (i) => slab(39 + 86 * i, y + 298, 74, 74, i ? ink : mint, ice) + avatar(76 + 86 * i, y + 335, i),
      ) +
      button(y + 404, 'Save picture', 'go') +
      button(y + 479, 'Cancel')
    )
  return (
    stamp(y, 'New pilot') +
    panel(y + 27, 65) +
    avatar(62, y + 60, 3, 0.88) +
    txt(103, y + 69, 'Kai│', 25, ice, 'start') +
    button(y + 110, 'Cancel', '', 24, 125) +
    button(y + 110, 'Save &amp; play', 'go', 160, 228) +
    box(0, y + 192, 412, 399, ink, 16) +
    repeat(30, (i) =>
      button(
        y + 211 + 67 * Math.floor(i / 6),
        [...'ABCDEFGHIJKLMNOPQRSTUVWXYZ', '–', '⌫', 'Sp', '✓'][i],
        i === 29 ? 'on' : '',
        14 + 65 * (i % 6),
        58,
      ),
    )
  )
}
function missions(y) {
  return (
    stamp(y, 'Mission select') +
    caption(y + 35, 'MAYA    /    CADET') +
    button(y + 57, 'Grades 1–2  ▾', '', 24, 174) +
    button(y + 57, 'Addition  ▾', '', 209, 179) +
    panel(y + 140, 269) +
    repeat(3, (i) => {
      const row = y + 153 + i * 86
      return (
        avatar(67, row + 32, [3, 1, 2][i]) +
        txt(
          111,
          row + 29,
          ['01   First light', '02   Solar rush', '03   Salvage rig'][i],
          19,
          ice,
          'start',
        ) +
        txt(
          111,
          row + 51,
          ['✓  Complete    •    58 / 72', '12 pods    •    Ready', 'Boss locked    •    Get 9/12 in M02'][
            i
          ],
          13,
          i === 1 ? gold : soft,
          'start',
        ) +
        (i === 1 ? box(30, row - 4, 352, 77, 'none', gold, 2) : '')
      )
    }) +
    button(y + 433, 'Launch mission 02', 'go') +
    button(y + 506, 'Back')
  )
}
function settings(y, wall) {
  return (
    stamp(y, 'Paused') +
    caption(y + 34, 'M01    /    FIRST LIGHT') +
    ['Sound', 'Reduced motion', 'Bigger numbers', 'Dodge time']
      .map(
        (t, i) =>
          button(y + 60 + 72 * i, '') +
          txt(43, y + 95 + i * 72, t, 17, ice, 'start') +
          txt(363, y + 95 + i * 72, ['Muted', 'On', 'On', '2.4 sec'][i], 17, mint, 'end'),
      )
      .join('') +
    panel(y + 350, 62) +
    mid(y + 375, '!  Stripes mean danger.   ✓  Safe to fly.', 15) +
    mid(
      y + 396,
      wall ? 'Account settings locked on this board.' : 'Take your time with every sum.',
      14,
      soft,
    ) +
    button(y + 427, 'Resume  ▶', 'go') +
    button(y + 503, 'End run')
  )
}
function result(h, y) {
  return (
    burst(206, y + 30, 1.5) +
    jet(206, y + 16, 1.03, 12) +
    use('kettle', 287, y + 8, 0.91, 10) +
    stamp(y + 112, 'Mission complete!', 31) +
    panel(y + 139, 246) +
    caption(y + 170, 'M01    /    MAYA    /    PERSONAL BEST') +
    pixel(96, y + 191, 58, 10) +
    txt(264, y + 236, '/ 72', 27, soft, 'start') +
    mid(y + 284, '5 / 6 first answers correct    +50', 17) +
    mid(y + 317, '4 clean dodges    +8', 17, gold) +
    mid(y + 360, '✓  Saved on this device   •   Offline', 15, mint) +
    scan(h) +
    button(y + 405, 'Replay  ↻', 'go') +
    button(y + 481, 'Next mission', '', 24, 177) +
    button(y + 481, 'Scores', '', 211, 177)
  )
}
function standings(y, mode) {
  const world = mode === 'world',
    family = mode === 'family'
  return (
    stamp(y, world ? 'World' : family ? 'Family crew' : 'This device') +
    caption(y + 34, world ? 'RANKED    /    ACCEPTED RUNS' : 'MISSION 01    /    BEST RUNS') +
    panel(y + 59, 255) +
    repeat(3, (i) => {
      const row = y + 105 + i * 80
      return (
        txt(42, row + 6, '0' + (i + 1), 18, gold, 'start') +
        avatar(102, row, [1, 0, 2][i], 0.88) +
        txt(
          143,
          row + 6,
          (world ? ['Ion Fox', 'Star Kite', 'Moon Jet'] : ['Leo', 'Maya', 'Nia'])[i],
          20,
          ice,
          'start',
        ) +
        txt(357, row + 7, (world ? [144, 142, 140] : [72, 58, 46])[i], 23, mint, 'end')
      )
    }) +
    panel(y + 333, 109) +
    (world
      ? [
          'Signed in   •   Sharing on by choice',
          'Public alias, picture, rank &amp; score only',
          'No access under 13 or if age is unknown.',
        ]
      : family
        ? [
            'Private   •   Family members only',
            'Name, picture &amp; best shared with consent',
            'Under 13? A parent must approve first.',
          ]
        : ['Local scores only', 'Each pilot keeps a separate best.', 'Play offline anytime.']
    )
      .map((t, i) => mid(y + 361 + i * 30, t, 14, i ? ice : mint))
      .join('') +
    button(y + 473, world ? 'Leave World' : family ? 'Back to scores' : 'Back')
  )
}
function wallFlow(y, mode) {
  if (mode === 'tile' || mode === 'exit')
    return (
      stamp(y, 'Family HQ') +
      caption(y + 43, 'GAMES') +
      slab(77, y + 107, 258, 231, 'url(#glass)', mint) +
      jet(206, y + 185, 1.14, 10) +
      stamp(y + 310, title, Math.min(24, 240 / title.length)) +
      (mode === 'exit'
        ? panel(y + 379, 84) +
          mid(y + 413, 'Back home', 20) +
          mid(y + 441, 'Completed scores kept.', 16, mint)
        : '')
    )
  return (
    use('kettle', 206, y + 116, 2.11, -12) +
    panel(y + 220, 206) +
    stamp(y + 270, 'Still flying?') +
    mid(y + 319, 'Family HQ in 15 seconds', 21, gold) +
    mid(y + 363, 'Your unfinished run will end.', 16) +
    mid(y + 392, 'Completed scores stay saved.', 16) +
    button(y + 452, 'Keep playing', 'go')
  )
}
export function screen(h, mode) {
  const wall = h < 800,
    y = h - 591
  const body = () => {
    switch (mode) {
      case 'title':
      case 'alt':
        return home(h, mode === 'alt')
      case 'switch':
      case 'new':
      case 'edit':
        return players(y, mode)
      case 'missions':
        return missions(y)
      case 'pause':
        return settings(y, wall)
      case 'results':
        return result(h, y)
      case 'scores':
      case 'family':
      case 'world':
        return standings(y, mode)
      case 'tile':
      case 'idle':
      case 'exit':
        return wallFlow(y, mode)
      case 'restored':
        return (
          burst(206, y + 108, 2.1) +
          jet(206, y + 121, 1.5, 13) +
          stamp(y + 278, 'Power restored!') +
          panel(y + 313, 98) +
          caption(y + 350, 'MISSION 03   /   9 OF 9 RIVETS') +
          mid(y + 387, 'Nova Station shines again.') +
          button(y + 463, 'See results', 'go')
        )
      default:
        return ''
    }
  }
  const menu = body()
  const header =
    menu && !wall && !['title', 'alt', 'restored', 'results'].includes(mode)
      ? group(206, 155, 1, jet(-24, 0, 1.21, 14) + use('kettle', 81, -20, 1.02, 9))
      : ''
  return (
    (menu
      ? sky(h, ['results', 'restored'].includes(mode)) + header + menu
      : mode === 'moon'
        ? moon(h)
        : flight(h, mode)) +
    (wall && !['tile', 'exit'].includes(mode)
      ? box(15, 7, 231, 44, ink, 13, soft, 2) + txt(130, 35, '‹  Back to Family HQ', 16)
      : '')
  )
}
