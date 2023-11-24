package com.example.myhungrystudent;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

@Dao
public interface RecetteDAO {
    @Query("DELETE FROM Recette")
    void deleteAll();

    @Insert
    void ajouter(Recette recette);

    @Query ("SELECT * FROM Recette WHERE nomr = :nom LIMIT 1")
    Recette getRecetteByNom(String nom);
    //Requete SQL activité RecetteIndividuelle

    @Query ("SELECT * FROM Recette")
    List<Recette> getAllRecettes();

    @Query ("SELECT * FROM Recette " +
            "WHERE (ingredient1 IN (:listeProduits) AND " +
            "ingredient2 IN (:listeProduits) AND " +
            "ingredient3 IN (:listeProduits)) " +
            "LIMIT 10")
    List<Recette> getAllRecettesWithIngredients(ArrayList<String> listeProduits);
    //Requete SQL activité TrouverRecette

    @Query ("SELECT * FROM Recette ORDER BY RANDOM() LIMIT 1")
    Recette getRecetteHasard();
    //Requete SQL activité RecetteHasard
}
