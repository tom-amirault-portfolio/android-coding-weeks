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
        }

    public void AccederEcranAccueil(View view) {
        Intent page_ecran_accueil = new Intent();
        page_ecran_accueil.setClass(this, EcranAccueil.class);
        startActivity(page_ecran_accueil);
    }
}