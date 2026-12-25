package com.dirtyredz.astromath.players

data class Cadet(
    val grade: Int = 1,
    val style: Int = 0,
    val hair: Int = 0,
    val skin: Int = 1,
    val hearts: Boolean = false,
    val muted: Boolean = false,
    val music: Boolean = true,
    val reduced: Boolean = false,
) {
    val level get() = if (grade == 0) "Kindergarten" else "Grade $grade"
    val motionOn get() = !reduced
    fun withMotion(on: Boolean) = copy(reduced = !on)
}
