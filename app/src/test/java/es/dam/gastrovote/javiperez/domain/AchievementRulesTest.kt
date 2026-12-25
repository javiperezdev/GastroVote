package es.dam.gastrovote.javiperez.domain

import junit.framework.TestCase.assertEquals
import org.junit.Test

class AchievementRulesTest {
    @Test
    fun no_achievements_initially() {
        assertEquals(emptyList<Int>(), unlockedAchievementIds(0, 0, 8))
    }

    @Test
    fun first_review_unlocks_first_bite() {
        assertEquals(listOf(1), unlockedAchievementIds(1, 0, 8))
    }

    @Test
    fun three_bars_and_three_favourites() {
        assertEquals(listOf(1, 2, 3), unlockedAchievementIds(3, 3, 8))
    }

    @Test
    fun all_bars_unlocks_route() {
        assertEquals(listOf(1, 2, 4), unlockedAchievementIds(8, 0, 8))
    }

    @Test
    fun zero_total_bars_does_not_unlock_route() {
        assertEquals(emptyList<Int>(), unlockedAchievementIds(0, 0, 0))
    }
}
