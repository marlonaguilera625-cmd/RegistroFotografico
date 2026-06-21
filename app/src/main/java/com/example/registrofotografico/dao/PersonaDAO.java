package com.example.registrofotografico.dao;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import com.example.registrofotografico.database.DatabaseHelper;
import com.example.registrofotografico.models.Persona;

import java.util.ArrayList;
import java.util.List;

public class PersonaDAO {

    private DatabaseHelper databaseHelper;

    public PersonaDAO(Context context) {
        databaseHelper = new DatabaseHelper(context);
    }

    public long insertarPersona(Persona persona) {

        SQLiteDatabase db =
                databaseHelper.getWritableDatabase();

        ContentValues values =
                new ContentValues();

        values.put(
                DatabaseHelper.COL_NOMBRE,
                persona.getNombre()
        );

        values.put(
                DatabaseHelper.COL_CORREO,
                persona.getCorreo()
        );

        values.put(
                DatabaseHelper.COL_FOTO,
                persona.getFotoBase64()
        );

        values.put(
                DatabaseHelper.COL_FECHA,
                persona.getFechaRegistro()
        );

        long resultado =
                db.insert(
                        DatabaseHelper.TABLA_PERSONAS,
                        null,
                        values
                );

        db.close();

        return resultado;
    }

    public List<Persona> obtenerPersonas() {

        List<Persona> lista =
                new ArrayList<>();

        SQLiteDatabase db =
                databaseHelper.getReadableDatabase();

        Cursor cursor =
                db.rawQuery(
                        "SELECT * FROM "
                                + DatabaseHelper.TABLA_PERSONAS,
                        null
                );

        if (cursor.moveToFirst()) {

            do {

                Persona persona =
                        new Persona();

                persona.setId(
                        cursor.getInt(
                                cursor.getColumnIndexOrThrow(
                                        DatabaseHelper.COL_ID
                                )
                        )
                );

                persona.setNombre(
                        cursor.getString(
                                cursor.getColumnIndexOrThrow(
                                        DatabaseHelper.COL_NOMBRE
                                )
                        )
                );

                persona.setCorreo(
                        cursor.getString(
                                cursor.getColumnIndexOrThrow(
                                        DatabaseHelper.COL_CORREO
                                )
                        )
                );

                persona.setFotoBase64(
                        cursor.getString(
                                cursor.getColumnIndexOrThrow(
                                        DatabaseHelper.COL_FOTO
                                )
                        )
                );

                persona.setFechaRegistro(
                        cursor.getString(
                                cursor.getColumnIndexOrThrow(
                                        DatabaseHelper.COL_FECHA
                                )
                        )
                );

                lista.add(persona);

            } while (cursor.moveToNext());

        }

        cursor.close();
        db.close();

        return lista;
    }
    public int eliminarPersona(int id) {

        SQLiteDatabase db =
                databaseHelper.getWritableDatabase();

        int resultado =
                db.delete(
                        DatabaseHelper.TABLA_PERSONAS,
                        DatabaseHelper.COL_ID + "=?",
                        new String[]{String.valueOf(id)}
                );

        db.close();

        return resultado;
    }
    public int actualizarPersona(Persona persona) {

        SQLiteDatabase db =
                databaseHelper.getWritableDatabase();

        ContentValues values =
                new ContentValues();

        values.put(
                DatabaseHelper.COL_NOMBRE,
                persona.getNombre()
        );

        values.put(
                DatabaseHelper.COL_CORREO,
                persona.getCorreo()
        );

        values.put(
                DatabaseHelper.COL_FOTO,
                persona.getFotoBase64()
        );

        values.put(
                DatabaseHelper.COL_FECHA,
                persona.getFechaRegistro()
        );

        int resultado =
                db.update(
                        DatabaseHelper.TABLA_PERSONAS,
                        values,
                        DatabaseHelper.COL_ID + "=?",
                        new String[]{
                                String.valueOf(persona.getId())
                        }
                );

        db.close();

        return resultado;
    }
    public Persona obtenerPersonaPorId(int id) {

        SQLiteDatabase db =
                databaseHelper.getReadableDatabase();

        Cursor cursor =
                db.query(
                        DatabaseHelper.TABLA_PERSONAS,
                        null,
                        DatabaseHelper.COL_ID + "=?",
                        new String[]{String.valueOf(id)},
                        null,
                        null,
                        null
                );

        Persona persona = null;

        if (cursor.moveToFirst()) {

            persona = new Persona();

            persona.setId(
                    cursor.getInt(
                            cursor.getColumnIndexOrThrow(
                                    DatabaseHelper.COL_ID
                            )
                    )
            );

            persona.setNombre(
                    cursor.getString(
                            cursor.getColumnIndexOrThrow(
                                    DatabaseHelper.COL_NOMBRE
                            )
                    )
            );

            persona.setCorreo(
                    cursor.getString(
                            cursor.getColumnIndexOrThrow(
                                    DatabaseHelper.COL_CORREO
                            )
                    )
            );

            persona.setFotoBase64(
                    cursor.getString(
                            cursor.getColumnIndexOrThrow(
                                    DatabaseHelper.COL_FOTO
                            )
                    )
            );

            persona.setFechaRegistro(
                    cursor.getString(
                            cursor.getColumnIndexOrThrow(
                                    DatabaseHelper.COL_FECHA
                            )
                    )
            );

        }

        cursor.close();
        db.close();

        return persona;
    }

}