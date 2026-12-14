package com.example.appmaster_martini_grupo1.viewmodel

import com.example.appmaster_martini_grupo1.MainDispatcherRule
import com.example.appmaster_martini_grupo1.data.repository.UserRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class RecoverPasswordViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val repository = mockk<UserRepository>()

    private fun llenar(vm: RecoverPasswordViewModel) {
        vm.onEmailChange("ana@test.cl")
        vm.onPasswordChange("NuevaClave1")
        vm.onConfirmPasswordChange("NuevaClave1")
    }

    @Test
    fun datos_invalidos_marcan_error_en_cada_campo_y_no_llaman_al_repositorio() {
        val vm = RecoverPasswordViewModel(repository)
        vm.onEmailChange("no-es-correo")
        vm.onPasswordChange("corta")
        vm.onConfirmPasswordChange("otra")

        vm.onRecoverClick()

        val s = vm.uiState.value
        assertNotNull(s.emailError)
        assertNotNull(s.passwordError)
        assertNotNull(s.confirmPasswordError)
        coVerify(exactly = 0) { repository.resetPassword(any(), any()) }
    }

    @Test
    fun si_el_correo_no_existe_muestra_error() {
        coEvery { repository.resetPassword(any(), any()) } returns false
        val vm = RecoverPasswordViewModel(repository)
        llenar(vm)

        vm.onRecoverClick()

        assertEquals("No hay ninguna cuenta con ese correo", vm.uiState.value.error)
    }

    @Test
    fun con_datos_correctos_termina_bien() {
        coEvery { repository.resetPassword("ana@test.cl", "NuevaClave1") } returns true
        val vm = RecoverPasswordViewModel(repository)
        llenar(vm)

        vm.onRecoverClick()

        assertTrue(vm.uiState.value.done)
    }
}
