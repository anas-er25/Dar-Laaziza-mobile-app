package com.restaut.app.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "dar_laaziza.db";
    private static final int DATABASE_VERSION = 1;

    // Table plats
    public static final String TABLE_PLATS = "plats";
    public static final String COLUMN_ID = "_id";
    public static final String COLUMN_NOM = "nom";
    public static final String COLUMN_PRIX = "prix";
    public static final String COLUMN_DESCRIPTION = "description";
    public static final String COLUMN_IMAGE_PATH = "image_path";
    public static final String COLUMN_CATEGORIE = "categorie";
    public static final String COLUMN_PLAT_DU_JOUR = "plat_du_jour";

    private static final String CREATE_TABLE_PLATS =
            "CREATE TABLE " + TABLE_PLATS + "(" +
                    COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMN_NOM + " TEXT NOT NULL, " +
                    COLUMN_PRIX + " REAL NOT NULL, " +
                    COLUMN_DESCRIPTION + " TEXT, " +
                    COLUMN_IMAGE_PATH + " TEXT, " +
                    COLUMN_CATEGORIE + " TEXT, " +
                    COLUMN_PLAT_DU_JOUR + " INTEGER DEFAULT 5" +
                    ");";

    public DBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_PLATS);
        insertSampleData(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PLATS);
        onCreate(db);
    }

    private void insertSampleData(SQLiteDatabase db) {
        // Insérer les données d'exemple
        String[][] samplePlats = {
                {"Tajine Poulet", "65.0", "Tajine traditionnel au poulet avec olives et citron confit", "tajine_poulet", "Plats Principaux", "0"},
                {"Couscous Royal", "80.0", "Couscous avec viande, légumes et merguez", "couscous_royal", "Plats Principaux", "0"},
                {"Pastilla", "45.0", "Feuille de brick farcie au pigeon et amandes", "pastilla", "Entrées", "0"},
                {"Harira", "25.0", "Soupe traditionnelle marocaine aux lentilles et tomates", "harira", "Entrées", "0"},
                {"Méchoui", "120.0", "Agneau braisé lentement aux épices marocaines", "mechoui", "Plats Principaux", "1"},
                {"Briouates", "30.0", "Feuilles de brick farcies à la viande ou fromage", "briouates", "Entrées", "0"},
                {"Thé à la Menthe", "15.0", "Thé vert traditionnel marocain à la menthe fraîche", "the_menthe", "Boissons", "0"},
                {"Baghrir", "20.0", "Crêpe mille trous servie avec beurre et miel", "baghrir", "Desserts", "0"}
        };

        for (String[] plat : samplePlats) {
            db.execSQL("INSERT INTO " + TABLE_PLATS + " (" +
                    COLUMN_NOM + ", " + COLUMN_PRIX + ", " + COLUMN_DESCRIPTION + ", " +
                    COLUMN_IMAGE_PATH + ", " + COLUMN_CATEGORIE + ", " + COLUMN_PLAT_DU_JOUR +
                    ") VALUES ('" + plat[0] + "', " + plat[1] + ", '" + plat[2] + "', '" +
                    plat[3] + "', '" + plat[4] + "', " + plat[5] + ")");
        }
    }
}