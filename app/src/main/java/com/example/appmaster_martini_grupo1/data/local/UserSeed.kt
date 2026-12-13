package com.example.appmaster_martini_grupo1.data.local

import com.example.appmaster_martini_grupo1.data.model.Profile
import com.example.appmaster_martini_grupo1.data.model.Rol
import com.example.appmaster_martini_grupo1.data.model.User
import com.example.appmaster_martini_grupo1.domain.PasswordHasher

object UserSeed {

    val cuentas: List<User> = listOf(
        User(
            name = "Administrador Master Martini",
            email = "admin@mastermartini.cl",
            password = "Admin1234",
            rut = "11.111.111-1",
            rol = Rol.ADMINISTRADOR.name
        ),
        User(
            name = "Instructor Master Martini",
            email = "instructor@mastermartini.cl",
            password = "Instructor1234",
            rut = "22.222.222-2",
            rol = Rol.INSTRUCTOR.name
        )
    )

    suspend fun sembrar(userDao: UserDao, profileDao: ProfileDao) {
        for (cuenta in cuentas) {
            if (userDao.findByEmail(cuenta.email) != null) continue
            val id = userDao.insert(cuenta.copy(password = PasswordHasher.hash(cuenta.password)))
            profileDao.upsert(Profile(userId = id, displayName = cuenta.name, email = cuenta.email))
        }
    }
}
