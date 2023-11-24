package com.example.myhungrystudent;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

public class ListeRecettesParIngredients extends AppCompatActivity {

    private DatabaseGastronomiqueOperations udo;
    Button Bouton1,Bouton2,Bouton3,Bouton4,Bouton5;
    String lien1,lien2,lien3,lien4,lien5;
    Intent aller_recettechoisie_sur5;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_liste_recettes_par_ingredients);

        udo = new DatabaseGastronomiqueOperations(this);

        //Références des boutons
        Bouton1 = findViewById(R.id.bouton1);
        Bouton2 = findViewById(R.id.bouton2);
        Bouton3 = findViewById(R.id.bouton3);
        Bouton4 = findViewById(R.id.bouton4);
        Bouton5 = findViewById(R.id.bouton5);

        //Récupération des ingrédients validés
        Intent aller_page_listerecettes_paringredients = getIntent();
        ArrayList<String> ingredients = aller_page_listerecettes_paringredients.getStringArrayListExtra("liste_ingredients_dispo");

        // ArrayList de maximum 10 recettes ayant pour ingredients au moins 3 éléments de la liste liste_recettes_par_ingredients
        ArrayList<Recette> liste_recettes_par_ingredients = (ArrayList) udo.recetteDAO.getAllRecettesWithIngredients(ingredients);

        Bouton1.setText(liste_recettes_par_ingredients.get(0).getNomr());
        Bouton2.setText(liste_recettes_par_ingredients.get(1).getNomr());
        Bouton3.setText(liste_recettes_par_ingredients.get(2).getNomr());
        Bouton4.setText(liste_recettes_par_ingredients.get(3).getNomr());
        Bouton5.setText(liste_recettes_par_ingredients.get(4).getNomr());

        lien1 =liste_recettes_par_ingredients.get(0).getLien();
        lien2 =liste_recettes_par_ingredients.get(1).getLien();
        lien3 =liste_recettes_par_ingredients.get(2).getLien();
        lien4 =liste_recettes_par_ingredients.get(3).getLien();
        lien5 =liste_recettes_par_ingredients.get(4).getLien();

        aller_recettechoisie_sur5 = new Intent();
        }

    public void ChoixRecette1(View view) {
        aller_recettechoisie_sur5.setClass(this, AfficherRecetteChoisieParmiLes5.class);
        aller_recettechoisie_sur5.putExtra("lien_choisie_sur5", lien1);
        startActivity(aller_recettechoisie_sur5);
    }
    public void ChoixRecette2(View view) {
        aller_recettechoisie_sur5.setClass(this, AfficherRecetteChoisieParmiLes5.class);
        aller_recettechoisie_sur5.putExtra("lien_choisie_sur5", lien2);
        startActivity(aller_recettechoisie_sur5);
    }
    public void ChoixRecette3(View view) {
        aller_recettechoisie_sur5.setClass(this, AfficherRecetteChoisieParmiLes5.class);
        aller_recettechoisie_sur5.putExtra("lien_choisie_sur5", lien3);
        startActivity(aller_recettechoisie_sur5);
    }
    public void ChoixRecette4(View view) {
        aller_recettechoisie_sur5.setClass(this, AfficherRecetteChoisieParmiLes5.class);
        aller_recettechoisie_sur5.putExtra("lien_choisie_sur5", lien4);
        startActivity(aller_recettechoisie_sur5);
    }
    public void ChoixRecette5(View view) {
        aller_recettechoisie_sur5.setClass(this, AfficherRecetteChoisieParmiLes5.class);
        aller_recettechoisie_sur5.putExtra("lien_choisie_sur5", lien5);
        startActivity(aller_recettechoisie_sur5);
    }
}