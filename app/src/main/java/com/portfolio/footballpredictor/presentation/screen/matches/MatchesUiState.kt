package com.portfolio.footballpredictor.presentation.screen.matches

import com.portfolio.footballpredictor.domain.model.DayItem
import com.portfolio.footballpredictor.domain.model.FakeMatchData
import com.portfolio.footballpredictor.domain.model.Match
import com.portfolio.footballpredictor.domain.model.MatchFilter

/**
 * State UI untuk layar Matches (daftar jadwal dan prediksi harian).
 */
data class MatchesUiState(
    val selectedDateIso: String = FakeMatchData.DEFAULT_SELECTED_DATE_ISO,
    val days: List<DayItem> = FakeMatchData.weekDays,
    val selectedFilter: MatchFilter = MatchFilter.ALL,
    val featuredMatch: Match? = null,
    val filteredMatches: List<Match> = emptyList()
)
