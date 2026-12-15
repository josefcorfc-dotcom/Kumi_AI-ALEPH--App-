package com.example.ui

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.google.firebase.Firebase
import com.google.firebase.FirebaseApp
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.launch

data class ChatMessage(val sender: String, val text: String)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GeminiAuditScreen(modifier: Modifier = Modifier) {
    var inputMessage by remember { mutableStateOf("") }
    var messages by remember {
        mutableStateOf(
            listOf(
                ChatMessage("Sistema", "Neural AI Console iniciada para Nodo SQ-3000_G6. Operador: José Francisco Cantoriano Leyva (CALF8712186T5). Pregunte cualquier duda sobre la ecuación ∞ - n = NeuroBIN o telemetría post-cuántica.")
            )
        )
    }
    var isLoading by remember { mutableStateOf(false) }
    val coroutineScope = rememberCoroutineScope()

    val generativeModel = remember {
        try {
            val app = try {
                FirebaseApp.getInstance()
            } catch (e: Exception) {
                null
            }
            if (app != null) {
                Firebase.ai.generativeModel(
                    modelName = "gemini-3.5-flash-lite",
                    generationConfig = generationConfig {
                        thinkingConfig = thinkingConfig {
                            thinkingLevel = ThinkingLevel.MINIMAL
                        }
                    }
                )
            } else {
                null
            }
        } catch (e: Exception) {
            null
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Text(
                    text = "Asistente Neural Gemini",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }
            Badge(containerColor = MaterialTheme.colorScheme.primaryContainer) {
                Text("Gemini AI Logic")
            }
        }

        // Chat messages list
        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(messages) { msg ->
                val isUser = msg.sender == "Usuario"
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = if (isUser) Alignment.CenterEnd else Alignment.CenterStart
                ) {
                    Surface(
                        color = if (isUser) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.widthIn(max = 300.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(
                                text = msg.sender,
                                style = MaterialTheme.typography.labelSmall,
                                fontWeight = FontWeight.Bold,
                                color = if (isUser) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.primary
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = msg.text,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }
            }
        }

        if (isLoading) {
            LinearProgressIndicator(modifier = Modifier.fillMaxWidth())
        }

        // Input row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = inputMessage,
                onValueChange = { inputMessage = it },
                placeholder = { Text("Consulte el motor tecno-neural...") },
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(24.dp)
            )
            IconButton(
                onClick = {
                    if (inputMessage.isNotBlank()) {
                        val userText = inputMessage
                        inputMessage = ""
                        messages = messages + ChatMessage("Usuario", userText)
                        isLoading = true

                        coroutineScope.launch {
                            try {
                                val model = generativeModel
                                val reply = if (model != null) {
                                    val response = model.generateContent("Responde en español de forma técnica y precisa en el contexto del Nodo SQ-3000_G6 de José Francisco Cantoriano Leyva (CALF8712186T5) y la ecuación ∞ - n = NeuroBIN: $userText")
                                    response.text ?: "Sin respuesta del modelo."
                                } else {
                                    "Simulación Neural Locales: Ecuación validada para '$userText' bajo entropía η=0.998, frecuencia 97.050 GHz y cifrado AEA-LOCKED-512-CANTOR-V25 (Modo Local Sin Credenciales Firebase Activas)."
                                }
                                messages = messages + ChatMessage("Gemini AI", reply)
                            } catch (e: Exception) {
                                Log.e("GeminiChat", "Error generating response", e)
                                messages = messages + ChatMessage("Sistema", "Error en consulta AI: ${e.localizedMessage}")
                            } finally {
                                isLoading = false
                            }
                        }
                    }
                },
                modifier = Modifier
                    .size(48.dp)
                    .background(MaterialTheme.colorScheme.primary, RoundedCornerShape(24.dp))
            ) {
                Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Enviar", tint = MaterialTheme.colorScheme.onPrimary)
            }
        }
    }
}
