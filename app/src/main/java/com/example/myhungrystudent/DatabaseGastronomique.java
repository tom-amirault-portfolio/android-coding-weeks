package com.example.myhungrystudent;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

// numéro de version à incrémenter si on modifie le schéma de la base
@Database(entities = {Recette.class}, version=1, exportSchema = false)
public abstract class DatabaseGastronomique extends RoomDatabase {

private static DatabaseGastronomique INSTANCE ;

    public abstract RecetteDAO recetteDAO();

    public static DatabaseGastronomique getDatabase(Context context) {
        /*if (INSTANCE== null) {
            synchronized (DatabaseGastronomique.class) {
            INSTANCE = Room.databaseBuilder(context.getApplicationContext(), DatabaseGastronomique.class, "DatabaseGastro").build();
        }
        return INSTANCE;
        */
        if (INSTANCE == null) {
            synchronized (DatabaseGastronomique.class) {
                /*if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    DatabaseGastronomique.class, "DatabaseGastro.bd")
                            .addCallback(roomDatabaseCallback).build();
                }*/
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                                    DatabaseGastronomique.class, "DatabaseGastro.bd")
                            .allowMainThreadQueries().build();
                }
            }
        }
        return INSTANCE;
    }



    static final ExecutorService databaseWriteExecutor = Executors.newFixedThreadPool(10);
    private static Callback roomDatabaseCallback = new Callback() {
        @Override
        public void onOpen (@NonNull SupportSQLiteDatabase db){
            super.onOpen(db);

            databaseWriteExecutor.execute(() -> {
                RecetteDAO recetteDAO = (RecetteDAO) INSTANCE.recetteDAO();
                recetteDAO.deleteAll();

                recetteDAO.ajouter(new Recette("poulet sauté aux légumes",8, 50,3,"poulet","poivron","courgette","haricots")) ;

            });
        }
    };
}
