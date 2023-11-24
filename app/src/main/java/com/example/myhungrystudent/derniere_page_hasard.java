package com.example.myhungrystudent;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class derniere_page_hasard extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_derniere_page_hasard);

        Intent vers_derniere_page_hasard = getIntent() ;
        String url = vers_derniere_page_hasard.getStringExtra("url") ;

        //affichage du site
        WebView maWebView = findViewById(R.id.mawebv);
        maWebView.setWebViewClient(new WebViewClient());
        maWebView.loadUrl(url);

    }
}