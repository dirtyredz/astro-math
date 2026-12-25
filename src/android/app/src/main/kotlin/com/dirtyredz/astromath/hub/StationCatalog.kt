package com.dirtyredz.astromath.hub

enum class Station(val title: String, val playable: Boolean = false) {
    PATROL("Sum Patrol", true), CATCH("Planet Catch"), MOON("Moon Hop"),
    REPAIR("Reactor Repair"), RUSH("Comet Rush")
}
