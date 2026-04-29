package org.example
import ai.koog.agents.chatMemory.feature.ChatMemory
import ai.koog.agents.core.agent.AIAgent
import ai.koog.agents.core.tools.ToolRegistry
import ai.koog.prompt.executor.llms.all.simpleOllamaAIExecutor
import ai.koog.prompt.executor.ollama.client.OllamaModels
import kotlinx.coroutines.runBlocking
import ai.koog.agents.core.tools.reflect.tool
import ai.koog.agents.core.tools.reflect.tools

fun main() = runBlocking {

    //tools/server

    // Create a tool registry with all built-in tools
    val farmaTool = FarmaToolsPrueba()


// Pass the registry when creating an agent
    val sessionId="my-conversation"
    simpleOllamaAIExecutor().use { executor ->
        val agent= AIAgent(
            promptExecutor = executor,
            llmModel = OllamaModels.Meta.LLAMA_3_2,
            toolRegistry = ToolRegistry{
                tools(farmaTool)
            },
            systemPrompt= "Eres un asistente de farmacia, responde en español, tienes el tool getstock, que te ayuda a conocer los medicamentos disponible y su cantidad"
        ) {
            install(ChatMemory){
                windowSize(20) //llega solo hasta 20 mensajes
            }
        }

        while (true){
            print("You: ")
            val input = readln().trim()
            if(input=="/bye") break
            if(input.isEmpty())continue

            val reply = agent.run(input, sessionId)
            println("Asistente: $reply")

        }
    }

}