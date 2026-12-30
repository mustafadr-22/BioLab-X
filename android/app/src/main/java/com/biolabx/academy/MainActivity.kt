package com.biolabx.academy

import android.app.Activity
import android.app.DownloadManager
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.net.Uri
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.Environment
import android.view.Gravity
import android.view.View
import android.view.WindowManager
import android.webkit.CookieManager
import android.webkit.DownloadListener
import android.webkit.WebChromeClient
import android.webkit.WebResourceError
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private lateinit var webView: WebView
    private lateinit var progress: ProgressBar
    private lateinit var loadingPanel: LinearLayout
    private lateinit var statusText: TextView
    private lateinit var retryButton: Button
    private val handler = Handler(Looper.getMainLooper())
    private val homeUrl = "https://mustafadr-22.github.io/BioLab-X/?from=android&app_build=108"
    private val loadTimeout = Runnable { showLoadError("استغرق تحميل المنصة وقتاً أطول من المعتاد. تحقق من الإنترنت ثم أعد المحاولة.") }

    @Suppress("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(7, 26, 43)
        window.navigationBarColor = Color.rgb(7, 26, 43)
        window.setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE)

        val root = FrameLayout(this).apply { setBackgroundColor(Color.rgb(7, 26, 43)) }
        webView = WebView(this).apply {
            visibility = View.INVISIBLE
            setBackgroundColor(Color.rgb(7, 21, 34))
            setLayerType(View.LAYER_TYPE_HARDWARE, null)
        }
        progress = ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal).apply {
            max = 100
            progressTintList = android.content.res.ColorStateList.valueOf(Color.rgb(40, 205, 183))
        }
        loadingPanel = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dp(28), dp(32), dp(28), dp(32))
            setBackgroundColor(Color.rgb(7, 26, 43))
        }
        val brand = TextView(this).apply {
            text = "BioLab X"
            textSize = 32f
            setTextColor(Color.WHITE)
            typeface = Typeface.create("sans-serif", Typeface.BOLD)
            gravity = Gravity.CENTER
        }
        val subtitle = TextView(this).apply {
            text = "VIRTUAL MEDICAL LAB"
            textSize = 11f
            letterSpacing = 0.22f
            setTextColor(Color.rgb(40, 205, 183))
            gravity = Gravity.CENTER
        }
        statusText = TextView(this).apply {
            text = "جاري تجهيز المختبر..."
            textSize = 15f
            setTextColor(Color.rgb(220, 232, 239))
            gravity = Gravity.CENTER
        }
        val spinner = ProgressBar(this).apply {
            indeterminateTintList = android.content.res.ColorStateList.valueOf(Color.rgb(40, 205, 183))
        }
        retryButton = Button(this).apply {
            text = "إعادة المحاولة"
            visibility = View.GONE
            setOnClickListener { loadPlatform() }
        }
        loadingPanel.addView(brand, LinearLayout.LayoutParams(-1, -2))
        loadingPanel.addView(subtitle, LinearLayout.LayoutParams(-1, dp(28)))
        loadingPanel.addView(spinner, LinearLayout.LayoutParams(dp(44), dp(44)).apply {
            gravity = Gravity.CENTER
            topMargin = dp(28)
            bottomMargin = dp(18)
        })
        loadingPanel.addView(statusText, LinearLayout.LayoutParams(-1, -2))
        loadingPanel.addView(retryButton, LinearLayout.LayoutParams(-1, -2).apply {
            topMargin = dp(18)
        })
        root.addView(webView, FrameLayout.LayoutParams(-1, -1))
        root.addView(loadingPanel, FrameLayout.LayoutParams(-1, -1))
        root.addView(progress, FrameLayout.LayoutParams(-1, dp(3), Gravity.TOP))
        setContentView(root)

        CookieManager.getInstance().setAcceptCookie(true)
        CookieManager.getInstance().setAcceptThirdPartyCookies(webView, true)
        webView.settings.apply {
            javaScriptEnabled = true
            domStorageEnabled = true
            databaseEnabled = true
            loadsImagesAutomatically = true
            mediaPlaybackRequiresUserGesture = false
            useWideViewPort = true
            loadWithOverviewMode = true
            javaScriptCanOpenWindowsAutomatically = true
            setSupportMultipleWindows(false)
            builtInZoomControls = false
            displayZoomControls = false
            allowFileAccess = false
            cacheMode = android.webkit.WebSettings.LOAD_NO_CACHE
        }
        webView.webChromeClient = object : WebChromeClient() {
            override fun onConsoleMessage(message: android.webkit.ConsoleMessage): Boolean {
                if (message.messageLevel() == android.webkit.ConsoleMessage.MessageLevel.ERROR) {
                    android.util.Log.e("BioLabWeb", message.message() + " @" + message.lineNumber())
                }
                return true
            }
            override fun onProgressChanged(view: WebView?, newProgress: Int) {
                progress.progress = newProgress
                progress.visibility = if (newProgress >= 100) View.GONE else View.VISIBLE
            }
        }
        webView.webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(view: WebView, request: WebResourceRequest): Boolean {
                val uri = request.url
                if (uri.scheme == "http" || uri.scheme == "https") return false
                return try {
                    startActivity(Intent(Intent.ACTION_VIEW, uri))
                    true
                } catch (_: Exception) {
                    Toast.makeText(this@MainActivity, "تعذر فتح الرابط", Toast.LENGTH_SHORT).show()
                    true
                }
            }

            override fun onPageFinished(view: WebView, url: String) {
                handler.removeCallbacks(loadTimeout)
                view.evaluateJavascript("(function(){var b=document.body;var l=document.getElementById('blxLanding');return JSON.stringify({ready:document.readyState,body:!!b,text:b?(b.innerText||'').trim().length:0,landing:l?getComputedStyle(l).display:'missing',height:b?b.scrollHeight:0});})()") { result ->
                    val diagnostic = result ?: ""
                    if (diagnostic.contains("\\"body\\":true") && !diagnostic.contains("\\"text\\":0")) {
                        webView.visibility = View.VISIBLE
                        loadingPanel.visibility = View.GONE
                        progress.visibility = View.GONE
                    } else {
                        showLoadError("وصلنا إلى الموقع لكن محتوى الصفحة لم يظهر. اضغط إعادة المحاولة.")
                    }
                }
            }

            override fun onReceivedError(view: WebView, request: WebResourceRequest, error: WebResourceError) {
                if (request.isForMainFrame) {
                    handler.removeCallbacks(loadTimeout)
                    showLoadError("تعذر تحميل BioLab X. افحص اتصال الإنترنت وحاول مرة أخرى.")
                }
            }
        }
        webView.setDownloadListener(DownloadListener { url, userAgent, _, mimeType, _ ->
            try {
                val request = DownloadManager.Request(Uri.parse(url))
                    .setMimeType(mimeType)
                    .addRequestHeader("User-Agent", userAgent)
                    .setTitle("BioLab X download")
                    .setDescription("Downloading file")
                    .setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
                    .setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, "BioLabX-" + System.currentTimeMillis())
                (getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager).enqueue(request)
                Toast.makeText(this, "بدأ تنزيل الملف", Toast.LENGTH_SHORT).show()
            } catch (_: Exception) { Toast.makeText(this, "تعذر تنزيل الملف", Toast.LENGTH_SHORT).show() }
        })
        if (savedInstanceState == null) loadPlatform() else {
            val restored = webView.restoreState(savedInstanceState)
            if (restored == null) loadPlatform() else {
                webView.visibility = View.VISIBLE
                loadingPanel.visibility = View.GONE
            }
        }
    }

    private fun loadPlatform() {
        loadingPanel.visibility = View.VISIBLE
        webView.visibility = View.INVISIBLE
        statusText.text = "جاري الاتصال بمنصة BioLab X..."
        retryButton.visibility = View.GONE
        handler.removeCallbacks(loadTimeout)
        handler.postDelayed(loadTimeout, 25000)
        webView.loadUrl(homeUrl)
    }

    private fun showLoadError(message: String) {
        webView.visibility = View.INVISIBLE
        loadingPanel.visibility = View.VISIBLE
        statusText.text = message
        retryButton.visibility = View.VISIBLE
        progress.visibility = View.GONE
    }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
    @Deprecated("Deprecated in Android API")
    override fun onBackPressed() {
        if (webView.canGoBack()) webView.goBack() else super.onBackPressed()
    }
    override fun onSaveInstanceState(outState: Bundle) {
        webView.saveState(outState)
        super.onSaveInstanceState(outState)
    }
    override fun onDestroy() {
        handler.removeCallbacksAndMessages(null)
        webView.destroy()
        super.onDestroy()
    }
}
