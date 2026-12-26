package com.dirtyredz.astromath.cockpit

import android.graphics.*
import androidx.compose.foundation.Canvas as ComposeCanvas
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.nativeCanvas
import androidx.core.graphics.PathParser
import kotlin.math.sin
import kotlin.random.Random

const val INK = -0xf7f1ce
const val ICE = -0xa0001
const val MINT = -0xad0015
const val GOLD = -0x20ac
const val HOT = -0xaf9c
const val STEEL = -0xaca257
const val SOFT = -0x463101
const val GLASS = -0xdacb8b
const val BLUE = -0xf96c28
const val ORANGE = -0xb8c9

@Composable
fun Illustration(modifier: Modifier, height: Float = 915f, width: Float = 412f,
                 draw: Art.() -> Unit) {
    val art = remember { Art() }
    ComposeCanvas(modifier) {
        val canvas = drawContext.canvas.nativeCanvas
        canvas.save()
        canvas.scale(size.width / width, size.height / height)
        art.render(canvas, draw)
        canvas.restore()
    }
}

class Art {
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        typeface = Typeface.create("sans-serif-black", Typeface.BOLD)
        textAlign = Paint.Align.CENTER
        strokeJoin = Paint.Join.ROUND
        strokeCap = Paint.Cap.ROUND
    }
    private val paths = mutableMapOf<String, Path>()
    private val gradients = mutableMapOf<List<Int>, Shader>()
    private var target: Canvas? = null
    val c get() = checkNotNull(target)

    fun render(canvas: Canvas, draw: Art.() -> Unit) {
        target = canvas
        draw()
        target = null
    }

    fun brush(color: Int, stroke: Float = 0f, shader: Shader? = null): Paint {
        paint.shader = shader
        paint.color = color
        paint.style = if (stroke > 0) Paint.Style.STROKE else Paint.Style.FILL
        paint.strokeWidth = stroke
        return paint
    }

    fun group(x: Float, y: Float, scale: Float = 1f, angle: Float = 0f, body: Art.() -> Unit) {
        c.save()
        c.translate(x, y)
        c.rotate(angle)
        c.scale(scale, scale)
        body()
        c.restore()
    }

    fun mirror(body: Art.() -> Unit) {
        body()
        c.save()
        c.translate(412f, 0f)
        c.scale(-1f, 1f)
        body()
        c.restore()
    }

    fun path(data: String, color: Int, stroke: Float = 0f, shader: Shader? = null) {
        val path = paths.getOrPut(data) { requireNotNull(PathParser.createPathFromPathData(data)) }
        c.drawPath(path, brush(color, stroke, shader))
    }

    fun dot(x: Float, y: Float, r: Float, color: Int, stroke: Float = 0f) =
        c.drawCircle(x, y, r, brush(color, stroke))

    fun glow(x: Float, y: Float, radius: Float, color: Int) = group(x, y, radius) {
        val shader = gradients.getOrPut(listOf(color)) {
            RadialGradient(0f, 0f, 1f, color, color and 0xffffff, Shader.TileMode.CLAMP)
        }
        c.drawCircle(0f, 0f, 1f, brush(ICE, shader = shader))
    }

    fun box(x: Float, y: Float, w: Float, h: Float, r: Float, color: Int,
            edge: Int = 0, line: Float = 3f, bottom: Int = color) {
        val shader = if (color == bottom) null else gradients.getOrPut(
            listOf(y.toInt(), h.toInt(), color, bottom)
        ) { LinearGradient(0f, y, 0f, y + h, color, bottom, Shader.TileMode.CLAMP) }
        c.drawRoundRect(x, y, x + w, y + h, r, r, brush(color, shader = shader))
        if (edge != 0) c.drawRoundRect(x, y, x + w, y + h, r, r, brush(edge, line))
    }

    fun label(text: String, x: Float, y: Float, size: Float, color: Int = ICE, max: Float = 400f,
              align: Paint.Align = Paint.Align.CENTER, outline: Boolean = false) {
        val p = brush(color)
        p.textSize = size
        if (p.measureText(text) > max) p.textSize *= max / p.measureText(text)
        p.textAlign = align
        val baseline = y - (p.ascent() + p.descent()) / 2
        if (outline) c.drawText(text, x, baseline, brush(INK, 4f))
        c.drawText(text, x, baseline, brush(color))
        p.textAlign = Paint.Align.CENTER
    }
}

private val stars = Random(712).run { List(144) { nextFloat() * 412 to nextFloat() * 915 } }

fun Art.sky(time: Long = 0) {
    box(0f, 0f, 412f, 915f, 0f, INK, bottom = 0xff322083.toInt())
    glow(376f, 270f, 262f, 0xff743cff.toInt())
    glow(20f, 690f, 233f, BLUE)
    stars.forEachIndexed { i, (x, y) ->
        val pos = (y + (time % 915000) * (1 + i % 4) / 1000f) % 915
        if (i % 12 == 0) group(x, pos, .55f) {
            path("M0 -10L2 -2L8 0L2 2L0 10L-2 2L-8 0L-2 -2Z", ICE)
        } else dot(x, pos, .6f + i % 4 * .21f, if (i % 3 == 0) MINT else SOFT)
    }
    group(365f + 9 * sin(time / 5000f), 202f, angle = -26f) {
        c.drawOval(-156f, -23f, 156f, 23f, brush(0xff8980ff.toInt(), 12f))
        box(-90f, -90f, 180f, 180f, 90f, 0xfffc95ed.toInt(), 0xffffbbfb.toInt(), 3f, 0xff4832b4.toInt())
        path("M-72 -48h144M-60 -28h95M-75 40h150", 0x44fee0ff, 9f)
        path("M-84 30Q-30 -68 74 -47Q112 16 54 71Q-34 124 -84 30", 0x7021138a)
        c.drawArc(-156f, -23f, 156f, 23f, 0f, 180f, false, brush(0xfff6afff.toInt(), 10f))
    }
    dot(38f, 303f, 24f, 0xffde86eb.toInt())
    dot(44f, 308f, 19f, 0xff36268d.toInt())
}

fun Art.canopy() = mirror {
    path("M0 0H166L104 55L39 99L16 173V603L65 673H0Z", GLASS)
    path("M166 0L104 55L39 99L16 173V603L65 673", INK, 6f)
    path("M0 128L26 86L91 43L117 0M6 547v48l36 59", STEEL, 7f)
    path("M9 132L31 91L98 46", MINT, 3f)
    dot(17f, 57f, 6f, INK)
}

fun Art.rock() {
    val hull = "M-56 -9L-30 -49L12 -56L47 -31L57 13L20 52L-24 47L-49 24Z"
    path(hull, 0xff8274bc.toInt())
    path(hull, INK, 5f)
    path("M-54 -9L-29 -47L11 -54L45 -30L5 -36L-28 -19L-46 21Z", 0xffdbc1ff.toInt())
    path("M-45 23L-15 28L20 11L45 -29L54 12L19 50L-23 45Z", 0xff413570.toInt())
    fun crater(x: Float, y: Float, r: Float) {
        dot(x, y + 3, r, 0xffc4a4ed.toInt())
        dot(x, y, r, 0xff48386f.toInt())
    }
    crater(-18f, -9f, 13f)
    crater(15f, -25f, 7f)
    crater(19f, 19f, 10f)
    crater(-22f, 24f, 5f)
}

fun Art.burst() {
    repeat(21) {
        group(0f, 0f, .6f + it * 37 % 65 / 100f, it * 17f) {
            path("M-4 -37L0 -100L4 -39Z", if (it % 2 == 0) GOLD else ICE)
            box(7f, -78f, 6f, 11f, 1f, GOLD)
        }
    }
}

private val tempoShell by lazy {
    LinearGradient(0f, -32f, 0f, 30f, ICE, 0xff86bcff.toInt(), Shader.TileMode.CLAMP)
}

enum class TempoFace { SMILE, BLINK, HEARTS }

fun Art.sidekickSlot(face: TempoFace = TempoFace.SMILE) {
    for (sign in listOf(-1f, 1f)) group(0f, 0f) {
        c.scale(sign, 1f)
        val fin = "M20 -1L39 -36L43 -14L29 7Z"
        path(fin, HOT)
        path(fin, INK, 2.6f)
        box(29f, -11f, 14f, 33f, 6f, MINT, INK, 3f, BLUE)
        path("M36 -4v11", ICE, 3f)
    }
    val shell = "M-32 5Q-31 -32 0 -32Q31 -32 32 5V13L19 30H-19L-32 13Z"
    path(shell, ICE, shader = tempoShell)
    path(shell, INK, 2.6f)
    box(-28f, -12f, 56f, 34f, 13f, INK)
    when (face) {
        TempoFace.SMILE -> path("M-20 4l6 -6 6 6M8 4l6 -6 6 6", MINT, 4f)
        TempoFace.BLINK -> path("M-20 2h12M8 2h12", MINT, 4f)
        TempoFace.HEARTS -> repeat(2) { i ->
            group(i * 26f - 13, 0f) {
                path("M0 8L-6 2C-12 -5 -4 -10 0 -5C4 -10 12 -5 6 2Z", HOT)
            }
        }
    }
    path("M-4 12Q0 17 4 12", HOT, 3f)
    path("M-8 -21h16", HOT, 5f)
    path("M-27 32h3M-16 37h7M9 37h7M24 32h3", MINT, 3f)
    path("M0 37v6", GOLD, 3f)
}

fun Art.button(y: Float, title: String, primary: Boolean = false) {
    box(46f, y, 320f, 58f, 18f, if (primary) 0xfffff99d.toInt() else GLASS,
        if (primary) ICE else STEEL, 3f, if (primary) 0xffff961a.toInt() else INK)
    label(title, 206f, y + 28, 23f, if (primary) INK else ICE, 288f)
}
