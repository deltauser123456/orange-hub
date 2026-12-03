package com.orangegames.app

import android.app.Activity
import android.os.Bundle
import android.view.ViewGroup
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.TextView
import android.graphics.Color

class MainActivity : Activity() {
    private var web: WebView? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        try {
            val browser = WebView(applicationContext)
            browser.layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.MATCH_PARENT
            )
            browser.settings.apply {
                javaScriptEnabled = true
                domStorageEnabled = true
                allowFileAccess = true
                allowContentAccess = true
                javaScriptCanOpenWindowsAutomatically = false
                setSupportMultipleWindows(false)
            }
            browser.webViewClient = WebViewClient()
            browser.webChromeClient = WebChromeClient()
            web = browser
            setContentView(browser)
            browser.loadUrl("file:///android_asset/index.html")
        } catch (error: Throwable) {
            val message = TextView(this).apply {
                text = "OrangeGames could not start the game screen.\n\nPlease update Android System WebView or Chrome, then try again.\n\nDetails: ${error.javaClass.simpleName}: ${error.message ?: "Unknown error"}"
                textSize = 16f
                setTextColor(Color.WHITE)
                setBackgroundColor(Color.rgb(20, 20, 24))
                setPadding(32, 48, 32, 32)
            }
            setContentView(message)
        }
    }

    override fun onDestroy() {
        web?.apply {
            stopLoading()
            loadUrl("about:blank")
            removeAllViews()
            destroy()
        }
        web = null
        super.onDestroy()
    }

    @Deprecated("Deprecated in Android API")
    override fun onBackPressed() {
        val browser = web
        if (browser != null && browser.canGoBack()) browser.goBack()
        else super.onBackPressed()
    }
}
