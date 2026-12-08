package com.portfolio.footballpredictor.domain.model

/**
 * Status pertandingan sesuai kontrak data backend.
 */
enum class MatchStatus {
    SCHEDULED,
    FINISHED
}

/**
 * Opsi filter daftar pertandingan pada layar Matches.
 */
enum class MatchFilter {
    ALL,
    UPCOMING,
    FINISHED
}

/**
 * Informasi dasar klub sepak bola untuk kebutuhan tampilan dan identifikasi tim.
 */
data class TeamInfo(
    val id: Int,
    val name: String,
    val shortName: String
)

/**
 * Skor akhir pertandingan untuk laga yang sudah selesai.
 */
data class MatchScore(
    val home: Int,
    val away: Int
)

/**
 * Ringkasan hasil prediksi pertandingan (peluang, skor, dan kekuatan tim).
 */
data class MatchPredictionInfo(
    val homeWinPct: Int,
    val drawPct: Int,
    val awayWinPct: Int,
    val mostLikelyScore: String,
    val alternativeScores: List<String>,
    val attackStrength: Int,
    val defenseStrength: Int
)

/**
 * Model domain satu pertandingan beserta data prediksi lokalnya.
 */
data class Match(
    val id: Int,
    val matchweek: Int,
    val kickoff: String,
    val kickoffTimeLabel: String,
    val dateLabel: String,
    val status: MatchStatus,
    val home: TeamInfo,
    val away: TeamInfo,
    val score: MatchScore? = null,
    val prediction: MatchPredictionInfo,
    val isMatchOfTheDay: Boolean = false
) {
    /** Singkatan tim yang memiliki probabilitas menang lebih tinggi. */
    val favoriteTeamShortName: String
        get() = if (prediction.homeWinPct >= prediction.awayWinPct) {
            home.shortName
        } else {
            away.shortName
        }

    /** Nilai persentase peluang menang tim unggulan (dalam %). */
    val favoriteWinPct: Int
        get() = maxOf(prediction.homeWinPct, prediction.awayWinPct)
}

/**
 * Representasi satu sel tanggal pada strip kalender mingguan.
 */
data class DayItem(
    val dayLabel: String,
    val dateNumber: String,
    val isoDate: String,
    val hasMatches: Boolean
)
