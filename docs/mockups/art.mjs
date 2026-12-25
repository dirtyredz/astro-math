export const ink = '#080e32',
  ice = '#f5ffff',
  mint = '#52ffeb',
  gold = '#ffdf54',
  hot = '#ff5064',
  soft = '#b9ceff'
export const repeat = (n, f) => Array.from({ length: n }, (_, i) => f(i)).join('')
export const group = (x, y, s, body, r = 0) =>
  `<g transform="translate(${x} ${y}) rotate(${r}) scale(${s})">${body}</g>`
export const use = (id, x, y, s = 1, r = 0) => group(x, y, s, `<use href="#${id}"/>`, r)
export const path = (d, c, stroke = 'none', w = 1) =>
  `<path d="${d}" fill="${c}" stroke="${stroke}" stroke-width="${w}"/>`
export const line = (d, c, w) => path(d, 'none', c, w)
export const box = (x, y, w, h, c, r = 0, b = 'none', sw = 1) =>
  `<rect x="${x}" y="${y}" width="${w}" height="${h}" rx="${r}" fill="${c}" stroke="${b}" stroke-width="${sw}"/>`
export const dot = (x, y, r, c, b = 'none', w = 1) =>
  `<circle cx="${x}" cy="${y}" r="${r}" fill="${c}" stroke="${b}" stroke-width="${w}"/>`
export const txt = (x, y, t, z = 18, c = ice, a = 'middle', extra = '') =>
  `<text x="${x}" y="${y}" font-size="${z}" fill="${c}" text-anchor="${a}" ${extra}>${t}</text>`
const pair = (f) => [-1, 1].map((k) => `<g transform="scale(${k} 1)">${f(k)}</g>`).join('')
const grad = (id, a, b) =>
  `<linearGradient id="${id}" x2="0" y2="1"><stop stop-color="${a}"/><stop offset="1" stop-color="${b}"/></linearGradient>`
const flare = (id, c) =>
  `<radialGradient id="${id}"><stop stop-color="${c}"/><stop offset="1" stop-color="${c}" stop-opacity="0"/></radialGradient>`
const star = path('M0 -10L2 -2L8 0L2 2L0 10L-2 2L-8 0L-2 -2Z', ice)
const cadet =
  box(-36, -7, 72, 26, '#5961d5', 8, ink, 3) +
  dot(0, 0, 31, 'url(#shell)', ink, 3) +
  path('M-9 -30L-7 -21H7L9 -30', hot) +
  box(-27, -19, 54, 40, ink, 18, '#4395c1', 2) +
  path('M-22 1Q-16 1 -9 -11Q0 -3 20 -6Q27 16 1 17Q-24 17 -22 1', '#ee9863') +
  pair(() => box(9, -3, 5, 10, ink, 3) + dot(11, -1, 1, ice) + line('M15 8h3', '#ee6352', 3)) +
  path('M-6 8H6Q1 18 -6 8', ink) +
  line('M-3 10h6', ice, 2) +
  line('M-18 -15l-6 7', mint, 3) +
  box(-8, 23, 16, 4, '#3676c1', 2)
const kettle =
  path('M15 -11Q44 -26 33 4L21 12M-15 -2L-37 -16L-31 2L-17 11', 'none', ink, 10) +
  line('M15 -11Q44 -26 33 4L21 12M-15 -2L-37 -16L-31 2L-17 11', gold, 5) +
  path('M-17 -15Q-38 24 0 22Q33 24 22 0L16 -4L17 -15Z', 'url(#brass)', ink, 3) +
  box(-17, -24, 32, 10, gold, 5, ink, 3) +
  dot(0, -27, 5, hot, ink, 2) +
  box(-21, -10, 38, 22, ink, 9) +
  box(-14, -6, 5, 12, mint, 3) +
  line('M10 -4L4 0L10 2', mint, 3) +
  line('M-6 5q3 4 6 0', mint, 2) +
  line('M-8 28h16M-4 33h8', mint, 3)
const ship =
  pair(
    () =>
      path('M11 9L52 -7L67 24L37 17L20 27Z', 'url(#aqua)', ink, 3) +
      path('M49 1L62 20L50 16Z', ice) +
      box(26, 3, 17, 31, 'url(#orange)', 6, ink, 3) +
      box(29, 24, 11, 6, mint, 2),
  ) +
  dot(0, -4, 35, 'url(#aqua)', ink, 3) +
  use('cadet', 0, -9, 0.86) +
  path('M-32 9L-10 18H10L32 9L22 32L0 42L-22 32Z', 'url(#shell)', ink, 3) +
  path('M-16 23L0 28L16 23L0 37Z', '#1573bc') +
  dot(0, 27, 5, mint, ink, 2)
const pirate =
  pair(() => box(19, -10, 14, 23, 'url(#brass)', 5, ink, 3) + line('M24 18h7', hot, 3)) +
  box(-24, -18, 48, 36, 'url(#orange)', 10, ink, 3) +
  path('M-15 -18L-24 -29L-4 -22L0 -18', gold, ink, 3) +
  box(-21, -11, 42, 21, ink, 7) +
  pair(() => path('M5 0L16 -6L13 4L5 5', gold)) +
  line('M-8 14h16', ink, 3)
const pod =
  pair(() => box(35, -19, 14, 38, 'url(#brass)', 5, ink, 3)) +
  box(-43, -39, 86, 78, 'url(#orange)', 17, ink, 4) +
  box(-36, -30, 72, 60, 'url(#glass)', 12, ink, 3) +
  pair(() => line('M14 -34h14', gold, 3) + line('M14 34h12', ink, 3)) +
  box(-9, 31, 18, 6, gold, 2)
export const defs = `<defs>${grad('sky', '#070b29', '#322083')}${grad('shell', ice, '#86bcff')}${grad('orange', '#ffb235', '#ff4737')}${grad('brass', '#fff99d', '#ff961a')}${grad('aqua', mint, '#0693d8')}${grad('glass', '#253475', '#0a1234')}${grad('rock', '#fc95ed', '#4832b4')}${flare('cloud', '#743cff')}${flare('glow', '#00ebff')}
<pattern id="crt" width="4" height="4" patternUnits="userSpaceOnUse">${box(0, 0, 4, 1, '#03053233')}</pattern>
<clipPath id="disc">${dot(0, 0, 90, ice)}</clipPath>
${Object.entries({ cadet, kettle, ship, pirate, pod, star })
  .map(([id, v]) => `<g id="${id}">${v}</g>`)
  .join('')}</defs>`
export function sky(h, lit = false) {
  let seed = 712
  const random = () => (seed = (seed * 16807) % 2147483647) / 2147483647
  const planet = group(
    365,
    202,
    1,
    `<ellipse rx="156" ry="23" fill="none" stroke="#8980ff" stroke-width="12"/>` +
      dot(0, 0, 90, 'url(#rock)', '#ffbbfb', 3) +
      `<g clip-path="url(#disc)">` +
      line('M-100 -48h200M-60 -28h95M50 -28h60M-120 40h240', '#fee0ff44', 9) +
      dot(27, 45, 100, '#21138a80') +
      `</g><path d="M-156 0a156 23 0 0 0 312 0" stroke="#f6afff" stroke-width="10" fill="none"/>`,
    -26,
  )
  return (
    box(0, 0, 412, h, 'url(#sky)') +
    dot(376, 270, 262, 'url(#cloud)') +
    dot(20, h - 225, 233, 'url(#glow)') +
    repeat(144, (i) => {
      const x = random() * 412,
        y = random() * h
      return i % 12
        ? dot(x, y, random() * 1.18 + 0.26, i % 3 ? soft : mint)
        : use('star', x, y, 0.25 + random() * 0.67)
    }) +
    repeat(12, (i) =>
      group(
        random() * 412,
        random() * h,
        1,
        path('M0 0L-2 95L2 95Z', i % 2 ? '#e0d5ff50' : '#73fffe55'),
        48,
      ),
    ) +
    planet +
    dot(38, 303, 24, 'url(#rock)') +
    dot(45, 310, 19, '#36268d') +
    group(
      0,
      h - 122,
      1,
      repeat(14, (i) => {
        const height = 28 + random() * 94
        return group(
          i * 31,
          -height,
          1,
          box(-6, 0, 34, 265, ink, 5, '#5457bb', 2) +
            line('M2 0v-22', '#7780db', 2) +
            dot(2, -22, 3, lit ? gold : hot) +
            repeat(5, (j) => box(0, j * 13 + 11, 20, 5, lit ? (j % 2 ? gold : mint) : '#313f83', 2)),
        )
      }) +
        box(0, 31, 412, 110, ink) +
        line('M0 28h412', lit ? mint : '#505acd', 6),
    )
  )
}
export function burst(x, y, size, color = gold) {
  return group(
    x,
    y,
    size,
    repeat(21, (i) =>
      group(0, 0, 1, path(`M-3 -37L0 -${55 + ((i * 37) % 65)}L4 -39Z`, i % 2 ? color : ice), i * 17),
    ) + repeat(9, (i) => group(0, 0, 1, box(7, -78, 6, 11, color, 1), i * 40)),
  )
}
export function jet(x, y, s = 1, r = 0) {
  return group(
    x,
    y,
    s,
    pair(() => path('M28 30L35 104L42 30Z', mint) + path('M31 30L35 78L39 30Z', ice)) +
      path('M-17 32L0 137L17 32Z', '#20e6fe88') +
      path('M-10 32L0 99L10 32Z', mint) +
      use('ship', 0, 0),
    r,
  )
}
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
