package com.smartbed.i_ca3mobile.ui.screens.beds

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.smartbed.i_ca3mobile.SmartBedApplication
import com.smartbed.model.BedOut
import com.smartbed.data.SmartBedRepository
import kotlinx.coroutines.launch

sealed interface BedsUiState {
    data class Success(val beds: List<BedOut>) : BedsUiState
    object Error : BedsUiState
    object Loading : BedsUiState
}

class BedsViewModel(private val repository: SmartBedRepository) : ViewModel() {

    var uiState: BedsUiState by mutableStateOf(BedsUiState.Loading)
        private set

    init {
        getBeds()
    }

    fun getBeds() {
        uiState = BedsUiState.Loading
        viewModelScope.launch {
            try {
                repository.login("carer@example.com", "password123")
                uiState = BedsUiState.Success(repository.getBeds())
            } catch (e: Exception) {
                Log.e("BedsViewModel", "Failed to load beds", e)
                uiState = BedsUiState.Error
            }
        }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as SmartBedApplication)
                val repository = application.container.repository
                BedsViewModel(repository = repository)
            }
        }
    }
}