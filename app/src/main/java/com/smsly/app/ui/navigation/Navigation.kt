package com.smsly.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.smsly.app.ui.screens.home.HomeScreen
import com.smsly.app.ui.screens.products.ProductDetailScreen
import com.smsly.app.ui.screens.products.ProductsScreen
import com.smsly.app.ui.screens.settings.SettingsScreen

sealed class Screen(val route: String) {
    data object Home : Screen("home")
    data object Products : Screen("products")
    data object ProductDetail : Screen("product/{productId}") {
        fun createRoute(productId: String) = "product/$productId"
    }
    data object Settings : Screen("settings")
}

@Composable
fun SMSLYNavHost() {
    val navController = rememberNavController()
    
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToProducts = { navController.navigate(Screen.Products.route) },
                onNavigateToProduct = { productId -> 
                    navController.navigate(Screen.ProductDetail.createRoute(productId)) 
                },
                onNavigateToSettings = { navController.navigate(Screen.Settings.route) }
            )
        }
        
        composable(Screen.Products.route) {
            ProductsScreen(
                onNavigateBack = { navController.popBackStack() },
                onNavigateToProduct = { productId -> 
                    navController.navigate(Screen.ProductDetail.createRoute(productId)) 
                }
            )
        }
        
        composable(
            route = Screen.ProductDetail.route,
            arguments = listOf(navArgument("productId") { type = NavType.StringType })
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getString("productId") ?: ""
            ProductDetailScreen(
                productId = productId,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        composable(Screen.Settings.route) {
            SettingsScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
