package com.portfolio.footballpredictor.domain.model

/** Data statis lokal untuk Tahap 1 UI sebelum koneksi Retrofit dan TFLite. */
object FakeMatchData {

    const val DEFAULT_SELECTED_DATE_ISO = "2026-11-07"

    val weekDays: List<DayItem> = listOf(
        DayItem(dayLabel = "Mon", dateNumber = "2", isoDate = "2026-11-02", hasMatches = false),
        DayItem(dayLabel = "Tue", dateNumber = "3", isoDate = "2026-11-03", hasMatches = false),
        DayItem(dayLabel = "Wed", dateNumber = "4", isoDate = "2026-11-04", hasMatches = false),
        DayItem(dayLabel = "Thu", dateNumber = "5", isoDate = "2026-11-05", hasMatches = false),
        DayItem(dayLabel = "Fri", dateNumber = "6", isoDate = "2026-11-06", hasMatches = false),
        DayItem(dayLabel = "Sat", dateNumber = "7", isoDate = "2026-11-07", hasMatches = true),
        DayItem(dayLabel = "Sun", dateNumber = "8", isoDate = "2026-11-08", hasMatches = false)
    )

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
            homeLast5 = listOf(
                RecentMatchItem("TOT", "Tottenham", 2, 0, MatchVenue.HOME, MatchResult.W),
                RecentMatchItem("MUN", "Man Utd", 3, 1, MatchVenue.AWAY, MatchResult.W),
                RecentMatchItem("MCI", "Man City", 1, 1, MatchVenue.HOME, MatchResult.D),
                RecentMatchItem("LIV", "Liverpool", 2, 0, MatchVenue.AWAY, MatchResult.W),
                RecentMatchItem("NEW", "Newcastle", 0, 1, MatchVenue.AWAY, MatchResult.L)
            ),
            awayLast5 = listOf(
                RecentMatchItem("MUN", "Man Utd", 1, 0, MatchVenue.HOME, MatchResult.W),
                RecentMatchItem("LIV", "Liverpool", 2, 2, MatchVenue.AWAY, MatchResult.D),
                RecentMatchItem("TOT", "Tottenham", 3, 2, MatchVenue.HOME, MatchResult.W),
                RecentMatchItem("NEW", "Newcastle", 1, 2, MatchVenue.HOME, MatchResult.L),
                RecentMatchItem("MCI", "Man City", 2, 1, MatchVenue.AWAY, MatchResult.W)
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
            ),
            homeLast5 = listOf(
                RecentMatchItem("EVE", "Everton", 2, 0, MatchVenue.HOME, MatchResult.W),
                RecentMatchItem("BHA", "Brighton", 1, 1, MatchVenue.AWAY, MatchResult.D),
                RecentMatchItem("CHE", "Chelsea", 2, 2, MatchVenue.HOME, MatchResult.D),
                RecentMatchItem("ARS", "Arsenal", 0, 2, MatchVenue.HOME, MatchResult.L),
                RecentMatchItem("FUL", "Fulham", 3, 1, MatchVenue.AWAY, MatchResult.W)
            ),
            awayLast5 = listOf(
                RecentMatchItem("BOU", "Bournemouth", 3, 0, MatchVenue.HOME, MatchResult.W),
                RecentMatchItem("ARS", "Arsenal", 1, 1, MatchVenue.AWAY, MatchResult.D),
                RecentMatchItem("BRE", "Brentford", 2, 0, MatchVenue.HOME, MatchResult.W),
                RecentMatchItem("CHE", "Chelsea", 1, 2, MatchVenue.HOME, MatchResult.L),
                RecentMatchItem("AVL", "Aston Villa", 2, 1, MatchVenue.AWAY, MatchResult.W)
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
            ),
            homeLast5 = listOf(
                RecentMatchItem("CHE", "Chelsea", 0, 1, MatchVenue.AWAY, MatchResult.L),
                RecentMatchItem("ARS", "Arsenal", 1, 3, MatchVenue.HOME, MatchResult.L),
                RecentMatchItem("CRY", "Crystal Palace", 1, 1, MatchVenue.AWAY, MatchResult.D),
                RecentMatchItem("IPS", "Ipswich", 2, 0, MatchVenue.HOME, MatchResult.W),
                RecentMatchItem("BRE", "Brentford", 1, 1, MatchVenue.HOME, MatchResult.D)
            ),
            awayLast5 = listOf(
                RecentMatchItem("ARS", "Arsenal", 0, 2, MatchVenue.AWAY, MatchResult.L),
                RecentMatchItem("CHE", "Chelsea", 2, 3, MatchVenue.AWAY, MatchResult.L),
                RecentMatchItem("HUL", "Hull City", 2, 1, MatchVenue.HOME, MatchResult.W),
                RecentMatchItem("LEE", "Leeds Utd", 1, 1, MatchVenue.HOME, MatchResult.D),
                RecentMatchItem("SUN", "Sunderland", 3, 1, MatchVenue.AWAY, MatchResult.W)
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
            ),
            homeLast5 = listOf(
                RecentMatchItem("ARS", "Arsenal", 1, 0, MatchVenue.HOME, MatchResult.W),
                RecentMatchItem("CHE", "Chelsea", 2, 1, MatchVenue.AWAY, MatchResult.W),
                RecentMatchItem("BHA", "Brighton", 1, 2, MatchVenue.AWAY, MatchResult.L),
                RecentMatchItem("EVE", "Everton", 1, 1, MatchVenue.HOME, MatchResult.D),
                RecentMatchItem("COV", "Coventry", 2, 0, MatchVenue.HOME, MatchResult.W)
            ),
            awayLast5 = listOf(
                RecentMatchItem("SUN", "Sunderland", 2, 0, MatchVenue.HOME, MatchResult.W),
                RecentMatchItem("BOU", "Bournemouth", 0, 2, MatchVenue.AWAY, MatchResult.L),
                RecentMatchItem("FUL", "Fulham", 1, 1, MatchVenue.HOME, MatchResult.D),
                RecentMatchItem("AVL", "Aston Villa", 1, 2, MatchVenue.AWAY, MatchResult.L),
                RecentMatchItem("IPS", "Ipswich", 1, 0, MatchVenue.AWAY, MatchResult.W)
            )
        )
    )

    fun getMatchById(matchId: Int): Match? = matches.firstOrNull { it.id == matchId }

    fun getMatchesForDate(isoDate: String): List<Match> =
        matches.filter { it.kickoff.startsWith(isoDate) }
}
