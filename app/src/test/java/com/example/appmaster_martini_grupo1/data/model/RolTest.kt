package com.example.appmaster_martini_grupo1.data.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class RolTest {

    @Test
    fun cada_rol_tiene_privilegios_distintos() {
        assertTrue(Rol.ADMINISTRADOR.puedeEliminarContenido)
        assertTrue(Rol.INSTRUCTOR.puedeEditarContenido)
        assertFalse(Rol.INSTRUCTOR.puedeEliminarContenido)
        assertFalse(Rol.CLIENTE.puedeEditarContenido)
        assertTrue(Rol.CLIENTE.tieneCuenta)
        assertFalse(Rol.INVITADO.tieneCuenta)
    }

    @Test
    fun desde_un_texto_desconocido_devuelve_cliente() {
        assertEquals(Rol.INSTRUCTOR, Rol.desde("INSTRUCTOR"))
        assertEquals(Rol.CLIENTE, Rol.desde("CUALQUIERA"))
        assertEquals(Rol.CLIENTE, Rol.desde(null))
    }
}
