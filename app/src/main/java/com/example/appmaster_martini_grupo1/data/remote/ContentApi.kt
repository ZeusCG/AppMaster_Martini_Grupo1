package com.example.appmaster_martini_grupo1.data.remote

import com.example.appmaster_martini_grupo1.data.local.ContentEntity
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ContentApi {

    @GET("api/contents")
    suspend fun getAll(): List<ContentEntity>

    @POST("api/contents")
    suspend fun create(@Body content: ContentEntity): ContentEntity

    @PUT("api/contents/{id}")
    suspend fun update(@Path("id") id: String, @Body content: ContentEntity): ContentEntity

    @DELETE("api/contents/{id}")
    suspend fun delete(@Path("id") id: String)
}
