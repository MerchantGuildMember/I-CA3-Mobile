package com.smartbed.i_ca3mobile.ui.screens.detail

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.smartbed.i_ca3mobile.SmartBedApplication
import com.smartbed.data.SmartBedRepository
import com.smartbed.model.ReadingOut
import kotlinx.coroutines.launch

sealed interface DetailUiState {
    object Loading : DetailUiState
    data class Success(val reading: ReadingOut?) : DetailUiState
    object Error : DetailUiState
}

class DetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val repository: SmartBedRepository
) : ViewModel() {

    private val bedId: String = checkNotNull(savedStateHandle.get<String>("bedId"))

    var uiState: DetailUiState by mutableStateOf(DetailUiState.Loading)
        private set

    init {
        getLatestReading()
    }

    fun getLatestReading() {
        uiState = DetailUiState.Loading
        viewModelScope.launch {
            try {
                val reading = repository.getLatestReading(bedId)
                uiState = DetailUiState.Success(reading = reading)
            } catch (e: Exception) {
                Log.e("DetailViewModel", "Failed to load reading for bed $bedId", e)
                uiState = DetailUiState.Error
            }
        }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val savedStateHandle = createSavedStateHandle()
                val application = (this[APPLICATION_KEY] as SmartBedApplication)
                val repository = application.container.repository
                DetailViewModel(
                    savedStateHandle = savedStateHandle,
                    repository = repository
                )
            }
        }
    }
}