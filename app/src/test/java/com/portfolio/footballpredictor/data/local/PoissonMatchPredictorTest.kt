package com.portfolio.footballpredictor.data.local

import com.portfolio.footballpredictor.domain.model.FakeMatchData
import com.portfolio.footballpredictor.domain.model.TeamMatchStats
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class PoissonMatchPredictorTest {

    private val predictor = PoissonMatchPredictor()

    @Test
    fun `probabilities always sum to 100 across all fake matches`() {
        FakeMatchData.matches.forEach { match ->
            val result = predictor.predict(match.homeStats, match.awayStats)
            assertEquals(
                "Total probabilitas untuk ${match.home.shortName} vs ${match.away.shortName} harus 100",
                100,
                result.homeWinPct + result.drawPct + result.awayWinPct
            )
            assertTrue(result.homeWinPct in 0..100)
            assertTrue(result.drawPct in 0..100)
            assertTrue(result.awayWinPct in 0..100)
        }
    }

    @Test
    fun `stronger home attack and tighter defense produces higher home win probability`() {
        val strongHome = TeamMatchStats("ARS", avgGoalsScored = 2.4, avgGoalsConceded = 0.5, winStreak = 4)
        val weakAway = TeamMatchStats("CRY", avgGoalsScored = 0.7, avgGoalsConceded = 2.0, winStreak = 0)

        val result = predictor.predict(strongHome, weakAway)

        assertTrue(
            "homeWinPct (${result.homeWinPct}) harus lebih besar dari awayWinPct (${result.awayWinPct})",
            result.homeWinPct > result.awayWinPct
        )
    }

    @Test
    fun `most likely score and alternative scores are formatted validly and unique`() {
        val scoreRegex = Regex("^\\d+ - \\d+$")

        FakeMatchData.matches.forEach { match ->
            val result = predictor.predict(match.homeStats, match.awayStats)
            assertTrue(scoreRegex.matches(result.mostLikelyScore))
            assertEquals(2, result.alternativeScores.size)
            result.alternativeScores.forEach { alt ->
                assertTrue(scoreRegex.matches(alt))
            }

            val allScores = listOf(result.mostLikelyScore) + result.alternativeScores
            assertEquals("Skor utama dan alternatif tidak boleh duplikat", 3, allScores.distinct().size)
        }
    }

    @Test
    fun `attack and defense strengths stay within 0 to 100`() {
        val extremeHigh = TeamMatchStats("HIGH", avgGoalsScored = 5.0, avgGoalsConceded = 0.0, winStreak = 10)
        val extremeLow = TeamMatchStats("LOW", avgGoalsScored = 0.0, avgGoalsConceded = 5.0, winStreak = 0)

        val resultHigh = predictor.predict(extremeHigh, extremeLow)
        assertTrue(resultHigh.attackStrength in 0..100)
        assertTrue(resultHigh.defenseStrength in 0..100)

        val resultLow = predictor.predict(extremeLow, extremeHigh)
        assertTrue(resultLow.attackStrength in 0..100)
        assertTrue(resultLow.defenseStrength in 0..100)
    }

    @Test
    fun `zero stats edge case does not crash or produce invalid output`() {
        val zeroHome = TeamMatchStats("Z1", avgGoalsScored = 0.0, avgGoalsConceded = 0.0, winStreak = 0)
        val zeroAway = TeamMatchStats("Z2", avgGoalsScored = 0.0, avgGoalsConceded = 0.0, winStreak = 0)

        val result = predictor.predict(zeroHome, zeroAway)

        assertEquals(100, result.homeWinPct + result.drawPct + result.awayWinPct)
        assertEquals("0 - 0", result.mostLikelyScore)
        assertEquals(2, result.alternativeScores.size)
        assertEquals(0, result.attackStrength)
        assertEquals(100, result.defenseStrength)
    }

    @Test
    fun `matches and detail predictions are deterministic and identical`() {
        val firstMatch = FakeMatchData.matches.first()
        val firstRun = predictor.predict(firstMatch.homeStats, firstMatch.awayStats)
        val secondRun = predictor.predict(firstMatch.homeStats, firstMatch.awayStats)
        assertEquals(firstRun, secondRun)
    }
}
