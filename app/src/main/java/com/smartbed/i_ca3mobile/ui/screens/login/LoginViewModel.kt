package com.smartbed.i_ca3mobile.ui.screens.login

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.smartbed.data.SmartBedRepository
import com.smartbed.i_ca3mobile.SmartBedApplication
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

sealed interface LoginUiState {
    object Idle : LoginUiState
    object Loading : LoginUiState
    data class Error(val message: String) : LoginUiState
    object Success : LoginUiState
}

class LoginViewModel(
    private val repository: SmartBedRepository
) : ViewModel() {

    var email by mutableStateOf("carer@example.com")
        private set

    var password by mutableStateOf("")
        private set

    var uiState: LoginUiState by mutableStateOf(LoginUiState.Idle)
        private set

    fun onEmailChange(v: String) {
        email = v
        if (uiState is LoginUiState.Error) {
            uiState = LoginUiState.Idle
        }
    }

    fun onPasswordChange(v: String) {
        password = v
        if (uiState is LoginUiState.Error) {
            uiState = LoginUiState.Idle
        }
    }

    fun login() {
        uiState = LoginUiState.Loading
        viewModelScope.launch {
            try {
                repository.login(email, password)
                uiState = LoginUiState.Success
            } catch (e: HttpException) {
                uiState = LoginUiState.Error("Wrong email or password")
            } catch (e: IOException) {
                uiState = LoginUiState.Error("Can't reach server")
            } catch (e: Exception) {
                uiState = LoginUiState.Error("Something went wrong")
            }
        }
    }

    companion object {
        val Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as SmartBedApplication)
                val repository = application.container.repository
                LoginViewModel(repository = repository)
            }
        }
    }
}