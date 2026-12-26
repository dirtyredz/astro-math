import { flightSheets, flightScreen, flightPreview } from './flight.mjs'
import { comparison, grips } from './hands.mjs'
import { cockpit } from './bridge.mjs'
import { spawn } from 'node:child_process'
import { once } from 'node:events'
import {
  copyFileSync,
  mkdirSync,
  existsSync,
  mkdtempSync,
  readFileSync,
  rmSync,
  writeFileSync,
} from 'node:fs'
import { resolve } from 'node:path'
import { fileURLToPath, pathToFileURL } from 'node:url'
import { setTimeout as sleep } from 'node:timers/promises'
import { cadetDefs } from './customize.mjs'
import { names, sheet, tempoDef } from './sidekicks.mjs'
import { defs } from './art.mjs'
import { title, screen } from './screens.mjs'
import { pilotSheets, pilotScreen } from './players.mjs'
import { rankSheets, rankScreen } from './ranks.mjs'
import { stories, motionFrame, preview } from './motion.mjs'

process.chdir(fileURLToPath(new URL('.', import.meta.url)))
const handsOnly = process.argv.includes('--hands')
const playersOnly = process.argv.includes('--players')
const motionOnly = process.argv.includes('--motion')
const reviewOnly = process.argv.includes('--review')
const review = reviewOnly || (!handsOnly && !playersOnly && !motionOnly)
const legacyMotion = !reviewOnly && !handsOnly && !playersOnly
const sheets = [
  [
    'Sidekicks',
    'sidekicks All seven',
    ...names.map((name, i) => 'sidekick-' + (i + 1) + ' ' + (i + 1) + ' · ' + name),
  ],
  ['Player setup', 'customize Customize cadet and grade', 'shop Points shop'],
  ['Ship hub', 'hub Choose a station'],
  [
    'Sum Patrol · cockpit',
    'aim Aim',
    'bolt Fire',
    'hit Hit',
    'miss Wrong answer',
    'hazard Asteroid',
    'results Debrief',
  ],
  [
    'Coming soon · concept art',
    'catch Planet Catch',
    'moon Moon Hop',
    'repair Reactor Repair',
    'bonus Comet Rush',
  ],
  [
    'Start and players',
    'title Launch',
    'alt Alternate lockup',
    'switch Switch pilot',
    'new Add pilot',
    'edit Edit picture',
  ],
  ['Pause and scores', 'pause Controls', 'scores Device bests'],
  [
    'Family HQ',
    'tile Launch tile',
    'aim Standing play',
    'pause Restricted settings',
    'idle Idle warning',
    'exit Returned',
  ],
  ['Connected preview', 'family Private family', 'world Eligible phone'],
  [
    'Pilot grips',
    'hands Grip comparison',
    ...grips.map((name, i) => 'hand-' + (i + 1) + ' ' + (i + 1) + ' · ' + name),
  ],
  ['S2-P · Local pilots', ...pilotSheets],
  ...stories.map(([id, name, beats]) => [
    name,
    ...beats.map(
      ([key, label]) => `motion-${id}-${key} ${isNaN(Number(key)) ? '' : key + ' ms · '}${label}`,
    ),
  ]),
  ['Earned ranks · K–12', ...rankSheets],
  ['Cockpit · Forward flight', ...flightSheets],
]
const frames = new Map()
function frame(device, state) {
  const [mode, ...words] = state.split(' ')
  const id = device ? device + '-' + mode : mode
  const [w, h] =
    mode === 'hands'
      ? [824, 1830]
      : device === 'board'
        ? [1080, 1920]
        : device === 'compact'
          ? [360, 800]
          : [412, 915]
  const label = words.join(' ')
  const hand = mode === 'hands' || mode.startsWith('hand-')
  const pilot = mode.startsWith('s2-')
  const motion = mode.startsWith('motion-')
  if (
    (!reviewOnly || /^(flight|ranks)-/.test(mode)) &&
    !frames.has(id) &&
    (!handsOnly || hand) &&
    (!playersOnly || pilot) &&
    (!motionOnly || motion)
  ) {
    let content
    if (mode === 'hands') content = comparison()
    else if (hand) content = cockpit(h, mode)
    else if (pilot) content = pilotScreen((412 * h) / w, mode)
    else if (motion) content = motionFrame((412 * h) / w, mode)
    else if (mode.startsWith('ranks-')) content = rankScreen((412 * h) / w, mode)
    else if (mode.startsWith('flight-')) content = flightScreen((412 * h) / w, mode)
    else if (device) content = screen((412 * h) / w, mode)
    else content = sheet(mode === 'sidekicks' ? -1 : Number(mode.split('-')[1]) - 1)
    const source = `<!doctype html><meta charset="utf-8"><meta name="viewport" content="width=device-width,initial-scale=1"><title>${title} • ${label}</title>
<style>body{margin:0;background:#070b29}svg{display:block;margin:auto;width:min(100vw,${(100 * w) / h}vh);height:auto;font:900 16px 'Arial Black',Arial,sans-serif;stroke-linejoin:round;stroke-linecap:round}</style>
<svg xmlns="http://www.w3.org/2000/svg" width="${w}" height="${h}" viewBox="0 0 412 ${(412 * h) / w}" role="img" aria-label="${label}">${defs}${cadetDefs}${tempoDef}${content}</svg>`
    writeFileSync(id + '.html', source)
    frames.set(id, [w, h])
  }
  return `<figure><a href="${id}.html"><img loading="lazy" src="${id}.png" width="${w}" height="${h}" alt="${label}"></a><figcaption>${label} · <a href="${id}.png">PNG</a></figcaption></figure>`
}

const flightLink = '<a href="flight.html">▶ Play flight · Try Motion OFF</a>'
const gallery = sheets.map(([heading, ...states], i) => {
  const row = (name, device, items) =>
    `<h3>${name}</h3><div>${items.map((state) => frame(device, state)).join('')}</div>`
  const compact = states.filter((s) => /^s2-|^flight-long /.test(s))
  const story = stories.find(([, name]) => name === heading)
  const link =
    states[0] === flightSheets[0]
      ? flightLink
      : story
        ? `<a href="motion-${story[0]}.html">▶ Play animation · Try Motion OFF</a>`
        : ''
  return `<section id="s${i + 1}"><h2>${String(i + 1).padStart(2, 0)} &nbsp; ${heading}</h2>${link}
${
  heading === 'Pilot grips'
    ? row('Phone · 412 × 915 and enlarged details', '', states)
    : heading === 'Sidekicks'
      ? row('Phone · 412 × 915', '', states)
      : `${heading === 'Family HQ' ? '' : row('Phone · 412 × 915', 'phone', states)}
 ${row(
   'Wall · 1080 × 1920',
   'board',
   states.filter((s) => !s.startsWith('world')),
 )}${compact.length ? row('Compact · 360 × 800', 'compact', compact) : ''}`
}
</section>`
})
const header = `<!doctype html><html lang="en"><meta charset="utf-8"><meta name="viewport" content="width=device-width,initial-scale=1">
<title>${title} • Ship arcade review</title><style>
body{background:#080d25;color:#f1f6ff;max-width:1400px;margin:auto;padding:4vw;font:16px/1.5 'Segoe UI',sans-serif}
h1{font:italic 900 clamp(38px,8vw,96px) 'Arial Black',sans-serif;color:#ffdf54;margin:0}a,h3{color:#60ffe4}
section{border-top:1px solid #364378;margin-top:3em}div,nav{display:flex;flex-wrap:wrap;gap:20px}
figure{width:min(100%,256px);margin:0}img{display:block;width:100%;height:auto;border-radius:12px;margin-bottom:8px}
</style><header>SHIP ARCADE &nbsp; / &nbsp; REV 07 &nbsp; / &nbsp; PENDING APPROVAL<h1>${title}</h1>
${flightLink} · <a href="#s15">Cockpit</a> · <a href="#s14">Ranks</a></header>`
writeFileSync(
  'index.html',
  header +
    `<p>Earlier motion studies · <a href="motion-jump.html">Play between waves</a> · <a href="motion-idle.html">Tap Tempo</a> · <a href="#s11">Review S2-P · Local pilots</a></p>
<nav>${sheets.map(([t], i) => `<a href="#s${i + 1}">${i + 1}. ${t}</a>`).join('')}</nav>${gallery.join('')}</html>`,
)

if (legacyMotion) {
  for (const [id, name] of stories)
    writeFileSync('motion-' + id + '.html', preview(id, name, defs + cadetDefs + tempoDef))
}

if (review) writeFileSync('flight.html', flightPreview(defs))
if (legacyMotion && !motionOnly) {
  const { overview, width, height } = await import('./approach.mjs')
  writeFileSync('approach.html', overview)
  frames.set('approach', [width, height])
}

const browser = [
  'C:/Program Files/Google/Chrome/Application/chrome.exe',
  'C:/Program Files (x86)/Microsoft/Edge/Application/msedge.exe',
].find(existsSync)
if (!browser) throw Error('Install path for Chrome or Edge required')
const profile = mkdtempSync(resolve('.capture-'))
const child = spawn(
  browser,
  [
    '--headless',
    '--disable-crashpad-for-testing',
    '--disable-background-networking',
    '--disable-component-update',
    '--disable-features=OptimizationHints,OptimizationGuideModelDownloading,OptimizationTargetPrediction',
    '--disable-sync',
    '--no-first-run',
    '--no-default-browser-check',
    '--disable-gpu',
    '--remote-debugging-port=0',
    '--user-data-dir=' + profile,
    'about:blank',
  ],
  { windowsHide: true, stdio: 'ignore' },
)
const stopped = once(child, 'exit')
let ws
try {
  const portFile = resolve(profile, 'DevToolsActivePort')
  for (let i = 0; i < 200 && !existsSync(portFile); i++) await sleep(50)
  const port = readFileSync(portFile, 'utf8').split('\n')[0]
  const tabs = await (await fetch('http://127.0.0.1:' + port + '/json/list')).json()
  ws = new WebSocket(tabs.find((t) => t.type === 'page').webSocketDebuggerUrl)
  await once(ws, 'open')
  let seq = 0
  async function send(method, params = {}) {
    const id = ++seq
    ws.send(JSON.stringify({ id, method, params }))
    for (;;) {
      const [event] = await once(ws, 'message')
      const data = JSON.parse(event.data)
      if (data.id !== id) continue
      if (data.error) throw Error(data.error.message)
      return data.result
    }
  }
  for (const [id, [width, height]] of frames) {
    await send('Emulation.setDeviceMetricsOverride', {
      width,
      height,
      deviceScaleFactor: 1,
      mobile: false,
    })
    await send('Page.navigate', {
      url: pathToFileURL(resolve(id + '.html')).href,
    })
    const expression = `document.URL.endsWith('/${id}.html') && document.readyState==='complete' && Array.from(document.querySelectorAll('text')).filter(t=>{const b=t.getBoundingClientRect();return b.left<0||b.right>innerWidth||b.bottom>innerHeight||b.top<0}).map(t=>t.textContent)`
    let check
    for (let i = 0; i < 100 && !check; i++) {
      await sleep(15)
      check = (await send('Runtime.evaluate', { expression, returnByValue: true })).result.value
    }
    if (!check || check.length) throw Error(id + ' bounds ' + JSON.stringify(check))
    if (id.endsWith('-customize')) {
      const test = await send('Runtime.evaluate', {
        expression: `Array.from(document.querySelectorAll('[data-choice]')).every(button=>{
          const {choice,index,value}=button.dataset
          const selected=()=>document.querySelector('[data-choice="'+choice+'"][aria-pressed=true]')
          const previous=selected()
          button.dispatchEvent(new MouseEvent('click'))
          const updated=selected()===button && (choice==='grade' || (value.startsWith('#')
            ? document.getElementById('setup').style.getPropertyValue('--'+choice)===value
            : document.querySelector('[data-part="'+choice+'"][visibility=visible]').dataset.index===index))
          previous.dispatchEvent(new MouseEvent('click'))
          return updated
        })`,
      })
      if (!test.result.value) throw Error(id + ' preview selection')
    }
    const png = Buffer.from(
      (await send('Page.captureScreenshot', { format: 'png' })).data,
      'base64',
    )
    if (png.readUInt32BE(16) !== width || png.readUInt32BE(20) !== height)
      throw Error(id + ' dimensions')
    writeFileSync(id + '.png', png)
  }
  if (review) {
    const url = pathToFileURL(resolve('flight.html')).href
    await send('Page.navigate', { url })
    const expression = `document.URL === ${JSON.stringify(url)} && document.readyState === 'complete' && (async()=>{
      const time = document.getElementById('time')
      const motion = document.getElementById('motion')
      const visible = name => +document.querySelector('[data-flight="'+name+'"]').getAttribute('opacity')>0
      const seek = ms => { time.value=ms; time.dispatchEvent(new Event('input')) }
      if(motion.textContent==='Motion OFF')motion.click()
      const start=time.value
      await new Promise(resolve=>requestAnimationFrame(()=>requestAnimationFrame(resolve)))
      if(start===time.value)return 'clock'
      seek(850)
      if(!visible('incoming')||!visible('trails')||visible('ready'))return 'arrival'
      seek(1099)
      if(visible('ready'))return 'early timer'
      seek(1100)
      if(!visible('ready')||visible('trails')||visible('locked'))return 'settle'
      motion.click()
      seek(359)
      if(visible('ready')||visible('rush')||visible('incoming')||!visible('reward'))return 'hold'
      seek(360)
      return visible('incoming')&&visible('ready')&&!visible('trails')?'ok':'cut'
    })()`
    let result
    for (let i = 0; i < 100 && !result; i++) {
      await sleep(15)
      const check = await send('Runtime.evaluate', {
        expression,
        awaitPromise: true,
      })
      result = check.exceptionDetails?.exception?.description ?? check.result.value
    }
    if (result !== 'ok') throw Error('flight playback ' + result)
    if (reviewOnly) {
      const folder = resolve('../../.tmp/review-cockpit-ranks')
      mkdirSync(folder, { recursive: true })
      const index = header + gallery.slice(-2).reverse().join('') + '</html>'
      for (const [, file] of index.matchAll(/(?:href|src)="([^#"]+)"/g))
        copyFileSync(file, resolve(folder, file))
      writeFileSync(resolve(folder, 'index.html'), index)
    }
  }
  if (legacyMotion) {
    for (const [id] of stories) {
      const url = pathToFileURL(resolve('motion-' + id + '.html')).href
      await send('Page.navigate', { url })
      const expression = `document.URL === ${JSON.stringify(url)} && document.readyState === 'complete' && (async () => {
        const get = id => document.getElementById(id)
        const layer = id => document.querySelector('[data-layer="'+id+'"]')
        const visible = id => Number(layer(id).getAttribute('opacity')) > 0
        const home = '${id}' === 'idle'
        if (get('motion').textContent === 'Motion OFF') get('motion').click()
        const first = get('time').value
        await new Promise(resolve => requestAnimationFrame(() => requestAnimationFrame(resolve)))
        if (first === get('time').value) return 'clock'
        const seek = ms => {
          get('time').value = ms
          get('time').dispatchEvent(new Event('input'))
        }
        seek(home ? 2000 : 480)
        if (!visible(home ? 'blink' : 'warp')) return 'scrub'
        if (home) {
          get('tap').click()
          await new Promise(resolve => setTimeout(resolve, 100))
          if (!visible('hearts') || !visible('sparks') || visible('blink')) return 'reaction'
        } else {
          seek(800)
          if (!visible('prompt') || visible('wave')) return 'prompt'
          seek(1100)
          if (!visible('ready') || !visible('wave') || !visible('fourth')) return 'arrival'
        }
        get('motion').click()
        if (home) {
          const before = layer('buddy').getAttribute('transform')
          layer('buddy').dispatchEvent(new MouseEvent('click'))
          if (!visible('hearts') || visible('sparks') || before !== layer('buddy').getAttribute('transform')) return 'tap'
        } else {
          seek(0)
          if (visible('blast') || !visible('reward')) return 'off reward'
          seek(480)
          if (visible('warp') || !visible('wave') || !visible('fourth')) return 'off wave'
        }
        return 'ok'
      })()`
      let result
      for (let i = 0; i < 100 && !result; i++) {
        await sleep(15)
        const check = await send('Runtime.evaluate', {
          expression,
          awaitPromise: true,
        })
        result = check.exceptionDetails?.exception?.description ?? check.result.value
      }
      if (result !== 'ok') throw Error(id + ' playback ' + result)
    }
  }
  await send('Page.navigate', { url: 'about:blank' })
  console.log(frames.size + ' frames exported')
} finally {
  if (ws?.readyState === 1) ws.send(JSON.stringify({ id: 0, method: 'Browser.close' }))
  const timer = setTimeout(() => child.kill(), 15000)
  await stopped
  clearTimeout(timer)
  rmSync(profile, { recursive: true, maxRetries: 8, retryDelay: 250 })
}
