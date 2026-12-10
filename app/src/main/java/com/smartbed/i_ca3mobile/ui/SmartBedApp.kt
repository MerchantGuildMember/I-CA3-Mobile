package com.smartbed.i_ca3mobile.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.smartbed.i_ca3mobile.ui.navigation.Routes
import com.smartbed.i_ca3mobile.ui.screens.beds.BedsScreen
import com.smartbed.i_ca3mobile.ui.screens.beds.BedsViewModel
import com.smartbed.i_ca3mobile.ui.screens.detail.DetailScreen
import com.smartbed.i_ca3mobile.ui.screens.detail.DetailViewModel
import com.smartbed.i_ca3mobile.ui.screens.login.LoginScreen
import com.smartbed.i_ca3mobile.ui.screens.login.LoginUiState
import com.smartbed.i_ca3mobile.ui.screens.login.LoginViewModel
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SmartBedApp() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val canNavigateBack = backStackEntry != null && navController.previousBackStackEntry != null

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "smartBed") },
                navigationIcon = {
                    if (canNavigateBack) {
                        IconButton(onClick = { navController.navigateUp() }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back"
                            )
                        }
                    }
                }
            )
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = Routes.LOGIN,
            modifier = Modifier.padding(padding)
        ) {
            composable(route = Routes.LOGIN) {
                val loginVm: LoginViewModel = viewModel(factory = LoginViewModel.Factory)

                LaunchedEffect(loginVm.uiState) {
                    if (loginVm.uiState is LoginUiState.Success) {
                        navController.navigate(Routes.BEDS) {
                            popUpTo(Routes.LOGIN) { inclusive = true }
                        }
                    }
                }

                LoginScreen(
                    email = loginVm.email,
                    password = loginVm.password,
                    uiState = loginVm.uiState,
                    onEmailChange = loginVm::onEmailChange,
                    onPasswordChange = loginVm::onPasswordChange,
                    onLoginClick = loginVm::login
                )
            }
            composable(route = Routes.BEDS) {
                val vm: BedsViewModel = viewModel(factory = BedsViewModel.Factory)
                BedsScreen(
                    uiState = vm.uiState,
                    retryAction = vm::getBeds,
                    onBedClick = { id ->
                        navController.navigate(Routes.detailRoute(id))
                    }
                )
            }
            composable(
                route = Routes.DETAIL,
                arguments = listOf(navArgument("bedId") { type = NavType.StringType })
            ) {
                val detailVm: DetailViewModel = viewModel(factory = DetailViewModel.Factory)
                DetailScreen(
                    uiState = detailVm.uiState,
                    retryAction = detailVm::getLatestReading
                )
            }
        }
    }
}