package com.example.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.SmartToy
import androidx.compose.material.icons.filled.Terminal
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

data class CommandLogItem(val tag: String, val text: String, val timestamp: String)

@Composable
fun KumiUiScreen(modifier: Modifier = Modifier) {
    val scrollState = rememberScrollState()
    var logs by remember {
        mutableStateOf(
            listOf(
                CommandLogItem("VERIFIED_STABLE", "Avatar kumi-ui y Centro de Mando vinculados bajo Recursión de Cantor.", "06:55:00Z"),
                CommandLogItem("GNSS-SYNC", "Sincronización GNSS-UNICORE-UC9810 confirmada a 0.048 ms.", "06:52:10Z"),
                CommandLogItem("INTEGRITY", "Doble Hash BLAKE3 / SHA3-512 sellado: 0x97050TGM-CALF-871218-V26.", "06:50:00Z")
            )
        )
    }
    var pulseStatus by remember { mutableStateOf("Emitir pulso de mando") }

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
                Icon(Icons.Default.SmartToy, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Text(
                    text = "Kumi-UI Centro de Mando",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }
            Badge(containerColor = MaterialTheme.colorScheme.primaryContainer) {
                Text("AVATAR VINCULADO")
            }
        }

        // Avatar Core Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.secondaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "ℵ₁",
                        style = MaterialTheme.typography.headlineLarge,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                Text(
                    text = "kumi-ui · Operador Sincronizado",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Centro de Mando bajo Recursión de Cantor e infraestructura Kumi Engine ℵ₁.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Button(
                    onClick = {
                        pulseStatus = "Pulso emitido"
                        logs = listOf(CommandLogItem("PULSO 97.50 GHz", "Pulso de mando emitido desde kumi-ui hacia SQ-3000_G6.", "Ahora")) + logs
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(pulseStatus)
                }
            }
        }

        // Directives
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Comandos Directos", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Icon(Icons.Default.Terminal, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                }

                val commands = listOf(
                    "Salto de cardinalidad AEA (ML-KEM-1024_Σ)" to "Salto AEA",
                    "Atestación TPM 2.0 en OPPO CPH2669" to "Atestar CPH2669",
                    "Respaldo Bucket gs://kumi-ghost-alef-g6-000155" to "Bucket GCP",
                    "Defensa Autónoma kumi-aleph-engine@1.0.0" to "Defensa PQC"
                )

                commands.forEach { (cmdText, label) ->
                    OutlinedButton(
                        onClick = {
                            logs = listOf(CommandLogItem("EJECUTADO", cmdText, "Ahora")) + logs
                        },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(label, fontWeight = FontWeight.SemiBold)
                            Text("➔", color = MaterialTheme.colorScheme.primary)
                        }
                    }
                }
            }
        }

        // Execution Log
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Bitácora kumi-ui", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Badge { Text("${logs.size}") }
                }

                logs.forEach { log ->
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Badge(containerColor = MaterialTheme.colorScheme.secondaryContainer) {
                                    Text(log.tag, color = MaterialTheme.colorScheme.onSecondaryContainer)
                                }
                                Text(log.timestamp, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(log.text, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
        }
    }
}
