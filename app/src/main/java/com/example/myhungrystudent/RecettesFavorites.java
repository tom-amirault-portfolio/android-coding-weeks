package com.example.myhungrystudent;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

public class RecettesFavorites extends AppCompatActivity {

    private DatabaseGastronomiqueOperations udo ;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recettes_favorites);

        Intent page_recettes_favorites = getIntent();


    }
    public void ajouterbdd(View view){


        EditText et1 = findViewById(R.id.et1);
        EditText et2 = findViewById(R.id.et2);
        EditText et3 = findViewById(R.id.et3);
        EditText et4 = findViewById(R.id.et4);
        EditText et5 = findViewById(R.id.et5);
        EditText et6 = findViewById(R.id.et6);
        EditText et7 = findViewById(R.id.et7);
        EditText et8 = findViewById(R.id.et8);


        String s1 = String.valueOf(et1.getText());
        Integer s2 = Integer.valueOf(et2.getText().length());
        Integer s3 = Integer.valueOf(et3.getText().length());
        Integer s4 = Integer.valueOf(et4.getText().length());
        String s5 = String.valueOf(et5.getText());
        String s6 = String.valueOf(et6.getText());
        String s7 = String.valueOf(et7.getText());
        String s8 = String.valueOf(et8.getText());

        Recette recette = new Recette("boeuf", 15,50,5,"lien1","boeuf","eau","carottes");
        udo.ajouter(recette);
    }
}