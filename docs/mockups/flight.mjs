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
  burst,
} from './art.mjs'
import { button } from './screens.mjs'

export const flightSheets = [
  'flight-0 0 ms · Clear the field',
  'flight-540 540 ms · Pass the rings',
  'flight-850 850 ms · Distant targets',
  'flight-1000 1,000 ms · Fast approach',
  'flight-ready 1,100 ms · Settled, answers open',
  'flight-miss Wrong answer · Shot goes wide',
  'flight-hit Impact · One shield lost',
  'flight-long Two lines · Signed answers',
  'flight-off Motion OFF · Ready after the cut',
]
const mirror = (body) => body + '<g transform="translate(412 0) scale(-1 1)">' + body + '</g>'
const middle = (y, t, z, c) => txt(206, y, t, z, c)
const glow = 'url(#glow)'
const steel = '#526aa0'
const coral = '#ff876e'
const gradient = (name, a, b, c) =>
  `<linearGradient id="${name}" x2=".35" y2="1"><stop stop-color="${a}"/><stop offset=".56" stop-color="${b}"/><stop offset="1" stop-color="${c}"/></linearGradient>`
const colors =
  '<defs>' +
  gradient('metal', '#7187ba', '#263865', '#101831') +
  gradient('dusk', '#080e2d', '#392669', '#057e97') +
  gradient('sunset', '#fff4ad', '#ff8059', '#932777') +
  gradient('sea', '#afffff', '#1993c1', '#332478') +
  gradient('ore', '#ffdaac', '#a16989', '#513558') +
  '</defs>'

// The same transforms drive the exported frames and the local player.
function pose(ms, off, h) {
  const clamp = (n) => Math.max(0, Math.min(n, 1))
  const ready = ms >= (off ? 360 : 1100)
  const travel = off ? Number(ready) : clamp((ms - 100) / 870)
  const zoom = travel ** 2
  const progress = clamp((ms - 710) / 390)
  const scale = off ? Number(ready) : progress ** 2 * (3 - 2 * progress)
  const next = off ? ready : ms >= 710
  const focus = (h - 246) * 0.41
  const project = (s) => `translate(206 ${focus}) scale(${s}) translate(-206 ${-focus})`
  return {
    near: [1, project(1 + zoom * 3.8)],
    far: [travel, project(0.28 + 0.72 * zoom)],
    dust: [1, project(1 + zoom * 0.8)],
    rush: [off || ready ? 0 : Math.sin(Math.PI * clamp((ms - 100) / 1000)), project(0.36 + travel)],
    flash: [off ? 0 : 1 - clamp(ms / 370), project(1 + travel * 2)],
    reward: [Number(!next)],
    prompt: [Number(next)],
    incoming: [Number(scale > 0), project(scale)],
    trails: [off ? 0 : clamp((1100 - ms) / 100)],
    ready: [Number(ready)],
    locked: [Number(!ready)],
  }
}
function space(h, layer) {
  const f = (h - 246) * 0.41
  return (
    colors +
    box(0, 0, 412, h, 'url(#dusk)') +
    dot(280, f, 220, glow) +
    dot(0, f + 220, 245, 'url(#cloud)') +
    layer(
      'dust',
      repeat(172, (i) =>
        dot((i * 137.63) % 412, (i * i * 37.23) % h, (i % 7) * 0.18 + 0.35, i % 4 ? soft : ice),
      ) +
        repeat(13, (i) =>
          use('star', (i * 173) % 412, 80 + ((i * 231) % 480), 0.35 + (i % 3) * 0.22),
        ),
    ) +
    layer(
      'far',
      group(
        368,
        118,
        1,
        dot(0, 0, 138, glow) +
          dot(0, 0, 86, 'url(#sea)') +
          path('M-84 -18Q-22 49 84 14Q47 119 -43 74Q-83 49 -84 -18', '#22236099') +
          line('M-68 -45Q-48 -78 -8 -80', ice, 3) +
          dot(-73, 72, 14, 'url(#shell)') +
          dot(-90, 96, 5, 'url(#shell)'),
      ),
    ) +
    layer(
      'near',
      group(
        74,
        f - 79,
        1,
        dot(0, 0, 62, 'url(#sunset)') +
          path('M-58 21Q-26 9 56 26Q-9 23 -43 44Z', '#ffd181') +
          line('M-59 -19C-187 4 -94 40 47 19C129 7 119 -19 60 -19', '#ffd1a1', 7) +
          line('M-67 -22C-206 4 -88 46 49 23C142 7 124 -22 69 -22', ice, 1.4),
        -24,
      ),
    ) +
    layer(
      'rush',
      group(
        206,
        f,
        1,
        repeat(90, (i) =>
          group(
            0,
            0,
            1,
            line(
              `M0 ${45 + ((i * 53) % 230)}v${18 + (i % 8) * 11}`,
              i % 4 ? '#acfaff84' : ice,
              1 + (i % 3) * 0.6,
            ),
            i * 137.5,
          ),
        ),
      ),
    ) +
    mirror(
      path(`M0 0H105L37 41L9 121V${h - 318}L48 ${h - 218}H0Z`, 'url(#metal)', ink, 4) +
        line('M4 106L30 36L82 4', mint, 3) +
        line(`M4 ${h - 346}v36l22 53`, steel, 5),
    )
  )
}

export function deck(y, body) {
  return group(
    0,
    y,
    1,
    path('M-4 -43L91 0H321L416 -43V700H-4Z', 'url(#metal)', ink, 6) +
      mirror(
        line('M0 -33L86 8H206', soft, 2) +
          line('M0 -20L75 16', ink, 8) +
          line('M8 -16L47 3', mint, 3) +
          dot(15, 13, 5, steel, ink, 2),
      ) +
      line('M144 8H268', mint, 4) +
      body,
  )
}
export function bridge(h) {
  return space(h, (id, body) => (['far', 'dust'].includes(id) ? body : ''))
}
function asteroid(x, y, s, value, tilt) {
  return group(
    x,
    y,
    s,
    group(
      0,
      0,
      1,
      path('M-57 -8L-38 -42L-8 -56L28 -49L52 -23L57 14L32 45L-2 54L-39 40L-54 22Z', 'url(#ore)') +
        path('M-57 -8L-38 -42L-8 -56L28 -49L-6 -42L-33 -28L-49 9Z', '#ffdebb') +
        path('M-54 22L-21 32L16 32L46 9L52 -23L57 14L32 45L-2 54L-39 40Z', '#593456') +
        path('M-39 40L-21 32L-2 54ZM16 32L46 9L32 45Z', '#77446a') +
        path('M-47 -13L-23 -34L16 -38L42 -15L41 12L18 30L-21 29L-45 15Z', '#633754') +
        dot(-18, -38, 7, '#985770') +
        dot(26, -29, 5, '#884259') +
        dot(-31, 28, 5, '#ad6580') +
        dot(7, 40, 7, '#462945'),
      tilt,
    ) + txt(0, 12, value, String(value).length > 2 ? 31 : 39, ice, 'middle', 'font-family="Arial"'),
  )
}
function consolePanel(h, layer, long, hit, wrong, off, steps) {
  const shield = (i) =>
    group(
      169 + i * 37,
      189,
      1,
      path(
        'M0 -14L14 -9L12 5L0 16L-12 5L-14 -9Z',
        (hit && i === 2) || (steps && i > 0) ? ink : 'url(#aqua)',
        (hit && i === 2) || (steps && i > 0) ? coral : ice,
        2,
      ) + line('M0 -8V8', (hit && i === 2) || (steps && i > 0) ? coral : ice, 2),
    )
  return deck(
    h - 246,
    path('M23 40L45 24H367L389 40V107L372 125H40L23 107Z', '#061531', ink, 6) +
      line('M31 102V44L48 31H364L381 44V102', steel, 2) +
      mirror(line('M14 57V95', mint, 4)) +
      (long
        ? middle(68, 'f(x) = 9x − 9', 29, ice) + middle(106, 'Find f(−9)', 30, gold)
        : layer('reward', middle(93, '2 + 1 = 3', 42, gold)) +
          layer('prompt', middle(93, '2 + 2 = ?', 42, ice))) +
      box(13, 139, 386, 78, ink, 19, steel, 2) +
      mirror(
        line('M137 150L127 206', steel, 2) +
          repeat(5, (i) => line(`M${31 + i * 13} 229l-4 6`, ink, 4)),
      ) +
      txt(69, 163, 'SCORE', 13, soft) +
      txt(69, 197, '10', 30, gold) +
      middle(161, hit ? '−1 SHIELD' : 'SHIELDS', 13, hit ? coral : soft) +
      repeat(3, shield) +
      txt(339, 163, long ? 'LEVEL 40' : 'LEVEL 1', 13, soft) +
      txt(339, 193, long ? 'Star Marshal IV' : 'Cadet I', long ? 12 : 18, ice) +
      middle(
        236,
        steps ? 'CORRECTION' : off ? 'MOTION OFF' : wrong ? 'IMPACT ALERT' : 'SUM PATROL',
        12,
        soft,
      ),
  )
}
export function flightScreen(h, mode, live = false) {
  const key = mode.split('-')[1]
  const steps = key === 'steps',
    long = key === 'long' || steps,
    off = key === 'off'
  const hit = key === 'hit',
    wrong = hit || key === 'miss'
  const state = pose(Number(key) || (key === '0' ? 0 : 1100), off, h)
  function layer(id, body) {
    const [opacity, transform = ''] = state[id]
    return !live && !opacity
      ? ''
      : `<g data-flight="${id}" opacity="${opacity}" transform="${transform}">${body}</g>`
  }
  const field = h - 246,
    f = field * 0.41
  const points = [
    [83, field * 0.63],
    [206, field * 0.32],
    [329, field * 0.63],
  ]
  const answers = long ? ['−81', '−90', '−99'] : [3, 4, 5]
  const wave = points
    .map(([x, y], i) =>
      group(
        x,
        y,
        1,
        layer(
          'trails',
          group(
            0,
            0,
            1,
            path('M-30 0L0 -122L30 0Z', '#ffe3b98c') + line('M-14 0L0 -136', ice, 3),
            (Math.atan2(206 - x, y - f) * 180) / Math.PI,
          ),
        ) + asteroid(0, 0, 1, answers[i], i * 23 - 19),
      ),
    )
    .join('')
  return (
    space(h, layer) +
    box(78, 16, 256, 45, ink, 20, steel, 2) +
    (wrong || steps
      ? middle(45, steps ? 'LET’S SOLVE IT' : hit ? 'SHIELD HIT' : 'SHOT MISSED', 17, gold)
      : layer(
          'ready',
          middle(45, long ? '5 / 6     •     21.1 s' : '2 / 6     •     25 s', 18, mint),
        ) + layer('locked', middle(45, 'NEXT QUESTION', 16, soft))) +
    box(351, 16, 44, 45, ink, 14, steel, 2) +
    line('M368 31v15M378 31v15', ice, 5) +
    (steps
      ? correction(field)
      : layer('flash', points.map(([x, y]) => burst(x, y, 0.65)).join('')) +
        layer(
          'reward',
          txt(
            206,
            field * 0.56,
            '+10',
            40,
            gold,
            'middle',
            'stroke="#342050" stroke-width="5" paint-order="stroke"',
          ),
        ) +
        (hit
          ? group(
              147,
              field - 137,
              1,
              burst(0, 0, 1.65, coral) +
                asteroid(0, 0, 1.73, 3, -32) +
                line('M-119 86Q22 15 209 121', mint, 9) +
                line('M-119 86Q22 15 209 121', ice, 3),
            )
          : layer('incoming', wave)) +
        (key === 'miss'
          ? line(`M206 ${field}L102 115`, coral, 9) + line(`M206 ${field}L102 115`, ice, 3)
          : '')) +
    consolePanel(h, layer, long, hit, wrong, off, steps)
  )
}
function correction(field) {
  return group(
    0,
    (field - 350) / 2,
    1,
    box(24, 0, 364, 362, ink, 24, steel, 3) +
      middle(41, 'You chose −81', 20, coral) +
      middle(78, 'Replace x with −9.', 19, soft) +
      middle(118, '9 × (−9) − 9', 30) +
      middle(158, 'Multiply first.', 19, soft) +
      middle(197, '−81 − 9', 30) +
      line('M71 215H341', steel, 2) +
      middle(251, 'f(−9) = −90', 29, mint) +
      button(285, 'Continue  ›', 'go', 65, 282),
  )
}

function play() {
  const get = (id) => document.getElementById(id)
  const time = get('time'),
    run = get('run'),
    motion = get('motion')
  let off = matchMedia('(prefers-reduced-motion: reduce)').matches
  let running = true,
    last = performance.now(),
    ms = 0
  function render() {
    const state = pose(ms, off, 915)
    for (const el of document.querySelectorAll('[data-flight]')) {
      const [opacity, transform = ''] = state[el.dataset.flight]
      el.setAttribute('opacity', opacity)
      el.setAttribute('transform', transform)
    }
    motion.textContent = off ? 'Motion OFF' : 'Motion ON'
    run.textContent = running ? 'Pause' : 'Play'
    time.value = ms
    get('stamp').textContent = Math.floor(ms) + ' ms'
    get('status').textContent = state.ready[0]
      ? 'Answer now · 25 s starts at rest'
      : 'Answers locked · Timer paused'
  }
  function tick(now) {
    if (running) {
      ms = (ms + now - last) % 2600
      render()
    }
    last = now
    requestAnimationFrame(tick)
  }
  time.oninput = () => {
    running = false
    ms = Number(time.value)
    render()
  }
  run.onclick = () => {
    running = !running
    render()
  }
  motion.onclick = () => {
    off = !off
    ms = 0
    render()
  }
  render()
  requestAnimationFrame(tick)
}

export function flightPreview(defs) {
  return `<!doctype html><html lang="en"><meta charset="utf-8"><meta name="viewport" content="width=device-width,initial-scale=1">
<title>Math Hyperdrive · Flight test</title>
<style>
body{margin:0;background:#080d25;color:white;font:600 15px 'Segoe UI',sans-serif;display:grid;justify-items:center;align-content:center;min-height:100dvh}
svg{width:min(100vw,calc((100dvh - 140px)*.45));font:900 16px 'Arial Black',Arial,sans-serif;stroke-linejoin:round;stroke-linecap:round}
section{width:min(92vw,412px);text-align:center;padding:10px 0}label{display:flex;gap:10px}input{flex:1;accent-color:#52ffeb}
button{background:#52ffeb;color:#080d25;font:inherit;border:0;border-radius:10px;padding:9px 18px;cursor:pointer}
output{width:76px}p{color:#b9ceff;margin:10px}
</style><svg viewBox="0 0 412 915" aria-label="Flight between questions">${defs}${flightScreen(915, 'flight-0', true)}</svg>
<section><button id="run">Pause</button> <button id="motion">Motion ON</button><p id="status"></p>
<label><input aria-label="Time in milliseconds" type="range" id="time" min="0" max="2600"><output id="stamp"></output></label></section>
<script>${pose}
(${play})()</script></html>`
}
