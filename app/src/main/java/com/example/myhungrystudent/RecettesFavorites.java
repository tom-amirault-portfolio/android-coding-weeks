package com.example.myhungrystudent;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;

public class RecettesFavorites extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_recettes_favorites);

        Intent page_recettes_favorites = getIntent();
        //String nom_recette = page_recettes_favorites.getStringExtra("nomr");
        //String url = page_recettes_favorites.getStringExtra("url");
    }
}