package com.portfolio.footballpredictor.domain.model

/** Jenis tampilan tabel klasemen yang dipilih pengguna. */
enum class StandingType {
    OVERALL,
    HOME,
    AWAY
}

/** Zona klasemen yang diturunkan langsung di client berdasarkan posisi tim. */
enum class StandingZone {
    UCL,
    UEL,
    RELEGATION,
    NONE
}

/** Satu baris data klasemen tim pada layar Table. */
data class StandingRow(
    val position: Int,
    val teamId: String,
    val shortName: String,
    val name: String,
    val played: Int,
    val won: Int,
    val drawn: Int,
    val lost: Int,
    val goalDifference: Int,
    val points: Int,
    val nextOpponentShort: String
) {
    val zone: StandingZone
        get() = when (position) {
            in 1..4 -> StandingZone.UCL
            5 -> StandingZone.UEL
            in 18..20 -> StandingZone.RELEGATION
            else -> StandingZone.NONE
        }
}

/** Struktur tabel klasemen liga per pekan pertandingan. */
data class StandingsTable(
    val type: StandingType,
    val matchweek: Int,
    val rows: List<StandingRow>
)
