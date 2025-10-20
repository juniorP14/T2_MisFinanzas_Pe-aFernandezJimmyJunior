package com.example.t2_misfinanzas_peafernandezjimmyjunior.data.repository

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import com.example.t2_misfinanzas_peafernandezjimmyjunior.data.db.FinanzasDB
import com.example.t2_misfinanzas_peafernandezjimmyjunior.data.model.Categoria
import com.example.t2_misfinanzas_peafernandezjimmyjunior.data.model.Gasto


class FinanzasRepository(context: Context) {
    private val db = FinanzasDB(context)

    fun obtenerCategorias(): List<Categoria> {
        val cursor: Cursor = db.readableDatabase.rawQuery("SELECT * FROM categorias", null)
        val lista = mutableListOf<Categoria>()
        if (cursor.moveToFirst()) {
            do {
                lista.add(
                    Categoria(
                        id = cursor.getInt(0),
                        nombre = cursor.getString(1),
                        icono = cursor.getString(2),
                        color = cursor.getString(3),
                        limite = cursor.getDouble(4)
                    )
                )
            } while (cursor.moveToNext())
        }
        cursor.close()
        return lista
    }

    fun insertarGasto(monto: Double, descripcion: String?, fecha: String, categoriaId: Int) {
        val values = ContentValues().apply {
            put("monto", monto)
            put("descripcion", descripcion)
            put("fecha", fecha)
            put("categoria_id", categoriaId)
        }
        db.writableDatabase.insert("gastos", null, values)
    }

    fun eliminarGasto(id: Int) {
        db.writableDatabase.delete("gastos", "id = ?", arrayOf(id.toString()))
    }

    fun obtenerGastos(): List<Gasto> {
        val query = """
            SELECT g.id, g.monto, g.descripcion, g.fecha, g.categoria_id, c.nombre, c.icono
            FROM gastos g INNER JOIN categorias c ON g.categoria_id = c.id
            ORDER BY g.id DESC
        """.trimIndent()
        val cursor = db.readableDatabase.rawQuery(query, null)
        val lista = mutableListOf<Gasto>()
        if (cursor.moveToFirst()) {
            do {
                lista.add(
                    Gasto(
                        id = cursor.getInt(0),
                        monto = cursor.getDouble(1),
                        descripcion = cursor.getString(2),
                        fecha = cursor.getString(3),
                        categoriaId = cursor.getInt(4),
                        categoriaNombre = cursor.getString(5),
                        icono = cursor.getString(6)
                    )
                )
            } while (cursor.moveToNext())
        }
        cursor.close()
        return lista
    }
}