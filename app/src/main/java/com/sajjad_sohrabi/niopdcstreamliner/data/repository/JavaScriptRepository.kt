package com.sajjad_sohrabi.niopdcstreamliner.data.repository

import com.sajjad_sohrabi.niopdcstreamliner.data.api.JavaScriptService
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class JavaScriptRepository @Inject constructor(
    private val javaScriptService: JavaScriptService
) {
    suspend fun fetchJavaScript(): Result<String> {
        return try {
            val jsContent = javaScriptService.getJavaScriptFile()
            Result.success(jsContent)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
} 