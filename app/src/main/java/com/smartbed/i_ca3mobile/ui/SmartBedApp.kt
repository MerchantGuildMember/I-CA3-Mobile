package com.smartbed.i_ca3mobile.ui

import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.smartbed.i_ca3mobile.ui.screens.beds.BedsScreen
import com.smartbed.i_ca3mobile.ui.screens.beds.BedsViewModel

// NavHost + Scaffold

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SmartBedApp() {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "smartBed") }
            )
        }
    ) { padding ->
        val vm: BedsViewModel = viewModel(factory = BedsViewModel.Factory)
        BedsScreen(
            uiState = vm.uiState,
            retryAction = vm::getBeds,
            modifier = Modifier.padding(padding)
        )
    }
}

