package com.sajjad_sohrabi.niopdcstreamliner.presentation.components

import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import com.sajjad_sohrabi.niopdcstreamliner.presentation.viewmodel.MainViewModel

@Composable
fun WebViewComposable(
    modifier: Modifier = Modifier,
    viewModel: MainViewModel
) {
    AndroidView(
        modifier = modifier,
        factory = { context ->
            WebView(context).apply {
                settings.javaScriptEnabled = true
                settings.domStorageEnabled = true
                settings.allowFileAccess = true
                settings.allowContentAccess = true
                
                webViewClient = object : WebViewClient() {
                    override fun onPageFinished(view: WebView?, url: String?) {
                        super.onPageFinished(view, url)
                        viewModel.onPageFinished()
                    }

                    override fun onReceivedError(
                        view: WebView?,
                        errorCode: Int,
                        description: String?,
                        failingUrl: String?
                    ) {
                        super.onReceivedError(view, errorCode, description, failingUrl)
                        viewModel.onPageError(description ?: "Unknown error")
                    }
                }
                
                viewModel.setWebView(this)
            }
        },
        update = { webView ->
            // Update logic if needed
        }
    )
} 