package com.sajjad_sohrabi.niopdcstreamliner.presentation.viewmodel

import android.webkit.WebView
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sajjad_sohrabi.niopdcstreamliner.data.repository.JavaScriptRepository
import com.sajjad_sohrabi.niopdcstreamliner.domain.model.AppState
import com.sajjad_sohrabi.niopdcstreamliner.domain.model.WebViewState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val javaScriptRepository: JavaScriptRepository
) : ViewModel() {

    private val _appState = MutableStateFlow(AppState())
    val appState: StateFlow<AppState> = _appState.asStateFlow()

    private var webView: WebView? = null

    fun setWebView(webView: WebView) {
        this.webView = webView
    }

    fun updateInputText(text: String) {
        _appState.value = _appState.value.copy(inputText = text)
    }

    fun loadWebPage() {
        _appState.value = _appState.value.copy(
            webViewState = _appState.value.webViewState.copy(
                isLoading = true,
                error = null
            )
        )
        webView?.loadUrl(_appState.value.webViewState.url)
    }

    fun onPageFinished() {
        _appState.value = _appState.value.copy(
            webViewState = _appState.value.webViewState.copy(
                isLoading = false,
                isPageLoaded = true
            )
        )
        // Automatically fetch and execute JavaScript after page loads
        fetchAndExecuteJavaScript()
    }

    fun onPageError(error: String) {
        _appState.value = _appState.value.copy(
            webViewState = _appState.value.webViewState.copy(
                isLoading = false,
                error = error
            )
        )
    }

    private fun fetchAndExecuteJavaScript() {
        viewModelScope.launch {
            javaScriptRepository.fetchJavaScript()
                .onSuccess { jsContent ->
                    _appState.value = _appState.value.copy(
                        webViewState = _appState.value.webViewState.copy(
                            javaScript = jsContent,
                            error = null
                        )
                    )
                    executeJavaScript(jsContent)
                }
                .onFailure { exception ->
                    _appState.value = _appState.value.copy(
                        webViewState = _appState.value.webViewState.copy(
                            error = "Failed to fetch JavaScript: ${exception.message}"
                        )
                    )
                }
        }
    }

    private fun executeJavaScript(jsCode: String) {
        webView?.evaluateJavascript(jsCode) { result ->
            // Optional: Handle JavaScript execution result
        }
    }

    fun manualRefreshJavaScript() {
        if (_appState.value.webViewState.isPageLoaded) {
            fetchAndExecuteJavaScript()
        }
    }
} 