package com.example.appmaster_martini_grupo1.data.local

import com.example.appmaster_martini_grupo1.data.model.User
import com.example.appmaster_martini_grupo1.domain.PasswordHasher
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertTrue
import org.junit.Test

class UserSeedTest {

    @Test
    fun crea_las_cuentas_con_la_contrasena_hasheada_y_no_las_duplica() = runBlocking {
        val userDao = mockk<UserDao>()
        val profileDao = mockk<ProfileDao>(relaxed = true)
        val insertados = mutableListOf<User>()
        coEvery { userDao.findByEmail("admin@mastermartini.cl") } returns null
        coEvery { userDao.findByEmail("instructor@mastermartini.cl") } returns UserSeed.cuentas[1]
        coEvery { userDao.insert(capture(insertados)) } returns 1L

        UserSeed.sembrar(userDao, profileDao)

        assertTrue(insertados.single().email == "admin@mastermartini.cl")
        assertTrue(PasswordHasher.verify("Admin1234", insertados.single().password))
        coVerify(exactly = 1) { profileDao.upsert(any()) }
    }
}
