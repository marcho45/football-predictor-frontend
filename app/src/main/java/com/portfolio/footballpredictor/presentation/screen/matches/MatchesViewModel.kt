package com.portfolio.footballpredictor.presentation.screen.matches

import androidx.lifecycle.ViewModel
import com.portfolio.footballpredictor.data.local.PoissonMatchPredictor
import com.portfolio.footballpredictor.domain.model.FakeMatchData
import com.portfolio.footballpredictor.domain.model.Match
import com.portfolio.footballpredictor.domain.model.MatchFilter
import com.portfolio.footballpredictor.domain.model.MatchStatus
import com.portfolio.footballpredictor.domain.predictor.MatchPredictor
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/** ViewModel untuk mengelola filter pertandingan, tanggal aktif, dan prediksi Poisson pada layar Matches. */
class MatchesViewModel(
    private val matchPredictor: MatchPredictor
) : ViewModel() {

    constructor() : this(PoissonMatchPredictor())

    private val _uiState = MutableStateFlow(
        buildUiState(
            selectedDateIso = FakeMatchData.DEFAULT_SELECTED_DATE_ISO,
            selectedFilter = MatchFilter.ALL
        )
    )

    val uiState: StateFlow<MatchesUiState> = _uiState.asStateFlow()

    /** Mengubah filter status pertandingan (All / Upcoming / Finished). */
    fun onSelectFilter(filter: MatchFilter) {
        _uiState.update { current ->
            buildUiState(
                selectedDateIso = current.selectedDateIso,
                selectedFilter = filter
            )
        }
    }

    /** Mengubah tanggal aktif pada strip kalender mingguan. */
    fun onSelectDay(isoDate: String) {
        _uiState.update { current ->
            buildUiState(
                selectedDateIso = isoDate,
                selectedFilter = current.selectedFilter
            )
        }
    }

    private fun buildUiState(
        selectedDateIso: String,
        selectedFilter: MatchFilter
    ): MatchesUiState {
        val dayMatches = FakeMatchData.getMatchesForDate(selectedDateIso).map { match ->
            match.copy(prediction = matchPredictor.predict(match.homeStats, match.awayStats))
        }
        val featured = dayMatches.firstOrNull { it.isMatchOfTheDay }
        val filtered = filterMatches(dayMatches, selectedFilter)
        return MatchesUiState(
            selectedDateIso = selectedDateIso,
            days = FakeMatchData.weekDays,
            selectedFilter = selectedFilter,
            featuredMatch = featured,
            filteredMatches = filtered
        )
    }

    private fun filterMatches(matches: List<Match>, filter: MatchFilter): List<Match> =
        when (filter) {
            MatchFilter.ALL -> matches
            MatchFilter.UPCOMING -> matches.filter { it.status == MatchStatus.SCHEDULED }
            MatchFilter.FINISHED -> matches.filter { it.status == MatchStatus.FINISHED }
        }
}
