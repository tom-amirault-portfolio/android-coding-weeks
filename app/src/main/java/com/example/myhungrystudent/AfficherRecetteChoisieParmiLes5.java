package com.example.myhungrystudent;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class AfficherRecetteChoisieParmiLes5 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_afficher_recette_choisie_parmi_les5);

        Intent aller_recettechoisie_sur5 = getIntent();
        String lien_recettechoisie = aller_recettechoisie_sur5.getStringExtra("lien_choisie_sur5");

        WebView maWebView = findViewById(R.id.mawebview1);
        maWebView.setWebViewClient(new WebViewClient());
        maWebView.loadUrl(lien_recettechoisie);
    }
}