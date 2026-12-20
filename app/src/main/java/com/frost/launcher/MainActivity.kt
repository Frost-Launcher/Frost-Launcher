package com.frost.launcher

import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import com.frost.launcher.ui.FrostLauncherScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            var microsoftLoginUrl by remember { mutableStateOf<String?>(null) }

            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background
            ) {
                if (microsoftLoginUrl != null) {
                    AndroidView(
                        factory = { context ->
                            WebView(context).apply {
                                settings.javaScriptEnabled = true
                                webViewClient = object : WebViewClient() {
                                    override fun onPageFinished(view: WebView?, url: String?) {
                                        if (url != null && url.contains("code=")) {
                                            microsoftLoginUrl = null
                                            Toast.makeText(
                                                context,
                                                "Microsoft girişi tamamlandı!",
                                                Toast.LENGTH_SHORT
                                            ).show()
                                        }
                                    }
                                }
                                loadUrl(microsoftLoginUrl!!)
                            }
                        },
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    FrostLauncherScreen(
                        onLaunchGame = { account, version, loader, ramMb ->
                            Toast.makeText(
                                this,
                                "${account.username} için $version ($loader - ${ramMb}MB) başlatılıyor...",
                                Toast.LENGTH_LONG
                            ).show()
                        },
                        onOpenMicrosoftWebView = { url ->
                            microsoftLoginUrl = url
                        }
                    )
                }
            }
        }
    }
}
