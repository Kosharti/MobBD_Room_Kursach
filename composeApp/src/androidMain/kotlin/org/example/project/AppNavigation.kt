package org.example.project

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import org.example.project.portfolio.ProfilePage
import org.example.project.recommendation.RecommendationPage
import org.example.project.splashScreen.SplashScreen
import org.example.project.splashScreen.SplashViewModel
import org.example.project.viewmodel.PortfolioViewModel

@Composable
fun AppNavigation(
    portfolioViewModel: PortfolioViewModel
) {
    val navController = rememberNavController()
    val splashViewModel: SplashViewModel = viewModel()

    NavHost(navController = navController, startDestination = "splash",
        modifier = Modifier.fillMaxWidth().background(Color(0xFFF4CCFC))) {
        composable(route = "splash") { SplashScreen(navController, splashViewModel) }
        composable(
            route = "main",
            enterTransition = { slideInHorizontally(initialOffsetX = { -300 }, animationSpec = tween(200)) + fadeIn() },
            exitTransition = { slideOutHorizontally(targetOffsetX = { -300 }, animationSpec = tween(200)) + fadeOut() },
            popEnterTransition = { slideInHorizontally(initialOffsetX = { -300 }, animationSpec = tween(200)) + fadeIn() },
            popExitTransition = { slideOutHorizontally(targetOffsetX = { -300 }, animationSpec = tween(200)) + fadeOut() }
        ) {
            RecommendationPage(navController, portfolioViewModel)
        }

        composable(
            route = "profile",
            enterTransition = { slideInHorizontally(initialOffsetX = { 300 }, animationSpec = tween(200)) + fadeIn() },
            exitTransition = { slideOutHorizontally(targetOffsetX = { -300 }, animationSpec = tween(200)) + fadeOut() },
            popEnterTransition = { slideInHorizontally(initialOffsetX = { -300 }, animationSpec = tween(200)) + fadeIn() },
            popExitTransition = { slideOutHorizontally(targetOffsetX = { 300 }, animationSpec = tween(200)) + fadeOut() }
        ) {
            ProfilePage(navController, portfolioViewModel)
        }
    }
}