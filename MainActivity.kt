package com.example.sportsapp

import android.os.Bundle
import android.webkit.WebView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val webView = WebView(this)
        webView.settings.javaScriptEnabled = true
        webView.settings.domStorageEnabled = true // เปิดให้บันทึกข้อมูลในเครื่องได้
        webView.loadUrl("file:///android_asset/index.html")
        setContentView(webView)
    }
}
