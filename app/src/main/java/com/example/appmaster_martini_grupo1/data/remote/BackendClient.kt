package com.example.appmaster_martini_grupo1.data.remote

object BackendClient {

    const val BASE_URL = "http://10.0.2.2:8080/"

    val contentApi: ContentApi = RetrofitClient.crear(BASE_URL).create(ContentApi::class.java)
}
