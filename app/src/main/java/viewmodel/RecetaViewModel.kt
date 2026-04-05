package viewmodel
import androidx.lifecycle.ViewModel
import model.*
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class RecetaViewModel : ViewModel() {

    private val _recetas = MutableStateFlow<List<Receta>>(emptyList())
    val recetas: StateFlow<List<Receta>> = _recetas.asStateFlow()

    private val _planSemanal = MutableStateFlow(
        DiaSemana.values().map { PlanDiario(dia = it) }
    )
    val planSemanal: StateFlow<List<PlanDiario>> = _planSemanal.asStateFlow()

    private val _ingredientesComprados = MutableStateFlow<Set<String>>(emptySet())
    val ingredientesComprados: StateFlow<Set<String>> = _ingredientesComprados.asStateFlow()

    fun agregarReceta(receta: Receta) {
        _recetas.update { listaActual ->
            listaActual + receta
        }
    }

    fun asignarRecetaADia(dia: DiaSemana, receta: Receta) {
        _planSemanal.update { planActual ->
            planActual.map {
                if (it.dia == dia) it.copy(recetaAsignada = receta) else it
            }
        }
    }

    fun alternarIngredienteComprado(nombreIngrediente: String) {
        _ingredientesComprados.update { conjuntoActual ->
            if (conjuntoActual.contains(nombreIngrediente)) {
                conjuntoActual - nombreIngrediente
            } else {
                conjuntoActual + nombreIngrediente
            }
        }
    }

    fun generarListaDeCompras(): List<ArticuloCompra> {
        val todosLosIngredientes = mutableListOf<Ingrediente>()

        _planSemanal.value.forEach { planDiario ->
            planDiario.recetaAsignada?.ingredientes?.forEach { ingrediente ->
                todosLosIngredientes.add(ingrediente)
            }
        }

        val agrupados = todosLosIngredientes.groupBy { it.nombre.lowercase().trim() }

        return agrupados.map { (nombre, ingredientes) ->
            val cantidadTotal = ingredientes.joinToString(" + ") { it.cantidad }

            ArticuloCompra(
                nombreIngrediente = nombre.replaceFirstChar { it.uppercase() },
                cantidadTotal = cantidadTotal,
                comprado = _ingredientesComprados.value.contains(nombre)
            )
        }
    }
}