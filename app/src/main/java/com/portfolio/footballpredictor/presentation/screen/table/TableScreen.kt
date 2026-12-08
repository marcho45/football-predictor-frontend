package com.portfolio.footballpredictor.presentation.screen.table

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.portfolio.footballpredictor.R
import com.portfolio.footballpredictor.domain.model.StandingRow
import com.portfolio.footballpredictor.domain.model.StandingType
import com.portfolio.footballpredictor.domain.model.StandingZone
import com.portfolio.footballpredictor.presentation.components.BottomNavBar
import com.portfolio.footballpredictor.presentation.components.BottomNavTab
import com.portfolio.footballpredictor.presentation.components.GlassCard
import com.portfolio.footballpredictor.presentation.components.TeamBadge
import com.portfolio.footballpredictor.presentation.components.TeamBadgeSize
import com.portfolio.footballpredictor.presentation.theme.FootballPredictorTheme
import com.portfolio.footballpredictor.presentation.theme.FormCardDivider
import com.portfolio.footballpredictor.presentation.theme.GdNegativeRed
import com.portfolio.footballpredictor.presentation.theme.GdPositiveGreen
import com.portfolio.footballpredictor.presentation.theme.GlassBorderStrong
import com.portfolio.footballpredictor.presentation.theme.GlassCardBorder
import com.portfolio.footballpredictor.presentation.theme.NavyGradientBackground
import com.portfolio.footballpredictor.presentation.theme.NotificationButtonSurface
import com.portfolio.footballpredictor.presentation.theme.TableChipActiveBlue
import com.portfolio.footballpredictor.presentation.theme.TableChipActiveBorder
import com.portfolio.footballpredictor.presentation.theme.TableGlassSurface
import com.portfolio.footballpredictor.presentation.theme.TableHeaderSurface
import com.portfolio.footballpredictor.presentation.theme.TableLegendSurface
import com.portfolio.footballpredictor.presentation.theme.TableTextSecondary
import com.portfolio.footballpredictor.presentation.theme.TextChipInactive
import com.portfolio.footballpredictor.presentation.theme.TextMuted
import com.portfolio.footballpredictor.presentation.theme.TextPrimary
import com.portfolio.footballpredictor.presentation.theme.TextSubtitleLight
import com.portfolio.footballpredictor.presentation.theme.UnreadDotRed
import com.portfolio.footballpredictor.presentation.theme.UnreadDotRing
import com.portfolio.footballpredictor.presentation.theme.ZoneRelAccent
import com.portfolio.footballpredictor.presentation.theme.ZoneRelBgStart
import com.portfolio.footballpredictor.presentation.theme.ZoneUclAccent
import com.portfolio.footballpredictor.presentation.theme.ZoneUclBgStart
import com.portfolio.footballpredictor.presentation.theme.ZoneUelAccent
import com.portfolio.footballpredictor.presentation.theme.ZoneUelBgStart
import com.portfolio.footballpredictor.presentation.theme.ZoneUelPosText

/** Route layar Table yang terhubung dengan TableViewModel. */
@Composable
fun TableRoute(
    onNavigateToMatches: () -> Unit,
    viewModel: TableViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    TableScreen(
        uiState = uiState,
        onSelectType = viewModel::onSelectType,
        onNavigateToMatches = onNavigateToMatches
    )
}

/** Layar klasemen Premier League 20 tim lengkap dengan filter Overall/Home/Away dan zona. */
@Composable
fun TableScreen(
    uiState: TableUiState,
    onSelectType: (StandingType) -> Unit,
    onNavigateToMatches: () -> Unit,
    modifier: Modifier = Modifier
) {
    NavyGradientBackground(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            TableTopHeader()

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    start = 16.dp,
                    end = 16.dp,
                    top = 4.dp,
                    bottom = 132.dp
                ),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item(key = "title_and_filters") {
                    TableSectionHeader(
                        matchweek = uiState.table.matchweek,
                        selectedType = uiState.selectedType,
                        onSelectType = onSelectType
                    )
                }

                item(key = "standings_card") {
                    StandingsGlassCard(rows = uiState.table.rows)
                }

                item(key = "zone_legend") {
                    QualificationLegendCard()
                }
            }
        }

        BottomNavBar(
            selectedTab = BottomNavTab.TABLE,
            onSelectTab = { tab ->
                if (tab == BottomNavTab.MATCHES) {
                    onNavigateToMatches()
                }
            },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(horizontal = 24.dp, vertical = 16.dp)
        )
    }
}

@Composable
private fun TableTopHeader() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = stringResource(R.string.app_name),
            style = MaterialTheme.typography.headlineMedium,
            color = TextPrimary
        )

        // Ikon notifikasi bersifat dekoratif non-aktif pada tahap ini.
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(CircleShape)
                .background(NotificationButtonSurface)
                .border(width = 1.dp, color = GlassBorderStrong, shape = CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Outlined.Notifications,
                contentDescription = stringResource(R.string.cd_notifications),
                tint = TextPrimary,
                modifier = Modifier.size(20.dp)
            )
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .offset(x = (-10).dp, y = 10.dp)
                    .size(8.dp)
                    .clip(CircleShape)
                    .background(UnreadDotRing)
                    .padding(1.dp)
                    .clip(CircleShape)
                    .background(UnreadDotRed)
            )
        }
    }
}

@Composable
private fun TableSectionHeader(
    matchweek: Int,
    selectedType: StandingType,
    onSelectType: (StandingType) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.premier_league_table),
                style = MaterialTheme.typography.titleLarge,
                color = TextPrimary
            )
            Text(
                text = stringResource(R.string.matchweek_upper_format, matchweek),
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Medium,
                color = TableTextSecondary
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            StandingFilterChip(
                label = stringResource(R.string.standing_overall),
                selected = selectedType == StandingType.OVERALL,
                onClick = { onSelectType(StandingType.OVERALL) }
            )
            StandingFilterChip(
                label = stringResource(R.string.standing_home),
                selected = selectedType == StandingType.HOME,
                onClick = { onSelectType(StandingType.HOME) }
            )
            StandingFilterChip(
                label = stringResource(R.string.standing_away),
                selected = selectedType == StandingType.AWAY,
                onClick = { onSelectType(StandingType.AWAY) }
            )
        }
    }
}

@Composable
private fun StandingFilterChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    val bgColor = if (selected) TableChipActiveBlue else TableGlassSurface
    val borderColor = if (selected) TableChipActiveBorder else GlassBorderStrong
    val textColor = if (selected) TextPrimary else TableTextSecondary

    Box(
        modifier = Modifier
            .heightIn(min = 38.dp)
            .clip(CircleShape)
            .background(bgColor)
            .border(width = 1.dp, color = borderColor, shape = CircleShape)
            .clickable(onClick = onClick)
            .padding(horizontal = 20.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
            color = textColor
        )
    }
}

@Composable
private fun StandingsGlassCard(rows: List<StandingRow>) {
    val shape = RoundedCornerShape(22.dp)
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(shape)
            .background(TableGlassSurface)
            .border(width = 1.dp, color = GlassBorderStrong, shape = shape)
    ) {
        StandingsTableHeaderRow()

        rows.forEach { row ->
            HorizontalDivider(thickness = 1.dp, color = FormCardDivider)
            StandingRowItem(row = row)
        }
    }
}

@Composable
private fun StandingsTableHeaderRow() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(TableHeaderSurface)
            .padding(start = 12.dp, end = 10.dp, top = 12.dp, bottom = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        HeaderCell(text = stringResource(R.string.col_rank), weight = 0.75f, align = TextAlign.Center)
        HeaderCell(text = stringResource(R.string.col_team), weight = 2.4f, align = TextAlign.Start)
        HeaderCell(text = stringResource(R.string.col_played), weight = 0.75f, align = TextAlign.Center)
        HeaderCell(text = stringResource(R.string.col_won), weight = 0.75f, align = TextAlign.Center)
        HeaderCell(text = stringResource(R.string.col_drawn), weight = 0.75f, align = TextAlign.Center)
        HeaderCell(text = stringResource(R.string.col_lost), weight = 0.75f, align = TextAlign.Center)
        HeaderCell(text = stringResource(R.string.col_gd), weight = 1.05f, align = TextAlign.Center)
        HeaderCell(
            text = stringResource(R.string.col_pts),
            weight = 0.95f,
            align = TextAlign.Center,
            fontWeight = FontWeight.Bold
        )
        HeaderCell(text = stringResource(R.string.col_next), weight = 1.0f, align = TextAlign.Center)
    }
}

@Composable
private fun RowScope.HeaderCell(
    text: String,
    weight: Float,
    align: TextAlign,
    fontWeight: FontWeight = FontWeight.SemiBold
) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelMedium,
        fontWeight = fontWeight,
        color = TableTextSecondary,
        textAlign = align,
        maxLines = 1,
        modifier = Modifier.weight(weight)
    )
}

@Composable
private fun StandingRowItem(row: StandingRow) {
    val (stripeColor, bgStartColor) = when (row.zone) {
        StandingZone.UCL -> ZoneUclAccent to ZoneUclBgStart
        StandingZone.UEL -> ZoneUelAccent to ZoneUelBgStart
        StandingZone.RELEGATION -> ZoneRelAccent to ZoneRelBgStart
        StandingZone.NONE -> Color.Transparent to Color.Transparent
    }
    val positionColor = when (row.zone) {
        StandingZone.UCL -> TextPrimary
        StandingZone.UEL -> ZoneUelPosText
        StandingZone.RELEGATION -> ZoneRelAccent
        StandingZone.NONE -> TableTextSecondary
    }
    val gdText = when {
        row.goalDifference > 0 -> "+${row.goalDifference}"
        else -> row.goalDifference.toString()
    }
    val gdColor = when {
        row.goalDifference > 0 -> GdPositiveGreen
        row.goalDifference < 0 -> GdNegativeRed
        else -> TableTextSecondary
    }
    val teamTextColor = if (row.zone == StandingZone.UCL || row.zone == StandingZone.UEL) {
        TextPrimary
    } else {
        TextSubtitleLight
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .drawBehind {
                if (bgStartColor != Color.Transparent) {
                    drawRect(
                        brush = Brush.horizontalGradient(
                            colorStops = arrayOf(
                                0.0f to bgStartColor,
                                0.55f to Color.Transparent
                            ),
                            startX = 0f,
                            endX = size.width
                        )
                    )
                }
                if (stripeColor != Color.Transparent) {
                    drawRect(
                        color = stripeColor,
                        size = Size(width = 3.dp.toPx(), height = size.height)
                    )
                }
            }
            .padding(start = 12.dp, end = 10.dp, top = 8.dp, bottom = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = row.position.toString(),
            style = MaterialTheme.typography.labelLarge,
            fontWeight = if (row.zone == StandingZone.UCL) FontWeight.Bold else FontWeight.Medium,
            color = positionColor,
            textAlign = TextAlign.Center,
            maxLines = 1,
            modifier = Modifier.weight(0.75f)
        )

        Row(
            modifier = Modifier.weight(2.4f),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TeamBadge(
                shortName = row.shortName,
                size = TeamBadgeSize.ExtraSmall
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = row.shortName,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = if (row.zone == StandingZone.UCL || row.zone == StandingZone.UEL) {
                    FontWeight.SemiBold
                } else {
                    FontWeight.Medium
                },
                color = teamTextColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }

        StatCell(text = row.played.toString(), color = TextChipInactive, weight = 0.75f)
        StatCell(text = row.won.toString(), color = TextMuted, weight = 0.75f)
        StatCell(text = row.drawn.toString(), color = TextMuted, weight = 0.75f)
        StatCell(text = row.lost.toString(), color = TextMuted, weight = 0.75f)
        StatCell(
            text = gdText,
            color = gdColor,
            weight = 1.05f,
            fontWeight = FontWeight.Medium
        )
        StatCell(
            text = row.points.toString(),
            color = TextPrimary,
            weight = 0.95f,
            fontWeight = FontWeight.Bold
        )

        Box(
            modifier = Modifier.weight(1.0f),
            contentAlignment = Alignment.Center
        ) {
            TeamBadge(
                shortName = row.nextOpponentShort,
                size = TeamBadgeSize.ExtraSmall
            )
        }
    }
}

@Composable
private fun RowScope.StatCell(
    text: String,
    color: Color,
    weight: Float,
    fontWeight: FontWeight = FontWeight.Normal
) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodyMedium,
        fontWeight = fontWeight,
        color = color,
        textAlign = TextAlign.Center,
        maxLines = 1,
        modifier = Modifier.weight(weight)
    )
}

@Composable
private fun QualificationLegendCard() {
    GlassCard(
        modifier = Modifier.fillMaxWidth(),
        containerColor = TableLegendSurface,
        borderColor = GlassCardBorder,
        cornerRadius = 12.dp,
        contentPadding = PaddingValues(horizontal = 15.dp, vertical = 11.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = stringResource(R.string.legend_title),
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.SemiBold,
                color = TextMuted
            )
            LegendRow(color = ZoneUclAccent, label = stringResource(R.string.legend_ucl))
            LegendRow(color = ZoneUelAccent, label = stringResource(R.string.legend_uel))
            LegendRow(color = ZoneRelAccent, label = stringResource(R.string.legend_relegation))
        }
    }
}

@Composable
private fun LegendRow(color: Color, label: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(10.dp)
                .background(color)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Normal,
            color = TextChipInactive
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFF050811)
@Composable
private fun TableScreenPreview() {
    FootballPredictorTheme {
        TableScreen(
            uiState = TableUiState(),
            onSelectType = {},
            onNavigateToMatches = {}
        )
    }
}
