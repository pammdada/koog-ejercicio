package org.example
import ai.koog.agents.chatMemory.feature.ChatMemory
import ai.koog.agents.core.agent.AIAgent
import ai.koog.agents.core.tools.ToolRegistry
import ai.koog.prompt.executor.llms.all.simpleOllamaAIExecutor
import ai.koog.prompt.executor.ollama.client.OllamaModels
import kotlinx.coroutines.runBlocking
import ai.koog.agents.core.tools.reflect.tool
import ai.koog.agents.core.tools.reflect.tools
import ai.koog.agents.ext.tool.AskUser
import ai.koog.agents.ext.tool.ExitTool
import ai.koog.agents.ext.tool.SayToUser
import ai.koog.agents.ext.tool.file.ListDirectoryTool
import ai.koog.agents.ext.tool.file.ReadFileTool
import ai.koog.agents.ext.tool.file.WriteFileTool
import ai.koog.agents.features.eventHandler.feature.handleEvents
import ai.koog.rag.base.files.JVMFileSystemProvider
import com.google.auth.oauth2.GoogleCredentials
import com.google.firebase.FirebaseApp
import com.google.firebase.FirebaseOptions
import com.google.firebase.cloud.FirestoreClient
import java.io.FileInputStream

fun main() = runBlocking {

//inicializar firebase
    val serviceAccount = FileInputStream("koog-a270d-firebase-adminsdk-fbsvc-878fde7c65.json")
    val options = FirebaseOptions.builder()
        .setCredentials(GoogleCredentials.fromStream(serviceAccount))
        .setProjectId("koog-a270d")
        .build()
    FirebaseApp.initializeApp(options)
    val firestore = FirestoreClient.getFirestore()

    val farmaTool = FarmaToolsPrueba()


// Pass the registry when creating an agent
    val sessionId="my-conversation"
    simpleOllamaAIExecutor().use { executor ->
        val agent= AIAgent(
            promptExecutor = executor,
            llmModel = OllamaModels.Meta.LLAMA_3_2,
            temperature = 0.4,
            toolRegistry = ToolRegistry{
                // Create a tool registry with all built-in tools
                tools(farmaTool)
            },
            systemPrompt= "Eres el vendedor de una farmacia, tu trabajo es resolver las dudas de los cliente en base a la informacion que te brinda la empresa. Respuestas cortas y directas"
        ) {
            install(ChatMemory){
                windowSize(20) //llega solo hasta 20 mensajes
            }
            handleEvents {
                // Handle tool calls
                onToolCallStarting { eventContext ->
                    println("Tool called: ${eventContext.toolName} with args ${eventContext.toolArgs}")
                }
                // Handle event triggered when the agent completes its execution
                onAgentCompleted { eventContext ->
                    println("Agent finished with result: ${eventContext.result}")
                }

                // Other event handlers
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