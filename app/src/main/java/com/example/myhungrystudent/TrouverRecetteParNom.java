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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_trouver_recette_par_nom);

        Intent aller_page_parnom = getIntent();
    }

    public void BoutonRetourParNom(View view) {
        Intent retour_page_parnom = new Intent();
        retour_page_parnom.setClass(this, TrouverRecette.class);
        startActivity(retour_page_parnom);
    }
}