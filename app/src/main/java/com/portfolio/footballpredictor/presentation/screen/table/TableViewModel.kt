package com.portfolio.footballpredictor.presentation.screen.table

import androidx.lifecycle.ViewModel
import com.portfolio.footballpredictor.domain.model.FakeStandingsData
import com.portfolio.footballpredictor.domain.model.StandingType
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/** ViewModel untuk mengelola tab Overall/Home/Away pada layar klasemen. */
class TableViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(TableUiState())
    val uiState: StateFlow<TableUiState> = _uiState.asStateFlow()

    /** Mengubah jenis klasemen (Overall / Home / Away) dan memuat ulang baris tabel. */
    fun onSelectType(type: StandingType) {
        _uiState.update {
            TableUiState(
                selectedType = type,
                table = FakeStandingsData.getStandings(type)
            )
        }
    }
}
