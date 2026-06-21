package com.example.registrofotografico.database;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME =
            "registro_fotografico.db";

    private static final int DATABASE_VERSION = 1;

    public static final String TABLA_PERSONAS =
            "personas";

    public static final String COL_ID =
            "id";

    public static final String COL_NOMBRE =
            "nombre";

    public static final String COL_CORREO =
            "correo";

    public static final String COL_FOTO =
            "fotoBase64";

    public static final String COL_FECHA =
            "fechaRegistro";

    public DatabaseHelper(Context context) {

        super(
                context,
                DATABASE_NAME,
                null,
                DATABASE_VERSION
        );

    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String crearTabla =
                "CREATE TABLE "
                        + TABLA_PERSONAS
                        + "("
                        + COL_ID
                        + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                        + COL_NOMBRE
                        + " TEXT NOT NULL, "
                        + COL_CORREO
                        + " TEXT NOT NULL, "
                        + COL_FOTO
                        + " TEXT NOT NULL, "
                        + COL_FECHA
                        + " TEXT NOT NULL"
                        + ")";

        db.execSQL(crearTabla);

    }

    @Override
    public void onUpgrade(
            SQLiteDatabase db,
            int oldVersion,
            int newVersion
    ) {

        db.execSQL(
                "DROP TABLE IF EXISTS "
                        + TABLA_PERSONAS
        );

        onCreate(db);

    }
}