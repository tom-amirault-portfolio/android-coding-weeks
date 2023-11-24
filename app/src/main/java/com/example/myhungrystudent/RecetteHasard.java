package com.example.myhungrystudent;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.TextView;

public class RecetteHasard extends AppCompatActivity {

    private DatabaseGastronomiqueOperations udo;
    private Recette recette_aleatoire ;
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

        TextView tv1 = findViewById(R.id.tv1) ;
        TextView tv2 = findViewById(R.id.tv2) ;
        TextView tv3 = findViewById(R.id.tv3) ;
        TextView tv4 = findViewById(R.id.tv4) ;

        tv1.setText(recette_aleatoire.getNomr()) ;
        tv2.setText("Durée : " + recette_aleatoire.getDuree()) ;
        tv3.setText("Prix : " + recette_aleatoire.getPrix()) ;
        tv4.setText("Difficulté : " + recette_aleatoire.getDifficulte()+"/5");



    }

    public void RetourAccueilHasard(View view) {
        Intent page_accueil_hasard = new Intent();
        page_accueil_hasard.setClass(this, EcranAccueil.class);
        startActivity(page_accueil_hasard);

    }

    public void AccederRecette(View view){
        String lien = recette_aleatoire.getLien() ;

        Intent vers_derniere_page_hasard = new Intent();
        vers_derniere_page_hasard.setClass(this, derniere_page_hasard.class);
        vers_derniere_page_hasard.putExtra("url", lien);
        startActivity(vers_derniere_page_hasard);
    }
}