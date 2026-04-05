package model

import java.util.UUID

data class Ingrediente(
    val nombre: String,
    val cantidad: String
)

data class Receta(
    val id: String = UUID.randomUUID().toString(),
    val nombre: String,
    val ingredientes: List<Ingrediente>
)

enum class DiaSemana(val nombreMostrar: String) {
    LUNES("Lunes"),
    MARTES("Martes"),
    MIERCOLES("Miércoles"),
    JUEVES("Jueves"),
    VIERNES("Viernes"),
    SABADO("Sábado"),
    DOMINGO("Domingo")
}

data class PlanDiario(
    val dia: DiaSemana,
    val recetaAsignada: Receta? = null
)

data class ArticuloCompra(
    val nombreIngrediente: String,
    val cantidadTotal: String,
    val comprado: Boolean = false
)