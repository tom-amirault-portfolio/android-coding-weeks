package com.example.myhungrystudent;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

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

    @Query ("SELECT * FROM Recette")
    List<Recette> getAllRecettes();

    @Query ("SELECT * FROM Recette WHERE NOT EXISTS (SELECT 1 FROM Recette WHERE (ingredient1 NOT IN (:listeProduits)) or (ingredient2 NOT IN (:listeProduits)) or (ingredient3 NOT IN (:listeProduits))) LIMIT 1")
    Recette getRecettesAvecProduits(Vector<String> listeProduits);
    //Requete SQL activité TrouverRecette

    @Query ("SELECT * FROM Recette LIMIT 1")
    Recette getRecetteHasard();
    //Requete SQL activité RecetteHasard
}
