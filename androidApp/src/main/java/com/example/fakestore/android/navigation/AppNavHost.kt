package com.example.fakestore.android.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.fakestore.android.ui.productdetail.ProductDetailScreen
import com.example.fakestore.android.ui.productlist.ProductListScreen
import com.example.fakestore.android.ui.profile.ProfileScreen

/**
 * Navigation stays 100% native per platform (Navigation Compose here,
 * NavigationStack on iOS). Only the ViewModel + data/domain layers are shared.
 */

@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.USER_PROFILE) {//PRODUCT_LIST

        composable(Routes.PRODUCT_LIST) {
            ProductListScreen(
                onProductClick = { productId ->
                    navController.navigate(Routes.productDetail(productId))
                }
            )
        }

        composable(
            route = Routes.PRODUCT_DETAIL,
            arguments = listOf(navArgument("productId") { type = NavType.IntType })
        ) { backStackEntry ->
            val productId = backStackEntry.arguments?.getInt("productId") ?: 0
            ProductDetailScreen(
                productId = productId,
                onBack = { navController.popBackStack() }
            )
        }
        composable(Routes.USER_PROFILE) {
            ProfileScreen()
        }
    }
}
