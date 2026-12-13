package com.example.appmaster_martini_grupo1.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.appmaster_martini_grupo1.data.local.AppDatabase
import com.example.appmaster_martini_grupo1.data.repository.UserRepository
import com.example.appmaster_martini_grupo1.domain.Validators
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class RecoverPasswordUiState(
    val email: String = "",
    val rut: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val emailError: String? = null,
    val rutError: String? = null,
    val passwordError: String? = null,
    val confirmPasswordError: String? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val done: Boolean = false
)

class RecoverPasswordViewModel(
    private val userRepository: UserRepository? = null
) : ViewModel() {

    private val _uiState = MutableStateFlow(RecoverPasswordUiState())
    val uiState: StateFlow<RecoverPasswordUiState> = _uiState.asStateFlow()

    fun onEmailChange(value: String) = _uiState.update { it.copy(email = value, emailError = null, error = null) }
    fun onRutChange(value: String) = _uiState.update { it.copy(rut = value, rutError = null, error = null) }
    fun onPasswordChange(value: String) = _uiState.update { it.copy(password = value, passwordError = null) }
    fun onConfirmPasswordChange(value: String) =
        _uiState.update { it.copy(confirmPassword = value, confirmPasswordError = null) }

    private fun validate(): Boolean {
        val s = _uiState.value
        val emailError = if (!Validators.isValidEmail(s.email)) "Ingresa un correo válido" else null
        val rutError = if (!Validators.isValidRut(s.rut)) "RUT inválido" else null
        val passwordError = if (!Validators.isValidPassword(s.password)) "Mínimo 8 caracteres, con letra y número" else null
        val confirmError = if (s.confirmPassword != s.password) "Las contraseñas no coinciden" else null
        _uiState.update {
            it.copy(
                emailError = emailError,
                rutError = rutError,
                passwordError = passwordError,
                confirmPasswordError = confirmError
            )
        }
        return listOf(emailError, rutError, passwordError, confirmError).all { it == null }
    }

    fun onRecoverClick() {
        if (!validate()) return
        val repo = userRepository
        if (repo == null) {
            _uiState.update { it.copy(error = "No se pudo conectar con el almacenamiento local. Intenta nuevamente.") }
            return
        }
        _uiState.update { it.copy(isLoading = true, error = null) }
        viewModelScope.launch {
            try {
                val s = _uiState.value
                val ok = repo.resetPassword(s.email.trim(), s.rut, s.password)
                _uiState.update {
                    if (ok) it.copy(isLoading = false, done = true)
                    else it.copy(isLoading = false, error = "El correo y el RUT no coinciden con ninguna cuenta")
                }
            } catch (_: Exception) {
                _uiState.update { it.copy(isLoading = false, error = "No se pudo cambiar la contraseña. Intenta nuevamente.") }
            }
        }
    }

    companion object {
        fun factory(context: Context): ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val db = AppDatabase.getInstance(context.applicationContext)
                RecoverPasswordViewModel(UserRepository(db.userDao()))
            }
        }
    }
}
