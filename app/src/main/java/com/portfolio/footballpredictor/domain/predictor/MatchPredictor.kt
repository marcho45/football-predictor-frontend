package com.portfolio.footballpredictor.domain.predictor

import com.portfolio.footballpredictor.domain.model.MatchPredictionInfo
import com.portfolio.footballpredictor.domain.model.TeamMatchStats

/** Kontrak mesin prediksi hasil pertandingan berbasis statistik kedua tim. */
interface MatchPredictor {
    /** Menghitung probabilitas menang/seri/kalah, skor paling mungkin, dan kekuatan tim. */
    fun predict(homeStats: TeamMatchStats, awayStats: TeamMatchStats): MatchPredictionInfo
}
