package com.portfolio.footballpredictor.presentation.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.portfolio.footballpredictor.presentation.screen.detail.MatchDetailRoute
import com.portfolio.footballpredictor.presentation.screen.matches.MatchesRoute
import com.portfolio.footballpredictor.presentation.screen.table.TableRoute

/**
 * Definisi rute navigasi aplikasi Football Predictor.
 */
object Routes {
    const val MATCHES = "matches"
    const val TABLE = "table"
    const val MATCH_DETAIL = "match_detail/{matchId}"

    /** Membuat rute detail pertandingan berdasarkan ID laga. */
    fun matchDetail(matchId: Int): String = "match_detail/$matchId"
}

/**
 * Grafik navigasi utama aplikasi menggunakan Jetpack Navigation Compose.
 */
@Composable
fun FootballPredictorNavGraph(
    modifier: Modifier = Modifier
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.MATCHES,
        enterTransition = { fadeIn(animationSpec = tween(150)) },
        exitTransition = { fadeOut(animationSpec = tween(150)) },
        popEnterTransition = { fadeIn(animationSpec = tween(150)) },
        popExitTransition = { fadeOut(animationSpec = tween(150)) },
        modifier = modifier
    ) {
        composable(route = Routes.MATCHES) {
            MatchesRoute(
                onMatchClick = { matchId ->
                    navController.navigate(Routes.matchDetail(matchId))
                },
                onNavigateToTable = {
                    navController.navigate(Routes.TABLE) {
                        launchSingleTop = true
                    }
                }
            )
        }

        composable(
            route = Routes.MATCH_DETAIL,
            arguments = listOf(navArgument("matchId") { type = NavType.IntType })
        ) {
            MatchDetailRoute(
                onBackClick = { navController.popBackStack() },
                onNavigateToMatches = {
                    navController.popBackStack(route = Routes.MATCHES, inclusive = false)
                },
                onNavigateToTable = {
                    navController.navigate(Routes.TABLE) {
                        popUpTo(Routes.MATCHES)
                        launchSingleTop = true
                    }
                }
            )
        }

        composable(route = Routes.TABLE) {
            TableRoute(
                onNavigateToMatches = {
                    navController.popBackStack(route = Routes.MATCHES, inclusive = false)
                }
            )
        }
    }
}
