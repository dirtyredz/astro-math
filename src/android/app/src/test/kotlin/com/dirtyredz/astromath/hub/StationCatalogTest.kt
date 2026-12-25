package com.dirtyredz.astromath.hub

import org.junit.Assert.*
import org.junit.Test

class StationCatalogTest {
    @Test fun onlyPatrolLaunches() {
        assertEquals(5, Station.entries.size)
        assertEquals(listOf(Station.PATROL), Station.entries.filter { it.playable })
    }
}
