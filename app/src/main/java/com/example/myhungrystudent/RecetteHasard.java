package com.example.myhungrystudent;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class RecetteHasard extends AppCompatActivity {

    private DatabaseGastronomiqueOperations udo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recette_hasard);

        //pour arriver à la page depuis l'écran d'accueil
        Intent page_recette_au_hasard = getIntent();

        udo = new DatabaseGastronomiqueOperations(this);

        //choix de la recette aleatoire à afficher
        Recette recette_aleatoire = udo.recetteDAO.getRecetteHasard();
        String lien_recette_aleatoire = recette_aleatoire.getLien();

        //affichage du site
        WebView maWebView = findViewById(R.id.maweb);
        maWebView.setWebViewClient(new WebViewClient());
        maWebView.loadUrl(lien_recette_aleatoire);
    }

    public void RetourAccueilHasard(View view) {
        Intent page_accueil_hasard = new Intent();
        page_accueil_hasard.setClass(this, EcranAccueil.class);
        startActivity(page_accueil_hasard);
    }
}