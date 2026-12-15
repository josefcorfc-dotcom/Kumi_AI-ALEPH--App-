package com.example.ui

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CantorMatrixView(
    cantorFactorN: Float,
    onFactorChange: (Float) -> Unit,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "fractal_pulse")
    val pulsePhase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(3000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "phase"
    )

    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f)
        ),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Matriz Fractal de Cantor (SQ-3000)",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Badge(containerColor = MaterialTheme.colorScheme.primaryContainer) {
                    Text("n = %.4f".format(cantorFactorN))
                }
            }

            Text(
                text = "Ecuación: ∞ - n = NeuroBIN",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.secondary
            )

            // Canvas rendering Cantor Fractal / Neural Binary Pulses
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(180.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color(0xFF0F172A)) // Deep tech dark
                    .padding(8.dp)
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val width = size.width
                    val height = size.height
                    val levels = 5

                    fun drawCantor(left: Float, right: Float, y: Float, depth: Int) {
                        if (depth <= 0 || right - left < 2f) return
                        val segmentWidth = right - left
                        val third = segmentWidth / 3f

                        // Draw line segment
                        drawLine(
                            color = Color(0xFF38BDF8).copy(alpha = 0.4f + (depth * 0.12f)),
                            start = Offset(left, y),
                            end = Offset(right, y),
                            strokeWidth = 4f
                        )

                        // Add bio-neural vertical connectors
                        if (depth > 1) {
                            drawLine(
                                color = Color(0xFFF43F5E).copy(alpha = 0.3f + pulsePhase * 0.2f),
                                start = Offset((left + right) / 2f, y),
                                end = Offset((left + right) / 2f, y + 20f),
                                strokeWidth = 2f
                            )
                        }

                        val nextY = y + (height / (levels + 1))
                        drawCantor(left, left + third, nextY, depth - 1)
                        drawCantor(right - third, right, nextY, depth - 1)
                    }

                    val effectiveDepth = (3 + (cantorFactorN * 500).toInt()).coerceIn(1, 6)
                    drawCantor(20f, width - 20f, 25f, effectiveDepth)
                }

                // Overlay watermark / legend inside canvas
                Text(
                    text = "Neuro (Seres Vivos) + Bin (Código Computacional)",
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White.copy(alpha = 0.7f),
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 6.dp)
                )
            }

            // Slider to control factor n
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = "Control de Factor de Recursión (n)",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Slider(
                    value = cantorFactorN,
                    onValueChange = onFactorChange,
                    valueRange = 0.0001f..0.01f,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            // Attribution & ORCID
            Card(
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f)
                ),
                shape = RoundedCornerShape(10.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(10.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "Operador: José Francisco Cantoriano Leyva (CALF8712186T5)",
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Text(
                        text = "ORCID: https://orcid.org/0009-0007-6963-1205",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = "Postulado: ∞ - n = NeuroBIN | Nodo MX-SQ-3000",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}
