package com.example.myhungrystudent;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;

import java.util.ArrayList;

public class ListeRecettesParIngredients extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_liste_recettes_par_ingredients);

        Intent aller_page_listerecettes_paringredients = getIntent();
        ArrayList<String> ingredients = aller_page_listerecettes_paringredients.getStringArrayListExtra("liste_ingredients_dispo");
    }
}