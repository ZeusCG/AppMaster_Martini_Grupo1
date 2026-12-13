package com.example.appmaster_martini_grupo1.data.session

import android.content.Context
import android.content.SharedPreferences
import com.example.appmaster_martini_grupo1.data.model.Rol
import kotlinx.coroutines.flow.MutableStateFlow

object UserSession {
    private const val PREFS = "appmaster_session"
    private const val KEY_USER_ID = "user_id"
    private const val KEY_ROL = "rol"

    private var prefs: SharedPreferences? = null

    val userId = MutableStateFlow<Long?>(null)

    val rol = MutableStateFlow(Rol.INVITADO)

    fun init(context: Context) {
        prefs = context.applicationContext.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
        val guardado = prefs?.getLong(KEY_USER_ID, -1L) ?: -1L
        userId.value = guardado.takeIf { it > 0 }
        rol.value = if (userId.value == null) Rol.INVITADO else Rol.desde(prefs?.getString(KEY_ROL, null))
    }

    fun set(id: Long, nuevoRol: Rol = Rol.CLIENTE) {
        userId.value = id
        rol.value = nuevoRol
        prefs?.edit()?.putLong(KEY_USER_ID, id)?.putString(KEY_ROL, nuevoRol.name)?.apply()
    }

    fun clear() {
        userId.value = null
        rol.value = Rol.INVITADO
        prefs?.edit()?.remove(KEY_USER_ID)?.remove(KEY_ROL)?.apply()
    }
}
