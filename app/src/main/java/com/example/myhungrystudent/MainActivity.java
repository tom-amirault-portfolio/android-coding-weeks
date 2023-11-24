package com.example.myhungrystudent;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

public class MainActivity extends AppCompatActivity {

    private DatabaseGastronomiqueOperations udo;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        udo = new DatabaseGastronomiqueOperations(this);

        //Ajout des recettes à la base de données dans la page de chargement
        Recette recette1 = new Recette("boeuf", 15,50,5,"lien1","boeuf","eau","carottes");
        udo.ajouter(recette1);
        Recette recette2 = new Recette("poulet",10, 45,4,"lien2","poulet","eau","haricots");
        udo.ajouter(recette2);
        Recette recette3 = new Recette("poulet au curry", 15, 60 , 3, "https://www.marmiton.org/recettes/recette_poulet-au-curry_19786.aspx", "poulet", "pate de curry", "oignons");
        udo.ajouter(recette3);
        Recette recette4 = new Recette ("salade de poulet",20 , 40 , 2, "https://www.marmiton.org/recettes/recette_salade-de-poulet-a-la-vietnamienne_14330.aspx", "poulet", "choux", "vinaigre de riz");
        udo.ajouter(recette4 );
        Recette recette5 = new Recette ("poulet à la moutarde",20 , 40 , 2, "https://www.marmiton.org/recettes/recette_poulet-a-la-moutarde-a-l-estragon-et-aux-champignons_19374.aspx", "poulet", "moutarde", "champignons");
        udo.ajouter(recette5);
        Recette recette6 = new Recette ("poulet teryaki",10 , 40 , 1, "https://www.marmiton.org/recettes/recette_poulet-teriyaki_82647.aspx", "poulet", "soja", "sake");
        udo.ajouter(recette6);
        Recette recette7 = new Recette("wrap au poulet", 20 , 45, 2, "https://www.marmiton.org/recettes/recette_wraps-poulet-crudites_345629.aspx" , "poulet", "tortillas", "tomates");
        udo.ajouter(recette7);
    }

    public void AccederEcranAccueil(View view) {
        Intent page_ecran_accueil = new Intent();
        page_ecran_accueil.setClass(this, EcranAccueil.class);
        startActivity(page_ecran_accueil);
    }
}