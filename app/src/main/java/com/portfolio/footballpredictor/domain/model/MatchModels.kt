package com.portfolio.footballpredictor.domain.model

/** Status pertandingan sesuai kontrak data backend. */
enum class MatchStatus {
    SCHEDULED,
    FINISHED
}

/** Opsi filter daftar pertandingan pada layar Matches. */
enum class MatchFilter {
    ALL,
    UPCOMING,
    FINISHED
}

/** Lokasi pertandingan untuk catatan performa lima laga terakhir. */
enum class MatchVenue {
    HOME,
    AWAY
}

/** Hasil pertandingan pada catatan performa tim. */
enum class MatchResult {
    W,
    D,
    L
}

/** Informasi dasar klub sepak bola untuk tampilan dan identifikasi tim. */
data class TeamInfo(
    val id: Int,
    val name: String,
    val shortName: String
)

/** Statistik performa tim yang selaras dengan kontrak backend untuk input predictor. */
data class TeamMatchStats(
    val teamId: String,
    val avgGoalsScored: Double,
    val avgGoalsConceded: Double,
    val winStreak: Int
)

/** Skor akhir pertandingan untuk laga yang sudah selesai. */
data class MatchScore(
    val home: Int,
    val away: Int
)

/** Satu item riwayat pertandingan terakhir untuk tab Form. */
data class RecentMatchItem(
    val opponentShort: String,
    val opponentName: String,
    val goalsFor: Int,
    val goalsAgainst: Int,
    val venue: MatchVenue,
    val result: MatchResult
)

/** Ringkasan hasil prediksi pertandingan (peluang, skor, dan kekuatan tim). */
data class MatchPredictionInfo(
    val homeWinPct: Int,
    val drawPct: Int,
    val awayWinPct: Int,
    val mostLikelyScore: String,
    val alternativeScores: List<String>,
    val attackStrength: Int,
    val defenseStrength: Int
)

/** Model domain satu pertandingan beserta statistik tim, prediksi, dan performa lima laga terakhir. */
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
    val homeStats: TeamMatchStats,
    val awayStats: TeamMatchStats,
    val prediction: MatchPredictionInfo,
    val homeLast5: List<RecentMatchItem> = emptyList(),
    val awayLast5: List<RecentMatchItem> = emptyList(),
    val isMatchOfTheDay: Boolean = false
) {
    val favoriteTeamShortName: String
        get() = if (prediction.homeWinPct >= prediction.awayWinPct) {
            home.shortName
        } else {
            away.shortName
        }

    val favoriteWinPct: Int
        get() = maxOf(prediction.homeWinPct, prediction.awayWinPct)
}

/** Representasi satu sel tanggal pada strip kalender mingguan. */
data class DayItem(
    val dayLabel: String,
    val dateNumber: String,
    val isoDate: String,
    val hasMatches: Boolean
)
