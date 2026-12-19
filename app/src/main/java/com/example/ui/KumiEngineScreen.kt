package com.example.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.PilotDevice

@Composable
fun KumiEngineScreen(
    pilotDevice: PilotDevice = PilotDevice(),
    modifier: Modifier = Modifier
) {
    var selectedPlane by remember { mutableStateOf("II") }
    val scrollState = rememberScrollState()

    val planes = mapOf(
        "I" to Triple("Plano de lo Denumerable (I · ℵ₀)", "Gestión de índices, metadatos y claves públicas mediante ordenamiento estándar y verificación secuencial.", "97.050 GHz"),
        "II" to Triple("Plano del Continuo (II · ℵ₁)", "Encriptación de flujo de datos y señales analógicas con probabilidad de colisión infinitesimal y cifrado post-cuántico ML-KEM-1024_Σ.", "97.50 GHz"),
        "III" to Triple("Plano de las Partes (III · 2^ℵ₁)", "Configuraciones de red y estados aleatorios; clave como función de selección sobre conjunto de potencia.", "UHDF Link"),
        "IV" to Triple("Cardinales Superiores (IV · Sup.)", "Entropía pura y seguridad cuántica mediante ruido blanco matemático y función de colapso privada.", "AEAD-512")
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
                Icon(Icons.Default.Layers, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                Text(
                    text = "Kumi Engine ℵ₁",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }
            Badge(containerColor = MaterialTheme.colorScheme.primaryContainer) {
                Text("AEA OK")
            }
        }

        // Parameter Grid
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Card(
                modifier = Modifier.weight(1f),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("Cifrado PQC", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("ML-KEM-1024_Σ", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text("+ AES-256-GCM", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                }
            }
            Card(
                modifier = Modifier.weight(1f),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text("Latencia GNSS", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(modifier = Modifier.height(4.dp))
                    Text("0.048 ms", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text("UHDF 97.50 GHz", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                }
            }
        }

        // Transfinite Planes Card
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
                Text("Planos Trasfinitos Cartesianos", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf("I", "II", "III", "IV").forEach { planeKey ->
                        val isSelected = selectedPlane == planeKey
                        Button(
                            onClick = { selectedPlane = planeKey },
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceContainerLow,
                                contentColor = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                            ),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(planeKey, style = MaterialTheme.typography.labelMedium)
                        }
                    }
                }

                val currentPlane = planes[selectedPlane]!!
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(currentPlane.first, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.primary)
                            Badge { Text(currentPlane.third) }
                        }
                        Text(currentPlane.second, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }

        // GCP Infrastructure
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f))
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text("Infraestructura GCP & Custodia Inmutable", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Text("Proyecto GCP: cantoriano-leyvajf", style = MaterialTheme.typography.bodySmall)
                Text("Bucket: gs://kumi-ghost-alef-g6-000155", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                Text(
                    text = "Piloto: ${pilotDevice.brand} ${pilotDevice.model} (${pilotDevice.deviceCode}) · ${pilotDevice.apkVariant} · ${pilotDevice.abiExpected} · NDK ${pilotDevice.ndkVersion}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
