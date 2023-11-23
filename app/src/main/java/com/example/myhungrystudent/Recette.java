package com.example.myhungrystudent;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "Recette")
public class Recette {
    @ColumnInfo(name = "id")
    @PrimaryKey(autoGenerate = true)
    @NonNull
    private int id;
    @ColumnInfo(name = "nomr")
    @NonNull
    private String nomr;
    @ColumnInfo(name = "prix")
    @NonNull
    private int prix;
    @ColumnInfo(name = "duree")
    @NonNull
    private int duree;
    @ColumnInfo(name = "difficulte")
    @NonNull
    private int difficulte;
    @ColumnInfo(name = "lien")
    @NonNull
    private String lien;
    @ColumnInfo(name = "ingredient1")
    @NonNull
    private String ingredient1;

    @ColumnInfo(name = "ingredient2")
    @NonNull
    private String ingredient2;

    @ColumnInfo(name = "ingredient3")
    @NonNull
    private String ingredient3;

    public int getPrix() {
        return prix;
    }

    public void setPrix(int prix) {
        this.prix = prix;
    }

    @NonNull
    public String getLien() {
        return lien;
    }

    public void setLien(@NonNull String lien) {
        this.lien = lien;
    }

    @NonNull
    public String getNomr() {
        return nomr;
    }

    public void setNomr(@NonNull String nomr) {
        this.nomr = nomr;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getDuree() {
        return duree;
    }

    public void setDuree(int duree) {
        this.duree = duree;
    }

    public int getDifficulte() {
        return difficulte;
    }

    public void setDifficulte(int difficulte) {
        this.difficulte = difficulte;
    }

    @NonNull
    public String getIngredient1() {
        return ingredient1;
    }

    public void setIngredient1(@NonNull String ingredient1) {
        this.ingredient1 = ingredient1;
    }

    @NonNull
    public String getIngredient2() {
        return ingredient2;
    }

    public void setIngredient2(@NonNull String ingredient2) {
        this.ingredient2 = ingredient2;
    }

    @NonNull
    public String getIngredient3() {
        return ingredient3;
    }

    public void setIngredient3(@NonNull String ingredient3) {
        this.ingredient3 = ingredient3;
    }

    public Recette(String nomr, int prix, int duree, int difficulte, String lien, String ingredient1, String ingredient2, String ingredient3) {
        this.nomr = nomr;
        this.duree = duree;
        this.prix = prix;
        this.lien = lien;
        this.difficulte = difficulte;

        this.ingredient1 = ingredient1;
        this.ingredient2 = ingredient2;
        this.ingredient3 = ingredient3;
    }
}
