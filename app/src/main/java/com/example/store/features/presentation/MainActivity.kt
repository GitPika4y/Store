package com.example.store.features.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.store.features.presentation.cart.CartScreen
import com.example.store.features.presentation.cart.CartViewModel
import com.example.store.features.presentation.components.BottomBar
import com.example.store.features.presentation.detail.DetailScreen
import com.example.store.features.presentation.detail.DetailViewModel
import com.example.store.features.presentation.dev_tools.DevToolsScreen
import com.example.store.features.presentation.dev_tools.DevToolsViewModel
import com.example.store.features.presentation.listing.ListingScreen
import com.example.store.features.presentation.listing.ListingViewModel
import com.example.store.ui.theme.StoreTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StoreTheme {
                val navController = rememberNavController()
                val snackbarState = remember { SnackbarHostState() }
                Scaffold(
                    snackbarHost = { SnackbarHost(snackbarState) },
                    bottomBar = {
                        BottomAppBar{ BottomBar(navController = navController) }
                    }
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = Screens.Listing,
                        modifier = Modifier.padding(innerPadding)
                    ){

                        /**LISTING Screen
                         *
                         * Or Home Screen with all products, categories and filter by them
                         * */
                        composable<Screens.Listing> {
                            val vm: ListingViewModel = hiltViewModel()
                            val state by vm.state.collectAsState()
                            val onEvent = vm::onEvent
                            ListingScreen(
                                state = state,
                                onEvent = onEvent,
                                navController = navController,
                                modifier = Modifier.fillMaxSize().padding(10.dp)
                            )
                        }

                        /**DEVTOOLS Screen
                         * */
                        composable<Screens.DevTools> {
                            val vm: DevToolsViewModel = hiltViewModel()
                            val state by vm.state.collectAsState()
                            val onEvent = vm::onEvent

                            LaunchedEffect(Unit) {
                                vm.uiEvent.collect{event->
                                    when(event){
                                        is DevToolsViewModel.UIEvent.ShowSnackbar -> {
                                            snackbarState.showSnackbar(event.message)
                                        }
                                    }
                                }
                            }

                            DevToolsScreen(
                                state = state,
                                onEvent = onEvent
                            )
                        }

                        /**
                        * Detail Screen
                         * */
                        composable<Screens.Detail>(
                            enterTransition = {
                                slideIntoContainer(
                                    AnimatedContentTransitionScope.SlideDirection.Up,
                                    animationSpec = tween(400)
                                )
                            },
                            exitTransition = {
                                slideOutOfContainer(
                                    AnimatedContentTransitionScope.SlideDirection.Down,
                                    animationSpec = tween(400)
                                )
                            }
                        ) {
                            val args = it.toRoute<Screens.Detail>()
                            val vm: DetailViewModel = hiltViewModel()
                            val state by vm.state.collectAsState()
                            val onInit = vm::onInit
                            val onEvent = vm::onEvent

                            DetailScreen(
                                args,
                                state,
                                onInit,
                                onEvent,
                                navController,
                                Modifier.fillMaxSize()
                            )
                        }

                        /**CART Screen
                         * */
                        composable<Screens.Cart> {
                            val vm:CartViewModel = hiltViewModel()
                            val state by vm.state.collectAsState()
                            val onEvent = vm::onEvent

                            CartScreen(
                                state,
                                onEvent,
                                navController,
                                Modifier.fillMaxSize()
                            )
                        }
                    }
                }
            }
        }
    }
}