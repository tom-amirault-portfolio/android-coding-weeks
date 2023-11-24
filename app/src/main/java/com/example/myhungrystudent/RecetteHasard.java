package com.example.myhungrystudent;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;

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
    }
}