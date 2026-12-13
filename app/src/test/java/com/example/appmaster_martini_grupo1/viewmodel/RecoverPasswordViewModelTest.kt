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
        vm.onRutChange("11.111.111-1")
        vm.onPasswordChange("NuevaClave1")
        vm.onConfirmPasswordChange("NuevaClave1")
    }

    @Test
    fun datos_invalidos_marcan_error_en_cada_campo_y_no_llaman_al_repositorio() {
        val vm = RecoverPasswordViewModel(repository)
        vm.onEmailChange("no-es-correo")
        vm.onRutChange("12.345.678-0")
        vm.onPasswordChange("corta")
        vm.onConfirmPasswordChange("otra")

        vm.onRecoverClick()

        val s = vm.uiState.value
        assertNotNull(s.emailError)
        assertNotNull(s.rutError)
        assertNotNull(s.passwordError)
        assertNotNull(s.confirmPasswordError)
        coVerify(exactly = 0) { repository.resetPassword(any(), any(), any()) }
    }

    @Test
    fun si_el_correo_y_el_rut_no_coinciden_muestra_error() {
        coEvery { repository.resetPassword(any(), any(), any()) } returns false
        val vm = RecoverPasswordViewModel(repository)
        llenar(vm)

        vm.onRecoverClick()

        assertEquals("El correo y el RUT no coinciden con ninguna cuenta", vm.uiState.value.error)
    }

    @Test
    fun con_datos_correctos_termina_bien() {
        coEvery { repository.resetPassword("ana@test.cl", "11.111.111-1", "NuevaClave1") } returns true
        val vm = RecoverPasswordViewModel(repository)
        llenar(vm)

        vm.onRecoverClick()

        assertTrue(vm.uiState.value.done)
    }
}
