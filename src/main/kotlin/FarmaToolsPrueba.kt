package org.example
import ai.koog.agents.core.tools.annotations.LLMDescription
import   ai.koog.agents.core.tools.annotations.Tool
import ai.koog.agents.core.tools.reflect.ToolSet

@LLMDescription("Tools para manejar la farmacia")

class FarmaToolsPrueba : ToolSet {

    @Tool
    @LLMDescription("Obtiene el stock de un medicamento por nombre")
    fun getStock(
        @LLMDescription("El nombre del medicamento") nombre: String,
        @LLMDescription("Información adicional opcional") additionalInfo: String = ""
    ): String {
        val meds = DataFarmacia()
        for (med in meds.medicamentos) {
            val medName = med[0]
            if (medName.equals(nombre, ignoreCase = true)) {
                return "Stock de $medName: ${med[1]}"
            }
        }
        return "Medicamento no encontrado"
    }
}
