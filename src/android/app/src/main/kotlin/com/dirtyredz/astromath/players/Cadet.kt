package com.dirtyredz.astromath.players

data class Cadet(
    val grade: Int = 1,
    val style: Int = 0,
    val hair: Int = 0,
    val skin: Int = 1,
    val eyes: Int = 0,
) {
    val level get() = if (grade == 0) "Kindergarten" else "Grade $grade"
}

data class DeviceSettings(
    val muted: Boolean = false,
    val reduced: Boolean = false,
) {
    val motionOn get() = !reduced
    fun withMotion(on: Boolean) = copy(reduced = !on)
}
