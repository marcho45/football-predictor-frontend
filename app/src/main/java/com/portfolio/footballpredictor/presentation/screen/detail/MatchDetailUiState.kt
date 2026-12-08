package com.portfolio.footballpredictor.presentation.screen.detail

import com.portfolio.footballpredictor.domain.model.Match

/**
 * Pilihan tab pada layar detail pertandingan.
 */
enum class DetailTab {
    PREDICTION,
    FORM
}

/**
 * State UI untuk layar detail prediksi pertandingan.
 */
data class MatchDetailUiState(
    val match: Match? = null,
    val selectedTab: DetailTab = DetailTab.PREDICTION
)
