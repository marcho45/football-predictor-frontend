package com.portfolio.footballpredictor

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.portfolio.footballpredictor.presentation.navigation.FootballPredictorNavGraph
import com.portfolio.footballpredictor.presentation.theme.FootballPredictorTheme

/**
 * Activity utama aplikasi Football Predictor dengan edge-to-edge dark navy.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )
        setContent {
            FootballPredictorTheme {
                FootballPredictorNavGraph()
            }
        }
    }
}
