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
    Vector<String> produits;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        produits = new Vector<>();
        produits.add("poulet");

        udo = new DatabaseGastronomiqueOperations(this);

        //produits = new Vector<>();
        //produits.add("poulet");
        Recette recette1 = new Recette("boeuf", 15,50,5,"lien1","boeuf","eau","carottes");
        udo.ajouter(recette1);
        Recette recette2 = new Recette("poulet",10, 45,4,"lien2","poulet","eau","haricots");
        udo.ajouter(recette2);

        Recette recette_choisie = udo.recetteDAO.getRecetteByNom("poulet");
        ArrayList<Recette> liste_choisie = (ArrayList) udo.recetteDAO.getAllRecettes();

        Recette recette_poulet = udo.recetteDAO.getRecettesAvecProduits(produits);

        for (int i = 0 ; i<liste_choisie.size() ; i++) {
            Toast.makeText(getApplicationContext(),liste_choisie.get(i).getNomr(),Toast.LENGTH_SHORT).show();
            Log.d("bdd",liste_choisie.get(i).getNomr());
        }
    }

    private int getDuree(String nom) throws CodeSecretInconnuException {
        Recette recette = udo.getRecetteByNom(nom);
        return recette.getDuree();
    }

    public void test(View view) {
        String nom_recette = udo.recetteDAO.getRecettesAvecProduits(produits).getNomr();
        Toast.makeText(getApplicationContext(), nom_recette, Toast.LENGTH_SHORT).show();
    }

    public void AccederEcranAccueil(View view) {
        Intent page_ecran_accueil = new Intent();
        page_ecran_accueil.setClass(this, EcranAccueil.class);
        startActivity(page_ecran_accueil);
    }
}