package com.sajjad_sohrabi.niopdcstreamliner.data.api

import retrofit2.http.GET

interface JavaScriptService {
    @GET("niopdcinteractions.js")
    suspend fun getJavaScriptFile(): String
} 