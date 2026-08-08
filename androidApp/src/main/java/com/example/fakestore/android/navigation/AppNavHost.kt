package com.example.fakestore.android.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.fakestore.android.ui.productdetail.ProductDetailScreen
import com.example.fakestore.android.ui.productlist.ProductListScreen

/**
 * Navigation stays 100% native per platform (Navigation Compose here,
 * NavigationStack on iOS). Only the ViewModel + data/domain layers are shared.
 */
object Routes {
    const val PRODUCT_LIST = "productList"
    const val PRODUCT_DETAIL = "productDetail/{productId}"
    fun productDetail(productId: Int) = "productDetail/$productId"
}

@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.PRODUCT_LIST) {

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
    }
}
