package com.example.movprog2;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.readystatesoftware.sqliteasset.SQLiteAssetHelper;

public class DatabaseHelper extends SQLiteAssetHelper {

    // Nombre y versión de la base de datos
    private static final String DATABASE_NAME = "ejemplo.db";
    private static final int DATABASE_VERSION = 1;

    // Constructor
    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    // Nombres de tabla y columnas
    private static final String TABLE_USUARIO = "tabla_usuario";
    private static final String COL_ID = "id_usuario";
    private static final String COL_NOMBRE = "nombre_usuario";
    private static final String COL_PASSWORD = "password";


    public User comprobarUsuarioLocal(String nombreUsuario, String password) {
        SQLiteDatabase db = getReadableDatabase();
        User user = null;

        String query = "SELECT * FROM " + TABLE_USUARIO + " WHERE " + COL_NOMBRE + " = ? AND " + COL_PASSWORD + " = ?";
        Cursor cursor = db.rawQuery(query, new String[]{nombreUsuario, password});

        if (cursor != null && cursor.moveToFirst()) {
            user = new User();
            user.setId(cursor.getLong(cursor.getColumnIndexOrThrow(COL_ID)));
            user.setNombreUsuario(cursor.getString(cursor.getColumnIndexOrThrow(COL_NOMBRE)));
            user.setPassword(cursor.getString(cursor.getColumnIndexOrThrow(COL_PASSWORD)));
            cursor.close();
        }

        db.close();
        return user;
    }


    public long addUser(User user) {
        if (user == null) return -1;

        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_NOMBRE, user.getNombreUsuario());
        values.put(COL_PASSWORD, user.getPassword());

        long id = db.insert(TABLE_USUARIO, null, values);
        db.close();
        return id;
    }


    public User getUserByUsername(String nombreUsuario) {
        SQLiteDatabase db = getReadableDatabase();
        User user = null;

        String query = "SELECT * FROM " + TABLE_USUARIO + " WHERE " + COL_NOMBRE + " = ?";
        Cursor cursor = db.rawQuery(query, new String[]{nombreUsuario});

        if (cursor != null && cursor.moveToFirst()) {
            user = new User();
            user.setId(cursor.getLong(cursor.getColumnIndexOrThrow(COL_ID)));
            user.setNombreUsuario(cursor.getString(cursor.getColumnIndexOrThrow(COL_NOMBRE)));
            user.setPassword(cursor.getString(cursor.getColumnIndexOrThrow(COL_PASSWORD)));
            cursor.close();
        }

        db.close();
        return user;
    }


    public boolean updatePassword(String nombreUsuario, String nuevaPassword) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_PASSWORD, nuevaPassword);

        int rowsUpdated = db.update(TABLE_USUARIO, values, COL_NOMBRE + " = ?", new String[]{nombreUsuario});
        db.close();
        return rowsUpdated > 0;
    }


    public int deleteUser(String nombreUsuario) {
        SQLiteDatabase db = getWritableDatabase();
        int rowsDeleted = db.delete(TABLE_USUARIO, COL_NOMBRE + " = ?", new String[]{nombreUsuario});
        db.close();
        return rowsDeleted;
    }
}
