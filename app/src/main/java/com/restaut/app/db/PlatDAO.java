package com.restaut.app.db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.restaut.app.models.Plat;
import java.util.ArrayList;
import java.util.List;

public class PlatDAO {

    private SQLiteDatabase db;
    private DBHelper dbHelper;

    public PlatDAO(Context context) {
        dbHelper = new DBHelper(context);
    }

    public void open() {
        db = dbHelper.getWritableDatabase();
    }

    public void close() {
        dbHelper.close();
    }

    // CREATE
    public long addPlat(Plat plat) {
        ContentValues values = new ContentValues();
        values.put(DBHelper.COLUMN_NOM, plat.getNom());
        values.put(DBHelper.COLUMN_PRIX, plat.getPrix());
        values.put(DBHelper.COLUMN_DESCRIPTION, plat.getDescription());
        values.put(DBHelper.COLUMN_IMAGE_PATH, plat.getImagePath());
        values.put(DBHelper.COLUMN_CATEGORIE, plat.getCategorie());
        values.put(DBHelper.COLUMN_PLAT_DU_JOUR, plat.isPlatDuJour() ? 1 : 0);

        return db.insert(DBHelper.TABLE_PLATS, null, values);
    }

    // READ - Tous les plats
    public List<Plat> getAllPlats() {
        List<Plat> plats = new ArrayList<>();
        Cursor cursor = db.query(DBHelper.TABLE_PLATS, null, null, null, null, null, null);

        if (cursor.moveToFirst()) {
            do {
                Plat plat = cursorToPlat(cursor);
                plats.add(plat);
            } while (cursor.moveToNext());
        }
        cursor.close();
        return plats;
    }

    // READ - Plat par ID
    public Plat getPlatById(int id) {
        Cursor cursor = db.query(DBHelper.TABLE_PLATS, null,
                DBHelper.COLUMN_ID + " = ?", new String[]{String.valueOf(id)},
                null, null, null);

        if (cursor != null && cursor.moveToFirst()) {
            Plat plat = cursorToPlat(cursor);
            cursor.close();
            return plat;
        }
        return null;
    }

    // UPDATE
    public int updatePlat(Plat plat) {
        ContentValues values = new ContentValues();
        values.put(DBHelper.COLUMN_NOM, plat.getNom());
        values.put(DBHelper.COLUMN_PRIX, plat.getPrix());
        values.put(DBHelper.COLUMN_DESCRIPTION, plat.getDescription());
        values.put(DBHelper.COLUMN_IMAGE_PATH, plat.getImagePath());
        values.put(DBHelper.COLUMN_CATEGORIE, plat.getCategorie());
        values.put(DBHelper.COLUMN_PLAT_DU_JOUR, plat.isPlatDuJour() ? 1 : 0);

        return db.update(DBHelper.TABLE_PLATS, values,
                DBHelper.COLUMN_ID + " = ?", new String[]{String.valueOf(plat.getId())});
    }

    // DELETE
    public int deletePlat(int id) {
        return db.delete(DBHelper.TABLE_PLATS,
                DBHelper.COLUMN_ID + " = ?", new String[]{String.valueOf(id)});
    }

    // Méthode utilitaire pour convertir Cursor en Plat
    private Plat cursorToPlat(Cursor cursor) {
        Plat plat = new Plat();
        plat.setId(cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_ID)));
        plat.setNom(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_NOM)));
        plat.setPrix(cursor.getDouble(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_PRIX)));
        plat.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_DESCRIPTION)));
        plat.setImagePath(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_IMAGE_PATH)));
        plat.setCategorie(cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_CATEGORIE)));
        plat.setPlatDuJour(cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_PLAT_DU_JOUR)) == 1);
        return plat;
    }
}