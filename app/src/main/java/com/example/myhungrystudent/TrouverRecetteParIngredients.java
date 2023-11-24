package com.example.myhungrystudent;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

public class TrouverRecetteParIngredients extends AppCompatActivity {
    ArrayList<String> ingredients;
    Button entrez_ingredient;
    Button rechercher_recettes;
    EditText nouveau_ingredient;
    LinearLayout ll;
    String ingredient;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trouver_recette_par_ingredients);

        Intent aller_page_paringredients = getIntent();

        //Initialisation des ingrédients disponibles
        ingredients = new ArrayList<String>();

        //Références aux Views du Layout
        nouveau_ingredient = findViewById(R.id.nouveau_ingredientID);
        ll = findViewById(R.id.llID);
    }

    public void BoutonRetourParIngredients(View view) {
        Intent retour_page_paringredients = new Intent();
        retour_page_paringredients.setClass(this, TrouverRecette.class);
        startActivity(retour_page_paringredients);
    }

    public void enregistrer_ingredient(View view) {
        ingredient = nouveau_ingredient.getText().toString();
        ingredients.add(ingredient);

        //Affichage du nouvel ingrédient
        LinearLayout ll_intermediaire = new LinearLayout(this);
        ll_intermediaire.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        ));
        ll_intermediaire.setOrientation(LinearLayout.HORIZONTAL);

        TextView t = new TextView(this);
        t.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        ));
        t.setText(ingredient);
        ll_intermediaire.addView(t);

        Button bouton_supp = new Button(this);
        bouton_supp.setLayoutParams(new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        ));
        bouton_supp.setText("X");
        bouton_supp.setBackgroundColor(Color.RED);
        ll_intermediaire.addView(bouton_supp);

        ll.addView(ll_intermediaire);
    }

    public void passer_aux_recettes(View view) {

        Intent aller_page_listerecettes_paringredients = new Intent();
        aller_page_listerecettes_paringredients.setClass(this, ListeRecettesParIngredients.class);
        aller_page_listerecettes_paringredients.putStringArrayListExtra("liste_ingredients_dispo", ingredients);
        startActivity(aller_page_listerecettes_paringredients);
    }
}