package com.alilopez.kt_demohilt.features.products.presentation.navigation
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.alilopez.kt_demohilt.core.navigation.FeatureNavGraph
import com.alilopez.kt_demohilt.core.navigation.ProductDetailArg
import com.alilopez.kt_demohilt.core.navigation.ProductFormArg
import com.alilopez.kt_demohilt.core.navigation.Home
import com.alilopez.kt_demohilt.features.products.presentation.screens.AddProductScreen
import com.alilopez.kt_demohilt.features.products.presentation.screens.UiState.HomeScreen
import com.alilopez.kt_demohilt.features.products.presentation.screens.UiState.ProductDetailScreen
import com.alilopez.kt_demohilt.features.products.presentation.viewmodel.HomeViewModel

class ProductNavGraph : FeatureNavGraph {

    override fun registerGraph(
        navGraphBuilder: NavGraphBuilder,
        navController: NavHostController
    ) {
        navGraphBuilder.composable<Home> { backStackEntry ->

            val viewModel: HomeViewModel = hiltViewModel()

            val refreshNeeded by backStackEntry.savedStateHandle
                .getMutableStateFlow("refresh", false)
                .collectAsState()

            if (refreshNeeded) {
                viewModel.loadProducts()
                backStackEntry.savedStateHandle["refresh"] = false
            }

            HomeScreen(
                onAddProduct = {
                    navController.navigate(ProductFormArg(id = -1))
                },
                onEditProduct = { id ->
                    navController.navigate(ProductFormArg(id = id))
                },
                onProductClick = { id ->
                    navController.navigate(ProductDetailArg(id = id))
                }
            )
        }


        navGraphBuilder.composable<ProductFormArg> { backStackEntry ->
            // Obtenemos los argumentos de la ruta
            val args = backStackEntry.toRoute<ProductFormArg>()

            // hiltViewModel inyectará el ViewModel y, si usas SavedStateHandle
            // en el ViewModel, ya tendrá acceso al 'id' automáticamente.
            AddProductScreen(
                onNavigateBack = {
                    navController.previousBackStackEntry?.savedStateHandle?.set("refresh", true)
                    navController.popBackStack()
                }
            )
        }

        // Pantalla de Detalle
        navGraphBuilder.composable<ProductDetailArg> { backStackEntry ->
            val args = backStackEntry.toRoute<ProductDetailArg>()

            // Si necesitas el estado del Home, considera si es mejor
            // pedir el producto por ID directamente en un DetailViewModel
            val viewModel: HomeViewModel = hiltViewModel()
            val uiState by viewModel.uiState.collectAsState()

            val product = uiState.products.find { it.id == args.id }

            if (product != null) {
                ProductDetailScreen(
                    product = product,
                    onNavigateBack = { navController.popBackStack() }
                )
            }
        }
    }
}