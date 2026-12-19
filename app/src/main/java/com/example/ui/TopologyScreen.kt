package com.example.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Hub
import androidx.compose.material.icons.filled.Lan
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

data class TopologyNodeInfo(
    val id: String,
    val name: String,
    val role: String,
    val latency: String,
    val integrity: String
)

@Composable
fun TopologyScreen(modifier: Modifier = Modifier) {
    val scrollState = rememberScrollState()
    var selectedNode by remember {
        mutableStateOf(
            TopologyNodeInfo("sq-3000", "SQ-3000_G6 (Core Hub)", "Motor principal de audio en vivo y pulso 97.050 GHz.", "4.8 ms", "100%")
        )
    }

    val nodes = listOf(
        TopologyNodeInfo("sq-3000", "SQ-3000_G6 (Core Hub)", "Motor principal de audio en vivo y pulso 97.050 GHz.", "4.8 ms", "100%"),
        TopologyNodeInfo("gateway", "Namespace ℵ₁ Gateway", "Puerta de enlace transfinita sincronizada a Na_K_97.050GHz_VIVA.", "1.9 ms", "100%"),
        TopologyNodeInfo("gemini", "Gemini AI Engine", "Procesamiento de consultas y prompts para CALF8712186T5.", "12.4 ms", "100%"),
        TopologyNodeInfo("firebase", "Firebase AppCheck", "Verificación de integridad para proyecto cantoriano-leyvajf.", "3.2 ms", "100%"),
        TopologyNodeInfo("sat", "Endpoint SAT (satappmx.movil)", "Destino operativo de telemetría con enlace SRT / ARQ activo.", "4.8 ms", "100%"),
        TopologyNodeInfo("custody", "Sello de Custodia AEA-512", "Bloqueo criptográfico AEA-LOCKED-512-CANTOR-V25.", "0.4 ms", "100%")
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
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
                Icon(Icons.Default.Hub, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Text(
                    text = "Neural Node Network Topology",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }
            Badge(containerColor = MaterialTheme.colorScheme.primaryContainer) {
                Text("6/6 NODOS")
            }
        }

        // Visual Graph representation using Cards
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("Malla de Nodos Operativos (Namespace ℵ₁)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text("Seleccione un nodo para inspeccionar latencia y cifrado post-cuántico:", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)

                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    nodes.forEach { node ->
                        val isSelected = selectedNode.id == node.id
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .clickable { selectedNode = node },
                            color = if (isSelected) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceContainerLow,
                            tonalElevation = if (isSelected) 4.dp else 0.dp
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = node.name,
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.SemiBold,
                                        color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface
                                    )
                                    Text(
                                        text = node.role,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f) else MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Column(horizontalAlignment = Alignment.End) {
                                    Badge(containerColor = if (isSelected) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surface) {
                                        Text(node.latency)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Selected Node Inspector Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f)),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Inspector de Nodo", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Badge(containerColor = MaterialTheme.colorScheme.primaryContainer) {
                        Text("NOMINAL · ${selectedNode.integrity}")
                    }
                }
                Text("Nombre: ${selectedNode.name}", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.Medium)
                Text("Función: ${selectedNode.role}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Latencia E2E: ${selectedNode.latency}", style = MaterialTheme.typography.labelMedium)
                    Text("Integridad SRT: 100%", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
                }
            }
        }
    }
}
