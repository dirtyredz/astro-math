package com.dirtyredz.astromath.players

data class Cadet(
    val grade: Int = 1,
    val style: Int = 0,
    val hair: Int = 0,
    val eyes: Int = 0,
    val skin: Int = 1,
    val emoji: Boolean = false,
    val muted: Boolean = false,
    val reduced: Boolean = false,
) {
    val level get() = if (grade == 0) "Kindergarten" else "Grade $grade"
}
