package com.example.t2_misfinanzas_peafernandezjimmyjunior.data.db

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class FinanzasDB(context: Context) :
    SQLiteOpenHelper(context, "misfinanzas.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        val createCategorias = """
            CREATE TABLE categorias(
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nombre TEXT,
                icono TEXT,
                color TEXT,
                limite REAL
            );
        """.trimIndent()

        val createGastos = """
            CREATE TABLE gastos(
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                monto REAL,
                descripcion TEXT,
                fecha TEXT,
                categoria_id INTEGER,
                FOREIGN KEY(categoria_id) REFERENCES categorias(id)
            );
        """.trimIndent()

        db.execSQL(createCategorias)
        db.execSQL(createGastos)
        insertarCategoriasIniciales(db)
    }

    private fun insertarCategoriasIniciales(db: SQLiteDatabase) {
        val categorias = listOf(
            arrayOf("Alimentación", "🍽️", "#00FF00", 800.0),
            arrayOf("Transporte", "🚌", "#0000FF", 300.0),
            arrayOf("Entretenimiento", "🎬", "#800080", 200.0),
            arrayOf("Vivienda", "🏠", "#FF0000", 1500.0),
            arrayOf("Salud", "💊", "#FF0000", 400.0),
            arrayOf("Café/Bebidas", "☕", "#6F4E37", 150.0),
            arrayOf("Compras", "🛒", "#FFA500", 500.0),
            arrayOf("Otros", "📦", "#808080", 300.0)
        )
        for (cat in categorias) {
            val values = ContentValues().apply {
                put("nombre", cat[0].toString())
                put("icono", cat[1].toString())
                put("color", cat[2].toString())
                put("limite", cat[3] as Double)
            }
            db.insert("categorias", null, values)
        }
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS gastos")
        db.execSQL("DROP TABLE IF EXISTS categorias")
        onCreate(db)
    }
}