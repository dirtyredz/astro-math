package com.dirtyredz.astromath.players

import java.util.UUID

enum class Picture(val title: String) {
    SUN("Sun"), MOON("Moon"), SHIP("Ship"), ROCK("Rock"), BOLT("Bolt"), ORBIT("Orbit")
}

data class Player(
    val nickname: String,
    val picture: Picture,
    val cadet: Cadet = Cadet(),
    val id: String = UUID.randomUUID().toString(),
) {
    val identity get() = "$nickname · ${picture.title}"
}
