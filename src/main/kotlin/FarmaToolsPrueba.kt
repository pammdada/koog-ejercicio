package org.example

import ai.koog.agents.core.tools.annotations.LLMDescription
import ai.koog.agents.core.tools.annotations.Tool
import ai.koog.agents.core.tools.reflect.ToolSet

@LLMDescription("Tools para consultar información detallada de medicamentos en la farmacia")
class FarmaToolsPrueba : ToolSet {

    private val meds = DataFarmacia()


    @Tool

    @LLMDescription("Devolver lista de medicamentos")
    fun getMedicamentos(): String{
            return "Medicamentos:Paracetamol, Ibuprofeno, Amoxicilina"
    }
    @Tool
    @LLMDescription("Devulve el nombre")
    fun getNombre(
        @LLMDescription("productos") nombre: String
    ): String {
        for (med in meds.medicamentos) {
            if (med[0].equals(nombre, ignoreCase = true)) {
                return "Medicamento encontrado: ${med[0]}"
            }
        }
        return "El medicamento '$nombre' no está en el inventario"
    }

    @Tool
    @LLMDescription("Obtiene el stock actual de un medicamento específico")
    fun getStock(
        @LLMDescription("El nombre del medicamento") nombre: String
    ): String {
        for (med in meds.medicamentos) {
            if (med[0].equals(nombre, ignoreCase = true)) {
                return "Stock de ${med[0]}: ${med[1]} unidades"
            }
        }
        return "No se pudo encontrar el stock para '$nombre'"
    }

    @Tool
    @LLMDescription("Obtiene el precio de un medicamento")
    fun getPrecio(
        @LLMDescription("El nombre del medicamento") nombre: String
    ): String {
        for (med in meds.medicamentos) {
            if (med[0].equals(nombre, ignoreCase = true)) {
                return "El precio de ${med[0]} es: S/ ${med[2]}"
            }
        }
        return "No se encontró el precio para '$nombre'"
    }


}