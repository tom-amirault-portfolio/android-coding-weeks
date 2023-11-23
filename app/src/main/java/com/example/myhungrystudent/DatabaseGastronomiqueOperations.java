package com.example.myhungrystudent;

import android.content.Context;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

public class DatabaseGastronomiqueOperations {

    private DatabaseGastronomique DatabaseGastronomique;
    public RecetteDAO recetteDAO;

    public DatabaseGastronomiqueOperations(Context context) {
        DatabaseGastronomique = DatabaseGastronomique.getDatabase(context);
        recetteDAO = DatabaseGastronomique.recetteDAO();
    }
    public void ajouter(Recette u) {
        DatabaseGastronomique.databaseWriteExecutor.execute(() -> {
            recetteDAO.ajouter(u);
        });
    }

    public Recette getRecetteByNom(String nomr) throws CodeSecretInconnuException {
        Future<Recette> resultat = DatabaseGastronomique.databaseWriteExecutor.submit(new Callable<Recette>() {
            @Override
            public Recette call() throws Exception {
                Recette u = recetteDAO.getRecetteByNom(nomr);
                if (u != null) {
                    return u;
                } else {
                    throw new CodeSecretInconnuException("Le truc à mémoriser " + nomr + " n'existe pas.");
                }
            }
        });
        try {
            return resultat.get();
        } catch (ExecutionException e) {
            e.printStackTrace();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        throw new CodeSecretInconnuException("Le truc à mémoriser " + nomr + " n'existe pas.");
    }
}
