import { asteroid, explosion, hud, instruments } from './approach.mjs'
import { box, dot, gold, group, hot, ice, ink, line, mint, path, repeat, txt, use } from './art.mjs'
import { rock } from './bridge.mjs'
import { hub, patrol } from './players.mjs'

export const stories = [
  ['jump', 'Sum Patrol · Between waves', [
    ['0', 'Burst'], ['220', 'Debris clears'], ['480', 'Jump'], ['800', 'Prompt slides in'],
    ['1100', 'Wave 4 ready'], ['off', 'Motion OFF · Hold for 360 ms'],
  ]],
  ['idle', 'Home · Tempo', [
    ['0', 'Hover'], ['1000', 'High point'], ['2000', 'Blink'], ['3000', 'Low point'],
    ['tap', 'Tap +180 ms · Heart eyes'], ['off', 'Motion OFF · Tap'],
  ]],
]

// The same poses drive the standalone player and the stills.
function pose(story, ms, off, tapAge) {
  const ramp = (start, end) => Math.min(1, Math.max(0, (ms - start) / (end - start)))
  const move = (x, y, angle = 0, scale = 1) =>
    `translate(${x} ${y}) rotate(${angle}) scale(${scale})`
  const layers = {}
  function layer(name, opacity, transform = '') {
    layers[name] = { opacity: Number(opacity), transform }
  }
  if (story === 'jump') {
    if (off) ms = ms < 360 ? 0 : 1100
    const clear = ramp(0, 400)
    const warp = ramp(180, 800)
    const power = Math.sin(Math.PI * warp)
    const slide = off ? Number(ms === 1100) : ramp(600, 880)
    const wave = ramp(880, 1100)
    layer('third', slide < 0.5)
    layer('fourth', slide >= 0.5)
    layer('reward', ms < 1100)
    layer('ready', ms >= 1100)
    const exit = Math.min(1, 2 * slide)
    const enter = Math.max(0, 2 * slide - 1)
    layer('answer', 1 - exit, move(0, -8 * exit))
    layer('prompt', 1 - (1 - enter) ** 2, move(0, 9 * (1 - enter)))
    layer('warp', off ? 0 : power, move(0, 0, 0, 0.45 + 1.2 * warp ** 2))
    layer('ring', off ? 0 : power, move(0, 0, 0, 0.1 + 2.8 * warp ** 2))
    layer('blast', off ? 0 : 1 - ramp(0, 210), move(0, 0, 10 * clear, 0.78 + clear))
    layer('shards', off ? 0 : 1 - ramp(140, 400), move(38 + 86 * clear, 0, 240 * clear))
    layer('wave', wave, move(0, -18 * (1 - wave), 0, 0.65 + wave * 0.35))
  } else {
    const phase = off ? 0 : (ms / 4000) * 2 * Math.PI
    const bob = Math.sin(phase)
    const tap = tapAge >= 0 && tapAge < 720
    const hop = off || !tap ? 0 : Math.sin(Math.PI * tapAge / 360) * (tapAge < 360 ? 1 : 0.22)
    layer('buddy', 1, move(3 * hop, -12 * bob - 23 * hop, 5 * bob - 20 * hop, 1 + hop * 0.08))
    layer('blink', !off && !tap && Math.abs(ms - 2000) < 80)
    layer('hearts', tap)
    layer('sparks', tap && !off ? Math.sin(Math.PI * tapAge / 720) : 0,
      tap ? move(0, -tapAge / 25, 0, 0.75 + tapAge / 1200) : '')
    layer('stone', 1, move(4 * bob, -5 * Math.sin(phase * 2), 7 * bob))
    layer('left', 0.74 + 0.26 * bob, move(0, 0, 0, 1 + 0.24 * bob))
    layer('right', 0.74 - 0.26 * bob, move(0, 0, 0, 1 - 0.24 * bob))
  }
  return layers
}

function jump(h, layer) {
  const y = h - 310
  const center = y * 0.56
  const rays = repeat(56, (i) => {
    const d = 34 + (i * 73) % 153
    return group(0, 0, 1, path(`M0 -${d}l-1.7 -${d * 0.84}h3.4Z`,
      [mint, ice, '#958aff', '#67bcff'][i % 4]), i * 137.5)
  })
  const field = [94, 206, 318].map((x, i) =>
    group(x, y * (i === 1 ? 0.72 : 0.49), 1,
      layer('blast', explosion(i)) +
      repeat(7, j => group(0, 0, 1,
        layer('shards', rock(0, 0, 0.12 + (j % 3) * 0.055, j * 47)), j * 51 + i * 20)))
  ).join('')
  const roll = layer('answer', txt(206, 59, '3 + 4 = 7', 31)) +
    layer('prompt', txt(206, 59, '5 + 3 = ?', 31))
  return patrol(h, {
    trails: group(206, center, 1,
      layer('warp', dot(0, 0, 136, 'url(#glow)') + rays) +
      layer('ring', dot(0, 0, 94, 'none', '#52ffeb88', 3) + dot(0, 0, 88, 'none', '#ffffff88', 1))),
    hud: layer('third', hud(true)) + layer('fourth', hud(true, '4 / 6')),
    field: field + group(206, center, 1, layer('wave',
      group(-87, -12, 1, asteroid(9, 0.54, -24)) +
      group(0, 43, 1, asteroid(6, 0.54, 10)) +
      group(87, -32, 1, asteroid(8, 0.54, 35)))),
    panel: instruments(true, false, roll),
    caption: '',
  }) + layer('reward', txt(206, h - 29, 'All clear!  +10', 19, ink)) +
    layer('ready', txt(206, h - 29, 'Tap a number to fire', 18, ink))
}

function idle(h, layer) {
  const eyes = box(-24, -7, 48, 16, ink, 5)
  const heart = path('M0 8L-6 2C-12 -5 -4 -10 0 -5C4 -10 12 -5 6 2Z', hot)
  const face = layer('blink', eyes + line('M-20 2h12M8 2h12', mint, 4)) +
    layer('hearts', eyes + group(-13, 0, 1, heart) + group(13, 0, 1, heart))
  const sparks = use('star', 8, -45, 1.1) + use('star', 36, -35, 1) +
    path('M-22 -38v-20l14 -4v7l-10 3v14a6 5 0 1 1 -4 -5Z', gold, ink, 1.5)
  return hub(h, 0, {
    rock: group(-108, -20, 1, layer('stone', rock(0, 0, 0.39, 17))),
    stars: group(-88, 43, 1.2, layer('left', use('star', 0, 0))) +
      group(85, -58, 0.9, layer('right', use('star', 0, 0))),
    tempo: group(121, 30, 0.92, layer('buddy',
      use('tempo', 0, 0, 1, 9) + group(0, 0, 0.81, face, 9) + layer('sparks', sparks) +
      box(-45, -45, 90, 90, 'transparent'))),
  })
}

export function motionFrame(h, mode) {
  const [, story, key] = mode.split('-')
  const layers = pose(story, Number(key) || 0, key === 'off',
    key === 'tap' || key === 'off' ? 180 : -1)
  function layer(name, body) {
    const { opacity, transform } = layers[name]
    return `<g data-layer="${name}" opacity="${opacity}" transform="${transform}">${body}</g>`
  }
  return (story === 'jump' ? jump : idle)(h, layer)
}
function play(story) {
  const get = id => document.getElementById(id)
  const home = story === 'idle'
  const duration = home ? 4000 : 1100
  const layers = [...document.querySelectorAll('[data-layer]')]
  const slider = get('time')
  slider.max = duration
  let off = matchMedia('(prefers-reduced-motion: reduce)').matches
  let running = !off || !home
  let elapsed = 0
  let tapped = -1000
  let previous = performance.now()

  function draw(now) {
    const ms = Math.min(duration, elapsed)
    const state = pose(story, ms, off, now - tapped)
    for (const node of layers) {
      const { opacity, transform } = state[node.dataset.layer]
      node.setAttribute('opacity', opacity)
      node.setAttribute('transform', transform)
    }
    slider.value = ms
    get('stamp').value = Math.round(ms) + ' ms'
    get('motion').textContent = off ? 'Motion OFF' : 'Motion ON'
    get('run').disabled = slider.disabled = off && home
    get('run').textContent = running ? 'Pause' : elapsed >= duration ? 'Replay' : 'Play'
  }
  function tick(now) {
    if (running) {
      elapsed += Math.max(0, now - previous)
      if (off && elapsed >= 360) {
        elapsed = duration
        running = false
      } else if (elapsed >= duration + (home ? 0 : 1450)) elapsed = 0
      draw(now)
    } else if (tapped > 0) draw(now)
    if (now - tapped >= 720) tapped = -1000
    previous = now
    requestAnimationFrame(tick)
  }
  get('run').onclick = () => {
    if (elapsed >= duration && !running) elapsed = 0
    running = !running
    draw(performance.now())
  }
  get('motion').onclick = () => {
    off = !off
    running = !off || !home
    elapsed = 0
    tapped = -1000
    draw(performance.now())
  }
  slider.oninput = () => {
    running = false
    elapsed = Number(slider.value)
    draw(performance.now())
  }
  if (home) {
    const react = () => {
      tapped = performance.now()
      draw(tapped)
    }
    document.querySelector('[data-layer="buddy"]').onclick = get('tap').onclick = react
  }
  draw(previous)
  requestAnimationFrame(tick)
}

export function preview(story, name, defs) {
  const home = story === 'idle'
  return `<!doctype html><html lang="en"><meta charset="utf-8"><meta name="viewport" content="width=device-width,initial-scale=1">
<title>Math Hyperdrive · ${name}</title>
<style>
body{margin:0;background:#080d25;color:white;font:600 15px 'Segoe UI',sans-serif;display:grid;justify-items:center;align-content:center;min-height:100dvh}
svg{display:block;width:min(100vw,calc((100dvh - 130px)*.45));font:900 16px 'Arial Black',Arial,sans-serif;stroke-linejoin:round;stroke-linecap:round}
section{width:min(94vw,412px);padding:10px 0}div{display:flex;align-items:center;justify-content:center;gap:8px}
input{flex:1;accent-color:#52ffeb}output{width:76px;text-align:right;font-variant-numeric:tabular-nums}
button{border:1px solid #52ffeb;background:#152455;color:white;font:inherit;padding:9px;border-radius:12px}
button,[data-layer=buddy]{cursor:pointer}button:hover{color:#52ffeb}#run{background:#52ffeb;color:#080d25;min-width:76px}button:disabled{opacity:.5;cursor:default}
p{margin:6px 0;text-align:center;color:#b9ceff;font-size:14px}
</style>
<svg viewBox="0 0 412 915" aria-label="${name}">${defs}${motionFrame(915, 'motion-' + story + '-0')}</svg>
<section><div><button id="run">Pause</button><button id="motion">Motion ON</button>${home ? '<button id="tap">Tap Tempo</button>' : ''}</div>
<p>${home ? '4 s loop · Tap Tempo to say hello' : 'Wave 4 gets all 25 s once the rocks settle'}</p>
<div><input id="time" type="range" min="0" aria-label="Time in milliseconds"><output id="stamp"></output></div></section>
<script>${pose}
(${play})('${story}')</script></html>`
}
