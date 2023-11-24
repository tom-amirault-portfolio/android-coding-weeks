package com.example.myhungrystudent;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class TrouverRecette extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trouver_recette);

        Intent page_trouver_recette = getIntent();
        Intent retour_page_parnom = getIntent();
        Intent retour_page_paringredients = getIntent();
    }

    public void PageParNom(View view) {
        Intent aller_page_parnom = new Intent();
        aller_page_parnom.setClass(this, TrouverRecetteParNom.class);
        startActivity(aller_page_parnom);
    }

    public void PageParIngredients(View view) {
        Intent aller_page_paringredients = new Intent();
        aller_page_paringredients.setClass(this, TrouverRecetteParIngredients.class);
        startActivity(aller_page_paringredients);
    }

    public void RetourAccueilTrouverRecette(View view) {
        Intent retour_page_accueil_de_trouverrecette = new Intent();
        retour_page_accueil_de_trouverrecette.setClass(this, EcranAccueil.class);
        startActivity(retour_page_accueil_de_trouverrecette);
    }
}