package com.example.myhungrystudent;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

public class ListeRecettesParIngredients extends AppCompatActivity {

    private DatabaseGastronomiqueOperations udo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_liste_recettes_par_ingredients);

        Intent aller_page_listerecettes_paringredients = getIntent();
        ArrayList<String> ingredients = aller_page_listerecettes_paringredients.getStringArrayListExtra("liste_ingredients_dispo");

        udo = new DatabaseGastronomiqueOperations(this);

        // ArrayList de maximum 10 recettes ayant pour ingredients au moins 3 éléments de la liste liste_recettes _par_ingredients
        ArrayList<Recette> liste_recettes_par_ingredients = (ArrayList) udo.recetteDAO.getAllRecettesWithIngredients(ingredients);

        for (int i = 0 ; i<liste_recettes_par_ingredients.size() ; i++) {
            Toast.makeText(getApplicationContext(),liste_recettes_par_ingredients.get(i).getNomr(),Toast.LENGTH_SHORT).show();
        }
    }
}