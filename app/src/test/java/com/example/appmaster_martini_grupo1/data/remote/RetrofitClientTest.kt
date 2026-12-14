package com.example.appmaster_martini_grupo1.data.remote

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class RetrofitClientTest {

    @Test
    fun las_apis_externas_y_el_backend_se_crean_por_separado() {
        assertNotNull(ApisExternas.climaApi)
        assertNotNull(ApisExternas.contactoApi)
        assertNotNull(BackendClient.contentApi)
    }

    @Test
    fun las_externas_usan_https_y_el_backend_es_local() {
        assertTrue(ApisExternas.BASE_URL_CLIMA.startsWith("https://"))
        assertTrue(ApisExternas.BASE_URL_CONTACTO.startsWith("https://"))
        assertEquals("http://10.0.2.2:8080/", RetrofitClient.crear(BackendClient.BASE_URL).baseUrl().toString())
    }
}
