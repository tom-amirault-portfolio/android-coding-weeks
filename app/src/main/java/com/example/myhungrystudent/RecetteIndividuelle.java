package com.example.myhungrystudent;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;

import java.util.ArrayList;

public class RecetteIndividuelle extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recette_individuelle);

        Intent aller_page_recettecherchée = getIntent();
        String lien_recette = aller_page_recettecherchée.getStringExtra("lien_recettecherchée");

        WebView maWebView = findViewById(R.id.mawebview);
        maWebView.setWebViewClient(new WebViewClient());
        maWebView.loadUrl(lien_recette);

    }
}