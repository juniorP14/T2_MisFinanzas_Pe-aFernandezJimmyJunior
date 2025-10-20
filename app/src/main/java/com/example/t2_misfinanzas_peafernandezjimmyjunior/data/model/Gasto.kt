package com.example.t2_misfinanzas_peafernandezjimmyjunior.data.model


data class Gasto(
    val id: Int,
    val monto: Double,
    val descripcion: String?,
    val fecha: String,
    val categoriaId: Int,
    val categoriaNombre: String,
    val icono: String
)