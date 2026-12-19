package com.manuxit.senmax

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.webkit.JavascriptInterface
import android.webkit.WebView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        val w = WebView(this)
        w.settings.javaScriptEnabled = true
        w.settings.domStorageEnabled = true
        w.setBackgroundColor(0xFF0A0A0F.toInt())
        w.addJavascriptInterface(Bridge(), "Android")
        w.loadUrl("file:///android_asset/index.html")
        setContentView(w)
    }

    inner class Bridge {
        @JavascriptInterface
        fun isInstalled(p: String): Boolean = packageManager.getLaunchIntentForPackage(p) != null

        @JavascriptInterface
        fun launch(p: String): Boolean {
            val i = packageManager.getLaunchIntentForPackage(p) ?: return false
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(i)
            return true
        }

        @JavascriptInterface
        fun openStore(p: String) {
            val i = Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=$p"))
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            startActivity(i)
        }
    }
}
