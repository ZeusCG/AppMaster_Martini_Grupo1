package com.example.appmaster_martini_grupo1.data.remote

object ApisExternas {

    const val BASE_URL_CLIMA = "https://api.open-meteo.com/"
    const val BASE_URL_CONTACTO = "https://jsonplaceholder.typicode.com/"

    val climaApi: ClimaApi = RetrofitClient.crear(BASE_URL_CLIMA).create(ClimaApi::class.java)
    val contactoApi: ContactoApi = RetrofitClient.crear(BASE_URL_CONTACTO).create(ContactoApi::class.java)
}
