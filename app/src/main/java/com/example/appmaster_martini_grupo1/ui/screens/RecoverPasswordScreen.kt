package com.example.appmaster_martini_grupo1.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.appmaster_martini_grupo1.ui.components.AppTopBar
import com.example.appmaster_martini_grupo1.ui.components.AuthTextField
import com.example.appmaster_martini_grupo1.viewmodel.RecoverPasswordViewModel

@Composable
fun RecoverPasswordScreen(
    onBack: () -> Unit = {},
    onDone: () -> Unit = {},
    viewModel: RecoverPasswordViewModel = viewModel(factory = RecoverPasswordViewModel.factory(LocalContext.current))
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    Scaffold(
        topBar = { AppTopBar(title = "Recuperar contraseña", onBack = onBack) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .imePadding()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                "Ingresa el correo y el RUT con que te registraste y elige una contraseña nueva.",
                style = MaterialTheme.typography.bodyMedium
            )

            AuthTextField(
                value = state.email,
                onValueChange = viewModel::onEmailChange,
                label = "Correo electrónico",
                error = state.emailError,
                icon = Icons.Filled.Email,
                keyboardType = KeyboardType.Email
            )
            AuthTextField(
                value = state.rut,
                onValueChange = viewModel::onRutChange,
                label = "RUT (ej: 12.345.678-5)",
                error = state.rutError,
                icon = Icons.Filled.Person
            )
            AuthTextField(
                value = state.password,
                onValueChange = viewModel::onPasswordChange,
                label = "Contraseña nueva",
                error = state.passwordError,
                icon = Icons.Filled.Lock,
                isPassword = true
            )
            AuthTextField(
                value = state.confirmPassword,
                onValueChange = viewModel::onConfirmPasswordChange,
                label = "Repite la contraseña nueva",
                error = state.confirmPasswordError,
                icon = Icons.Filled.Lock,
                isPassword = true
            )

            state.error?.let { mensaje ->
                Text(mensaje, color = MaterialTheme.colorScheme.error)
            }

            AnimatedVisibility(visible = state.done) {
                Text(
                    "Contraseña actualizada. Ya puedes iniciar sesión.",
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Button(
                onClick = if (state.done) onDone else viewModel::onRecoverClick,
                enabled = !state.isLoading,
                modifier = Modifier.fillMaxWidth()
            ) {
                when {
                    state.isLoading -> CircularProgressIndicator(modifier = Modifier.size(20.dp))
                    state.done -> Text("Volver a iniciar sesión")
                    else -> Text("Cambiar contraseña")
                }
            }
        }
    }
}
