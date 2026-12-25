package com.portfolio.footballpredictor.data.local

import com.portfolio.footballpredictor.domain.model.MatchPredictionInfo
import com.portfolio.footballpredictor.domain.model.TeamMatchStats
import com.portfolio.footballpredictor.domain.predictor.MatchPredictor
import kotlin.math.exp
import kotlin.math.floor
import kotlin.math.pow
import kotlin.math.roundToInt

/**
 * Implementasi baseline prediksi pertandingan menggunakan distribusi Poisson bivariat sederhana.
 */
class PoissonMatchPredictor : MatchPredictor {

    override fun predict(
        homeStats: TeamMatchStats,
        awayStats: TeamMatchStats
    ): MatchPredictionInfo {
        val homeScored = sanitizeNonNegative(homeStats.avgGoalsScored)
        val homeConceded = sanitizeNonNegative(homeStats.avgGoalsConceded)
        val awayScored = sanitizeNonNegative(awayStats.avgGoalsScored)
        val awayConceded = sanitizeNonNegative(awayStats.avgGoalsConceded)

        val homeStreakBoost = 1.0 + (homeStats.winStreak.coerceIn(0, MAX_STREAK) * STREAK_STEP)
        val awayStreakBoost = 1.0 + (awayStats.winStreak.coerceIn(0, MAX_STREAK) * STREAK_STEP)

        val lambdaHome = ((homeScored / LEAGUE_AVG_GOALS) *
            (awayConceded / LEAGUE_AVG_GOALS) *
            LEAGUE_AVG_GOALS *
            HOME_ADVANTAGE *
            homeStreakBoost).coerceIn(MIN_LAMBDA, MAX_LAMBDA)

        val lambdaAway = ((awayScored / LEAGUE_AVG_GOALS) *
            (homeConceded / LEAGUE_AVG_GOALS) *
            LEAGUE_AVG_GOALS *
            awayStreakBoost).coerceIn(MIN_LAMBDA, MAX_LAMBDA)

        val homeProbs = DoubleArray(MAX_GOALS + 1) { goals -> poissonPmf(goals, lambdaHome) }
        val awayProbs = DoubleArray(MAX_GOALS + 1) { goals -> poissonPmf(goals, lambdaAway) }

        var homeWinRaw = 0.0
        var drawRaw = 0.0
        var awayWinRaw = 0.0
        val scoreCells = ArrayList<ScoreCell>((MAX_GOALS + 1) * (MAX_GOALS + 1))

        for (h in 0..MAX_GOALS) {
            for (a in 0..MAX_GOALS) {
                val p = homeProbs[h] * awayProbs[a]
                scoreCells.add(ScoreCell(homeGoals = h, awayGoals = a, probability = p))
                when {
                    h > a -> homeWinRaw += p
                    h == a -> drawRaw += p
                    else -> awayWinRaw += p
                }
            }
        }

        val totalProb = (homeWinRaw + drawRaw + awayWinRaw).takeIf { it > 0.0 } ?: 1.0
        val (homeWinPct, drawPct, awayWinPct) = normalizeToHundred(
            homeWinRaw / totalProb,
            drawRaw / totalProb,
            awayWinRaw / totalProb
        )

        val topScores = scoreCells.sortedWith(
            compareByDescending<ScoreCell> { it.probability }
                .thenBy { it.homeGoals + it.awayGoals }
                .thenByDescending { it.homeGoals }
        )

        val mostLikelyScore = "${topScores[0].homeGoals} - ${topScores[0].awayGoals}"
        val alternativeScores = listOf(
            "${topScores[1].homeGoals} - ${topScores[1].awayGoals}",
            "${topScores[2].homeGoals} - ${topScores[2].awayGoals}"
        )

        val attackStrength = ((homeScored / STRENGTH_GOAL_CAP) * 100.0)
            .roundToInt()
            .coerceIn(0, 100)
        val defenseStrength = ((1.0 - (homeConceded / STRENGTH_GOAL_CAP)) * 100.0)
            .roundToInt()
            .coerceIn(0, 100)

        return MatchPredictionInfo(
            homeWinPct = homeWinPct,
            drawPct = drawPct,
            awayWinPct = awayWinPct,
            mostLikelyScore = mostLikelyScore,
            alternativeScores = alternativeScores,
            attackStrength = attackStrength,
            defenseStrength = defenseStrength
        )
    }

    private fun sanitizeNonNegative(value: Double): Double =
        if (value.isFinite() && value > 0.0) value else 0.0

    private fun poissonPmf(k: Int, lambda: Double): Double {
        val fact = FACTORIALS[k]
        return exp(-lambda) * lambda.pow(k) / fact
    }

    /** Membagi 100 poin dengan metode largest remainder agar jumlah selalu tepat 100. */
    private fun normalizeToHundred(p0: Double, p1: Double, p2: Double): Triple<Int, Int, Int> {
        val raw = doubleArrayOf(p0 * 100.0, p1 * 100.0, p2 * 100.0)
        val floors = IntArray(3) { i -> floor(raw[i]).toInt() }
        var remainder = 100 - (floors[0] + floors[1] + floors[2])
        val order = (0..2).sortedByDescending { i -> raw[i] - floors[i] }
        var idx = 0
        while (remainder > 0 && idx < order.size) {
            floors[order[idx]] += 1
            remainder -= 1
            idx += 1
        }
        return Triple(floors[0], floors[1], floors[2])
    }

    private data class ScoreCell(
        val homeGoals: Int,
        val awayGoals: Int,
        val probability: Double
    )

    private companion object {
        const val LEAGUE_AVG_GOALS = 1.35
        const val HOME_ADVANTAGE = 1.12
        const val STREAK_STEP = 0.025
        const val MAX_STREAK = 5
        const val MAX_GOALS = 5
        const val MIN_LAMBDA = 0.15
        const val MAX_LAMBDA = 4.5
        const val STRENGTH_GOAL_CAP = 2.5
        val FACTORIALS = doubleArrayOf(1.0, 1.0, 2.0, 6.0, 24.0, 120.0)
    }
}
