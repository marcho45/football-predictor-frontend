package com.portfolio.footballpredictor.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.portfolio.footballpredictor.R
import com.portfolio.footballpredictor.presentation.theme.GlassBorderStrong
import com.portfolio.footballpredictor.presentation.theme.NotificationButtonSurface
import com.portfolio.footballpredictor.presentation.theme.TextPrimary
import com.portfolio.footballpredictor.presentation.theme.UnreadDotRed
import com.portfolio.footballpredictor.presentation.theme.UnreadDotRing

/**
 * Header atas bersama untuk layar Matches dan Table agar posisi judul
 * serta tombol notifikasi tetap identik saat berpindah tab.
 */
@Composable
fun AppTopHeader(
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .height(72.dp)
            .padding(horizontal = 24.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = stringResource(R.string.app_name),
            style = MaterialTheme.typography.headlineMedium,
            color = TextPrimary
        )

        // Tombol notifikasi bersifat dekoratif non-aktif pada tahap ini.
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
