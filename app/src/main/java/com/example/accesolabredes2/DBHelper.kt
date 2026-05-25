package com.example.accesolabredes2

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DBHelper(context: Context):
    SQLiteOpenHelper(context, "labredes.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase?) {
        db?.execSQL(
            "CREATE TABLE accesos(" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "ncontrol TEXT," +
                    "nombre TEXT," +
                    "grupo TEXT," +
                    "carrera TEXT," +
                    "docente TEXT," +
                    "materia TEXT," +
                    "actividad TEXT," +
                    "fecha TEXT," +
                    "hora_entrada TEXT," +
                    "hora_salida TEXT)"
        )
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        db?.execSQL("DROP TABLE IF EXISTS accesos")
        onCreate(db)
    }

    fun insertar(ncontrol: String, nombre: String, grupo: String, carrera: String,
                 docente: String, materia: String, actividad: String, fecha: String,
                 entrada: String, salida: String): Boolean {
        val db = this.writableDatabase
        val values = ContentValues()
        values.put("ncontrol", ncontrol)
        values.put("nombre", nombre)
        values.put("grupo", grupo)
        values.put("carrera", carrera)
        values.put("docente", docente)
        values.put("materia", materia)
        values.put("actividad", actividad)
        values.put("fecha", fecha)
        values.put("hora_entrada", entrada)
        values.put("hora_salida", salida)
        return db.insert("accesos", null, values) != -1L
    }

    fun consultar(): Cursor {
        val db = this.readableDatabase
        return db.rawQuery("SELECT * FROM accesos", null)
    }

    fun actualizar(id: String, ncontrol: String, nombre: String, grupo: String, carrera: String,
                   docente: String, materia: String, actividad: String, fecha: String,
                   entrada: String, salida: String): Boolean {
        val db = this.writableDatabase
        val values = ContentValues()
        values.put("ncontrol", ncontrol)
        values.put("nombre", nombre)
        values.put("grupo", grupo)
        values.put("carrera", carrera)
        values.put("docente", docente)
        values.put("materia", materia)
        values.put("actividad", actividad)
        values.put("fecha", fecha)
        values.put("hora_entrada", entrada)
        values.put("hora_salida", salida)
        return db.update("accesos", values, "id=?", arrayOf(id)) > 0
    }

    fun eliminar(id: String): Boolean {
        val db = this.writableDatabase
        return db.delete("accesos", "id=?", arrayOf(id)) > 0
    }
}