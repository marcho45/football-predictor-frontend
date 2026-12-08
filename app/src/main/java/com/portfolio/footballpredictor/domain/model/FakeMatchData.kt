package com.portfolio.footballpredictor.domain.model

/**
 * Data statis lokal untuk Tahap 1 UI sebelum koneksi Retrofit/backend dan TFLite.
 */
object FakeMatchData {

    const val DEFAULT_SELECTED_DATE_ISO = "2026-11-07"

    /** Daftar tanggal Senin–Minggu pada pekan Matchweek 11. */
    val weekDays: List<DayItem> = listOf(
        DayItem(dayLabel = "Mon", dateNumber = "2", isoDate = "2026-11-02", hasMatches = false),
        DayItem(dayLabel = "Tue", dateNumber = "3", isoDate = "2026-11-03", hasMatches = false),
        DayItem(dayLabel = "Wed", dateNumber = "4", isoDate = "2026-11-04", hasMatches = false),
        DayItem(dayLabel = "Thu", dateNumber = "5", isoDate = "2026-11-05", hasMatches = false),
        DayItem(dayLabel = "Fri", dateNumber = "6", isoDate = "2026-11-06", hasMatches = false),
        DayItem(dayLabel = "Sat", dateNumber = "7", isoDate = "2026-11-07", hasMatches = true),
        DayItem(dayLabel = "Sun", dateNumber = "8", isoDate = "2026-11-08", hasMatches = false)
    )

    /** Empat pertandingan pada Sabtu, 7 November 2026 (Matchweek 11). */
    val matches: List<Match> = listOf(
        Match(
            id = 1,
            matchweek = 11,
            kickoff = "2026-11-07T12:30:00Z",
            kickoffTimeLabel = "12:30",
            dateLabel = "Sat, 7 Nov",
            status = MatchStatus.SCHEDULED,
            home = TeamInfo(id = 1, name = "Arsenal", shortName = "ARS"),
            away = TeamInfo(id = 2, name = "Chelsea", shortName = "CHE"),
            score = null,
            prediction = MatchPredictionInfo(
                homeWinPct = 52,
                drawPct = 26,
                awayWinPct = 22,
                mostLikelyScore = "2 - 1",
                alternativeScores = listOf("1 - 1", "2 - 0"),
                attackStrength = 82,
                defenseStrength = 78
            ),
            isMatchOfTheDay = true
        ),
        Match(
            id = 2,
            matchweek = 11,
            kickoff = "2026-11-07T15:00:00Z",
            kickoffTimeLabel = "15:00",
            dateLabel = "Sat, 7 Nov",
            status = MatchStatus.SCHEDULED,
            home = TeamInfo(id = 3, name = "Liverpool", shortName = "LIV"),
            away = TeamInfo(id = 4, name = "Man City", shortName = "MCI"),
            score = null,
            prediction = MatchPredictionInfo(
                homeWinPct = 42,
                drawPct = 28,
                awayWinPct = 30,
                mostLikelyScore = "2 - 1",
                alternativeScores = listOf("1 - 1", "1 - 2"),
                attackStrength = 85,
                defenseStrength = 76
            )
        ),
        Match(
            id = 3,
            matchweek = 11,
            kickoff = "2026-11-07T17:30:00Z",
            kickoffTimeLabel = "17:30",
            dateLabel = "Sat, 7 Nov",
            status = MatchStatus.FINISHED,
            home = TeamInfo(id = 5, name = "Man Utd", shortName = "MUN"),
            away = TeamInfo(id = 6, name = "Tottenham", shortName = "TOT"),
            score = MatchScore(home = 2, away = 1),
            prediction = MatchPredictionInfo(
                homeWinPct = 46,
                drawPct = 27,
                awayWinPct = 27,
                mostLikelyScore = "2 - 1",
                alternativeScores = listOf("1 - 1", "2 - 0"),
                attackStrength = 74,
                defenseStrength = 70
            )
        ),
        Match(
            id = 4,
            matchweek = 11,
            kickoff = "2026-11-07T20:00:00Z",
            kickoffTimeLabel = "20:00",
            dateLabel = "Sat, 7 Nov",
            status = MatchStatus.SCHEDULED,
            home = TeamInfo(id = 7, name = "Newcastle", shortName = "NEW"),
            away = TeamInfo(id = 8, name = "Nottm Forest", shortName = "NFO"),
            score = null,
            prediction = MatchPredictionInfo(
                homeWinPct = 54,
                drawPct = 25,
                awayWinPct = 21,
                mostLikelyScore = "2 - 0",
                alternativeScores = listOf("1 - 0", "2 - 1"),
                attackStrength = 77,
                defenseStrength = 75
            )
        )
    )

    /** Mengambil pertandingan berdasarkan ID, mengembalikan null bila tidak ditemukan. */
    fun getMatchById(matchId: Int): Match? = matches.firstOrNull { it.id == matchId }

    /** Mengambil daftar pertandingan untuk tanggal ISO tertentu. */
    fun getMatchesForDate(isoDate: String): List<Match> =
        matches.filter { it.kickoff.startsWith(isoDate) }
}
