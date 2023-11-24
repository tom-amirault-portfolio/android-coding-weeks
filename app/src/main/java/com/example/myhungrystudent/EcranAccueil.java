package com.example.myhungrystudent;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;

public class EcranAccueil extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ecran_accueil);

        MediaPlayer musique;
        musique = MediaPlayer.create(this, R.raw.ratatouilleson);
        musique.start();

        //Accès depuis la page de chargement
        Intent page_ecran_accueil = getIntent();

        //Différents accès retour à la page accueil
        Intent page_accueil_hasard = getIntent();
        Intent retour_page_accueil_de_trouverrecette = getIntent();
    }

    public void AccederPageTrouverRecette(View view) {
        Intent page_trouver_recette = new Intent();
        page_trouver_recette.setClass(this, TrouverRecette.class);
        startActivity(page_trouver_recette);
    }

    public void AccederPageRecettesFavorites(View view) {
        Intent page_recettes_favorites = new Intent();
        page_recettes_favorites.setClass(this, RecettesFavorites.class);
        startActivity(page_recettes_favorites);
    }

    public void AccederRecetteAuHasard(View view) {
        Intent page_recette_au_hasard = new Intent();
        page_recette_au_hasard.setClass(this, RecetteHasard.class);
        startActivity(page_recette_au_hasard);
    }

    public void AccederUbereats(View view) {
        Intent page_ubereats = new Intent();
        page_ubereats.setClass(this, PageUbereats.class);
        startActivity(page_ubereats);
    }


}