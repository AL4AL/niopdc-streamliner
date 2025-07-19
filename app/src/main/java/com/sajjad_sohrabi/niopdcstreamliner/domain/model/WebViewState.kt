package com.sajjad_sohrabi.niopdcstreamliner.domain.model

data class WebViewState(
    val isLoading: Boolean = false,
    val url: String = "https://example.com/",
    val isPageLoaded: Boolean = false,
    val javaScript: String? = null,
    val error: String? = null
)

data class AppState(
    val inputText: String = "",
    val webViewState: WebViewState = WebViewState()
) 