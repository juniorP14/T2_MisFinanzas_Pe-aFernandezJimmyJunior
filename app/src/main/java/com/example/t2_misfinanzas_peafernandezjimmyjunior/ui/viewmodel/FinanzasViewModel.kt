package com.example.t2_misfinanzas_peafernandezjimmyjunior.ui.viewmodel

import android.app.Application
import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.t2_misfinanzas_peafernandezjimmyjunior.data.db.FinanzasDB
import com.example.t2_misfinanzas_peafernandezjimmyjunior.data.model.Categoria
import com.example.t2_misfinanzas_peafernandezjimmyjunior.data.model.Gasto
import com.example.t2_misfinanzas_peafernandezjimmyjunior.data.repository.FinanzasRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class FinanzasViewModel(application: Application) : AndroidViewModel(application) {

    private val repo = FinanzasRepository(application)

    // 🔹 Estado de la lista de gastos
    private val _gastos = MutableStateFlow<List<Gasto>>(emptyList())
    val gastos: StateFlow<List<Gasto>> get() = _gastos

    // 🔹 Cargar todos los gastos
    fun cargarGastos() {
        viewModelScope.launch {
            _gastos.value = repo.obtenerGastos()
        }
    }

    // 🔹 Insertar nuevo gasto
    fun agregarGasto(monto: Double, descripcion: String?, fecha: String, categoriaId: Int) {
        viewModelScope.launch {
            repo.insertarGasto(monto, descripcion, fecha, categoriaId)
            cargarGastos()
        }
    }

    // 🔹 Eliminar gasto por ID
    fun eliminar(id: Int) {
        viewModelScope.launch {
            repo.eliminarGasto(id)
            cargarGastos()
        }
    }

    // 🔹 Obtener lista de categorías
    fun obtenerCategorias(): List<Categoria> = repo.obtenerCategorias()

    // ✅ Factory para usar en Compose
    companion object {
        fun Factory(application: Application): ViewModelProvider.Factory {
            return object : ViewModelProvider.Factory {
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    if (modelClass.isAssignableFrom(FinanzasViewModel::class.java)) {
                        @Suppress("UNCHECKED_CAST")
                        return FinanzasViewModel(application) as T
                    }
                    throw IllegalArgumentException("Unknown ViewModel class")
                }
            }
        }
    }
}