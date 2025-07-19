package com.sajjad_sohrabi.niopdcstreamliner

import com.sajjad_sohrabi.niopdcstreamliner.data.api.JavaScriptService
import com.sajjad_sohrabi.niopdcstreamliner.data.repository.JavaScriptRepository
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import org.mockito.Mock
import org.mockito.Mockito.`when`
import org.mockito.MockitoAnnotations

class JavaScriptRepositoryTest {

    @Mock
    private lateinit var javaScriptService: JavaScriptService

    private lateinit var repository: JavaScriptRepository

    @Before
    fun setup() {
        MockitoAnnotations.openMocks(this)
        repository = JavaScriptRepository(javaScriptService)
    }

    @Test
    fun `fetchJavaScript returns success when service call succeeds`() = runTest {
        // Given
        val expectedJsContent = "console.log('test');"
        `when`(javaScriptService.getJavaScriptFile()).thenReturn(expectedJsContent)

        // When
        val result = repository.fetchJavaScript()

        // Then
        assertTrue(result.isSuccess)
        assertEquals(expectedJsContent, result.getOrNull())
    }

    @Test
    fun `fetchJavaScript returns failure when service call throws exception`() = runTest {
        // Given
        val expectedException = RuntimeException("Network error")
        `when`(javaScriptService.getJavaScriptFile()).thenThrow(expectedException)

        // When
        val result = repository.fetchJavaScript()

        // Then
        assertTrue(result.isFailure)
        assertEquals(expectedException, result.exceptionOrNull())
    }
} 