package com.portfolio.footballpredictor.presentation.screen.table

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.portfolio.footballpredictor.R
import com.portfolio.footballpredictor.presentation.components.BottomNavBar
import com.portfolio.footballpredictor.presentation.components.BottomNavTab
import com.portfolio.footballpredictor.presentation.components.GlassCard
import com.portfolio.footballpredictor.presentation.theme.FootballPredictorTheme
import com.portfolio.footballpredictor.presentation.theme.NavyGradientBackground
import com.portfolio.footballpredictor.presentation.theme.TextPrimary
import com.portfolio.footballpredictor.presentation.theme.TextSecondary

/**
 * Layar placeholder sementara untuk tab Table (akan diimplementasikan penuh di tahap berikutnya).
 */
@Composable
fun TablePlaceholderScreen(
    onNavigateToMatches: () -> Unit,
    modifier: Modifier = Modifier
) {
    NavyGradientBackground(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .padding(horizontal = 24.dp)
        ) {
            Text(
                text = stringResource(R.string.app_name),
                style = MaterialTheme.typography.headlineMedium,
                color = TextPrimary,
                modifier = Modifier.padding(top = 16.dp, bottom = 16.dp)
            )

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .padding(bottom = 96.dp),
                contentAlignment = Alignment.Center
            ) {
                GlassCard(
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(24.dp)
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.table_placeholder_title),
                            style = MaterialTheme.typography.titleLarge,
                            color = TextPrimary
                        )
                        Text(
                            text = stringResource(R.string.table_placeholder_desc),
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Normal,
                            color = TextSecondary,
                            textAlign = TextAlign.Center
                        )
                    }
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

@Preview(showBackground = true, backgroundColor = 0xFF050811)
@Composable
private fun TablePlaceholderScreenPreview() {
    FootballPredictorTheme {
        TablePlaceholderScreen(onNavigateToMatches = {})
    }
}
