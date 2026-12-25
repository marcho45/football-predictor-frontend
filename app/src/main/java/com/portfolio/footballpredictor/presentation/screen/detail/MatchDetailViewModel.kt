package com.portfolio.footballpredictor.presentation.screen.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.portfolio.footballpredictor.data.local.PoissonMatchPredictor
import com.portfolio.footballpredictor.domain.model.FakeMatchData
import com.portfolio.footballpredictor.domain.predictor.MatchPredictor
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/** ViewModel untuk memuat detail pertandingan, menghitung prediksi Poisson, dan mengelola tab Prediction/Form. */
class MatchDetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val matchPredictor: MatchPredictor
) : ViewModel() {

    constructor(savedStateHandle: SavedStateHandle) : this(
        savedStateHandle = savedStateHandle,
        matchPredictor = PoissonMatchPredictor()
    )

    private val matchId: Int = savedStateHandle.get<Int>("matchId") ?: 1

    private val _uiState = MutableStateFlow(
        MatchDetailUiState(
            match = FakeMatchData.getMatchById(matchId)?.let { match ->
                match.copy(prediction = matchPredictor.predict(match.homeStats, match.awayStats))
            },
            selectedTab = DetailTab.PREDICTION
        )
    )

    val uiState: StateFlow<MatchDetailUiState> = _uiState.asStateFlow()

    /** Mengganti tab aktif antara Prediction dan Form. */
    fun onSelectTab(tab: DetailTab) {
        _uiState.update { current -> current.copy(selectedTab = tab) }
    }
}
