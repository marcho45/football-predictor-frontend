package com.portfolio.footballpredictor.presentation.screen.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.portfolio.footballpredictor.domain.model.FakeMatchData
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * ViewModel untuk memuat detail pertandingan statis dan mengelola tab Prediction/Form.
 */
class MatchDetailViewModel(
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val matchId: Int = savedStateHandle.get<Int>("matchId") ?: 1

    private val _uiState = MutableStateFlow(
        MatchDetailUiState(
            match = FakeMatchData.getMatchById(matchId),
            selectedTab = DetailTab.PREDICTION
        )
    )

    /** State reaktif layar detail pertandingan. */
    val uiState: StateFlow<MatchDetailUiState> = _uiState.asStateFlow()

    /** Mengganti tab aktif antara Prediction dan Form. */
    fun onSelectTab(tab: DetailTab) {
        _uiState.update { current -> current.copy(selectedTab = tab) }
    }
}
