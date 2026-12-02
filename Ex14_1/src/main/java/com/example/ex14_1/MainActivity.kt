package com.example.ex14_1

import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.EditText
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    lateinit var edtUrl: EditText
    lateinit var btnGo: ImageButton
    lateinit var btnPrev: ImageButton
    lateinit var btnNext: ImageButton
    lateinit var webView: WebView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        edtUrl = findViewById(R.id.edtUrl)
        btnGo = findViewById(R.id.btnGo)
        btnPrev = findViewById(R.id.btnPrev)
        btnNext = findViewById(R.id.btnNext)
        webView = findViewById(R.id.webView)
        //웹 뷰 설정
        webView.settings.javaScriptEnabled = true
        webView.webViewClient = WebViewClient()
        //이동 버튼
        btnGo.setOnClickListener {
            var url = edtUrl.text.toString().trim()
            if (url.isNotEmpty()) {
                if (!url.startsWith("http://") && !url.startsWith("https://")) {
                    url = "http://$url"
                }
                webView.loadUrl(url)
            }
        }
        //뒤로 가기 버튼
        btnPrev.setOnClickListener {
            if (webView.canGoBack()) {
                webView.goBack()
            }
        }
        //앞으로 가기 버튼
        btnNext.setOnClickListener {
            if (webView.canGoForward()) {
                webView.goForward()
            }
        }
    }
    //실제 기기의 뒤로 가기 버튼 처리
    override fun onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack()
        } else {
            super.onBackPressed()
        }
    }
}
