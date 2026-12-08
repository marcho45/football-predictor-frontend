package com.portfolio.footballpredictor.domain.model

/** Data statis klasemen 20 tim Matchweek 10 untuk tab Overall, Home, dan Away. */
object FakeStandingsData {

    private const val MATCHWEEK = 10

    private data class TeamSplitRecord(
        val teamId: String,
        val shortName: String,
        val name: String,
        val nextOpponentShort: String,
        val homeWon: Int,
        val homeDrawn: Int,
        val homeLost: Int,
        val homeGd: Int,
        val awayWon: Int,
        val awayDrawn: Int,
        val awayLost: Int,
        val awayGd: Int
    )

    // Catatan: jumlah Home + Away tiap klub konsisten dengan tabel Overall Figma.
    private val splitRecords: List<TeamSplitRecord> = listOf(
        TeamSplitRecord("ARS", "ARS", "Arsenal", "NEW", 5, 0, 0, 7, 4, 0, 1, 3),
        TeamSplitRecord("BHA", "BHA", "Brighton", "HUL", 4, 1, 0, 12, 3, 0, 2, 7),
        TeamSplitRecord("MCI", "MCI", "Man City", "FUL", 4, 0, 1, 6, 3, 0, 2, 2),
        TeamSplitRecord("LIV", "LIV", "Liverpool", "EVE", 3, 2, 0, 4, 2, 1, 2, 0),
        TeamSplitRecord("CHE", "CHE", "Chelsea", "LEE", 3, 1, 1, 3, 2, 0, 3, 0),
        TeamSplitRecord("EVE", "EVE", "Everton", "BRE", 3, 1, 1, 2, 1, 3, 1, 0),
        TeamSplitRecord("BOU", "BOU", "Bournemouth", "CHE", 2, 2, 1, 2, 2, 1, 2, 0),
        TeamSplitRecord("BRE", "BRE", "Brentford", "NFO", 2, 3, 0, 4, 1, 2, 2, 1),
        TeamSplitRecord("LEE", "LEE", "Leeds Utd", "BHA", 2, 2, 1, 2, 1, 3, 1, 0),
        TeamSplitRecord("AVL", "AVL", "Aston Villa", "IPS", 2, 2, 1, 0, 1, 2, 2, -3),
        TeamSplitRecord("TOT", "TOT", "Tottenham", "ARS", 2, 2, 1, 1, 1, 1, 3, -2),
        TeamSplitRecord("NEW", "NEW", "Newcastle", "AVL", 2, 1, 2, 0, 1, 2, 2, -3),
        TeamSplitRecord("HUL", "HUL", "Hull City", "LIV", 1, 3, 1, 1, 1, 2, 2, -1),
        TeamSplitRecord("IPS", "IPS", "Ipswich", "MCI", 2, 1, 2, -1, 1, 1, 3, -4),
        TeamSplitRecord("FUL", "FUL", "Fulham", "MUN", 2, 2, 1, 1, 0, 2, 3, -3),
        TeamSplitRecord("NFO", "NFO", "Nottm Forest", "TOT", 1, 2, 2, -1, 1, 1, 3, -3),
        TeamSplitRecord("COV", "COV", "Coventry", "NEW", 2, 0, 3, -3, 1, 0, 4, -6),
        TeamSplitRecord("MUN", "MUN", "Man Utd", "BRE", 1, 3, 1, -1, 0, 2, 3, -4),
        TeamSplitRecord("SUN", "SUN", "Sunderland", "CHE", 1, 2, 2, -3, 1, 0, 4, -6),
        TeamSplitRecord("CRY", "CRY", "Crystal Palace", "HUL", 1, 1, 3, -5, 1, 0, 4, -9)
    )

    fun getStandings(type: StandingType): StandingsTable {
        val unsorted = splitRecords.map { record ->
            val won: Int
            val drawn: Int
            val lost: Int
            val gd: Int
            when (type) {
                StandingType.OVERALL -> {
                    won = record.homeWon + record.awayWon
                    drawn = record.homeDrawn + record.awayDrawn
                    lost = record.homeLost + record.awayLost
                    gd = record.homeGd + record.awayGd
                }
                StandingType.HOME -> {
                    won = record.homeWon
                    drawn = record.homeDrawn
                    lost = record.homeLost
                    gd = record.homeGd
                }
                StandingType.AWAY -> {
                    won = record.awayWon
                    drawn = record.awayDrawn
                    lost = record.awayLost
                    gd = record.awayGd
                }
            }
            val played = won + drawn + lost
            val points = (won * 3) + drawn
            StandingRow(
                position = 0,
                teamId = record.teamId,
                shortName = record.shortName,
                name = record.name,
                played = played,
                won = won,
                drawn = drawn,
                lost = lost,
                goalDifference = gd,
                points = points,
                nextOpponentShort = record.nextOpponentShort
            )
        }

        val sorted = if (type == StandingType.OVERALL) {
            unsorted
        } else {
            unsorted.sortedWith(
                compareByDescending<StandingRow> { it.points }
                    .thenByDescending { it.goalDifference }
                    .thenByDescending { it.won }
                    .thenBy { it.name }
            )
        }

        return StandingsTable(
            type = type,
            matchweek = MATCHWEEK,
            rows = sorted.mapIndexed { index, row -> row.copy(position = index + 1) }
        )
    }
}
