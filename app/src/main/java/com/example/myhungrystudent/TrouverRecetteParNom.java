package com.example.myhungrystudent;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Vector;

public class TrouverRecetteParNom extends AppCompatActivity {

    Button entrez_recette;
    Button rechercher_recette;
    EditText recette_cherchée;
    private DatabaseGastronomiqueOperations udo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trouver_recette_par_nom);

        udo = new DatabaseGastronomiqueOperations(this);

        Intent aller_page_parnom = getIntent();

        recette_cherchée = findViewById(R.id.nom_recetteID);
    }

    public void BoutonRetourParNom(View view) {
        Intent retour_page_parnom = new Intent();
        retour_page_parnom.setClass(this, TrouverRecette.class);
        startActivity(retour_page_parnom);
    }

    public void passer_a_recette(View view) {

        String nom_recette = recette_cherchée.getText().toString();
        Recette recette_recherchée = udo.recetteDAO.getRecetteByNom(nom_recette);
        String lienrecette = recette_recherchée.getLien();


        Intent aller_page_recettecherchée = new Intent();
        aller_page_recettecherchée.setClass(this, RecetteIndividuelle.class);
        aller_page_recettecherchée.putExtra("lien_recettecherchée", lienrecette);
        startActivity(aller_page_recettecherchée);
    }
}