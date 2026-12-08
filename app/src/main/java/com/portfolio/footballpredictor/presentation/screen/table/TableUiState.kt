package com.portfolio.footballpredictor.presentation.screen.table

import com.portfolio.footballpredictor.domain.model.FakeStandingsData
import com.portfolio.footballpredictor.domain.model.StandingType
import com.portfolio.footballpredictor.domain.model.StandingsTable

/** State UI untuk layar Table (klasemen 20 tim). */
data class TableUiState(
    val selectedType: StandingType = StandingType.OVERALL,
    val table: StandingsTable = FakeStandingsData.getStandings(StandingType.OVERALL)
)
