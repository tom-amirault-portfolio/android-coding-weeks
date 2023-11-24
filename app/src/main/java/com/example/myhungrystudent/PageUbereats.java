package com.example.myhungrystudent;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class PageUbereats extends AppCompatActivity {

    public class FinActivity extends AppCompatActivity {


        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_page_ubereats);

            String url = "https://www.ubereats.com/fr";
            WebView maWebView = findViewById(R.id.maweb);
            maWebView.setWebViewClient(new WebViewClient());
            maWebView.loadUrl(url);


            Intent page_ubereats = getIntent();

        }
    }
}