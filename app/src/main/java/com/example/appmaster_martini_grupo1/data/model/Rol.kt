package com.example.appmaster_martini_grupo1.data.model

enum class Rol(
    val etiqueta: String,
    val puedeEditarContenido: Boolean,
    val puedeEliminarContenido: Boolean,
    val tieneCuenta: Boolean
) {
    ADMINISTRADOR("Administrador", puedeEditarContenido = true, puedeEliminarContenido = true, tieneCuenta = true),
    INSTRUCTOR("Instructor", puedeEditarContenido = true, puedeEliminarContenido = false, tieneCuenta = true),
    CLIENTE("Cliente", puedeEditarContenido = false, puedeEliminarContenido = false, tieneCuenta = true),
    INVITADO("Invitado", puedeEditarContenido = false, puedeEliminarContenido = false, tieneCuenta = false);

    companion object {
        fun desde(nombre: String?): Rol = entries.firstOrNull { it.name == nombre } ?: CLIENTE
    }
}
