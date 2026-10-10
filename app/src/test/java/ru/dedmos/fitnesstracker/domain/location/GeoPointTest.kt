package ru.dedmos.fitnesstracker.domain.location

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class GeoPointTest {

    private val moscow = GeoPoint(latitude = 55.7558, longitude = 37.6173)
    private val spb = GeoPoint(latitude = 59.9343, longitude = 30.3351)

    @Test
    fun `distance to itself is zero`() {
        assertEquals(0.0, moscow.distanceTo(moscow), 0.0001)
    }

    @Test
    fun `distance between moscow and spb is about 635 km`() {
        val distanceKm = moscow.distanceTo(spb) / 1000
        assertTrue("было $distanceKm", distanceKm in 630.0..640.0)
    }

    @Test
    fun `distance is symmetric`() {
        assertEquals(moscow.distanceTo(spb), spb.distanceTo(moscow), 0.0001)
    }

    @Test
    fun `one degree of latitude is about 111 km`() {
        val from = GeoPoint(0.0, 0.0)
        val to = GeoPoint(1.0, 0.0)
        val distanceKm = from.distanceTo(to) / 1000
        assertTrue("было $distanceKm", distanceKm in 110.0..112.0)
    }
}
