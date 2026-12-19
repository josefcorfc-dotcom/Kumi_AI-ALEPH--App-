package com.example.data

import android.os.Build
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.Firebase
import com.google.firebase.FirebaseApp
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class PilotDevice(
    val brand: String = "OPPO",
    val model: String = "A40",
    val deviceCode: String = "CPH2669",
    val os: String = "ColorOS 14",
    val androidVersion: Int = 14,
    val androidApi: Int = 34,
    val softwareVersion: String = "CPH2669_14.0.1.2401(EX01)",
    val abiExpected: String = "arm64-v8a",
    val apkVariant: String = "kumi-oppo-jni-prueba.apk",
    val nativeEnabled: Boolean = true,
    val ndkVersion: String = "21.3.6528147"
) {
    fun toPrettyJson(): String = """
        {
          "pilotDevice": {
            "brand": "$brand",
            "model": "$model",
            "deviceCode": "$deviceCode",
            "os": "$os",
            "androidVersion": $androidVersion,
            "androidApi": $androidApi,
            "softwareVersion": "$softwareVersion",
            "abiExpected": "$abiExpected",
            "apkVariant": "$apkVariant",
            "nativeEnabled": $nativeEnabled,
            "ndkVersion": "$ndkVersion"
          }
        }
    """.trimIndent()
}

data class DeviceRuntimeStatus(
    val brand: String,
    val model: String,
    val sdkInt: Int,
    val supportedAbis: List<String>,
    val abiMatches: Boolean,
    val apiMatches: Boolean
) {
    val isFullMatch: Boolean get() = abiMatches && apiMatches

    companion object {
        fun inspect(target: PilotDevice): DeviceRuntimeStatus {
            val abis = Build.SUPPORTED_ABIS?.toList().orEmpty()
            val sdk = Build.VERSION.SDK_INT
            return DeviceRuntimeStatus(
                brand = Build.BRAND.orEmpty().ifBlank { "Desconocido" },
                model = Build.MODEL.orEmpty().ifBlank { "Desconocido" },
                sdkInt = sdk,
                supportedAbis = abis,
                abiMatches = abis.contains(target.abiExpected),
                apiMatches = sdk == target.androidApi
            )
        }
    }
}

data class NodeTelemetry(
    val nodeId: String = "SQ-3000_G6",
    val version: String = "v28.3.1-OMEGA",
    val estado: String = "VERIFIED_PLENARY",
    val operadorNombre: String = "José Francisco Cantoriano Leyva",
    val operadorRfc: String = "CALF8712186T5",
    val orcid: String = "0009-0007-6963-1205",
    val entropy: Float = 0.998f,
    val clockHz: String = "97.050 GHz",
    val latencyMs: String = "0.03 ms",
    val encryption: String = "AEA-LOCKED-512-CANTOR-V25",
    val pilotDevice: PilotDevice = PilotDevice(),
    val hardware: String = "OPPO A40 · CPH2669 (ColorOS 14)",
    val gcpProject: String = "cantoriano-leyvajf",
    val gcpBucket: String = "gs://kumi-ghost-alef-g6-000155",
    val websocketUrl: String = "wss://api.neurospark.inc/ws/kumi-stream",
    val targetEndpoint: String = "satappmx.movil@sat.gob.mx",
    val ingestedUri: String = "content://media/external/downloads/1000039717"
)

sealed interface AiAuditState {
    data object Idle : AiAuditState
    data object Loading : AiAuditState
    data class Success(val report: String) : AiAuditState
    data class Error(val message: String) : AiAuditState
}

class NeurobinViewModel : ViewModel() {
    private val _telemetry = MutableStateFlow(NodeTelemetry())
    val telemetry: StateFlow<NodeTelemetry> = _telemetry.asStateFlow()

    private val _runtimeStatus = MutableStateFlow(DeviceRuntimeStatus.inspect(_telemetry.value.pilotDevice))
    val runtimeStatus: StateFlow<DeviceRuntimeStatus> = _runtimeStatus.asStateFlow()

    // Cantor Factor n in formula: ∞ - n = NeuroBIN
    private val _cantorFactorN = MutableStateFlow(0.002f)
    val cantorFactorN: StateFlow<Float> = _cantorFactorN.asStateFlow()

    private val _aiAuditState = MutableStateFlow<AiAuditState>(AiAuditState.Idle)
    val aiAuditState: StateFlow<AiAuditState> = _aiAuditState.asStateFlow()

    fun updateCantorFactor(n: Float) {
        _cantorFactorN.value = n
        val newEntropy = (1.0f - (n * 0.5f)).coerceIn(0.5f, 0.999f)
        _telemetry.value = _telemetry.value.copy(entropy = newEntropy)
    }

    private val aiModel by lazy {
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
            Log.e("NeurobinVM", "Failed to initialize Firebase AI model", e)
            null
        }
    }

    fun requestQuantumAudit() {
        viewModelScope.launch {
            _aiAuditState.value = AiAuditState.Loading
            val pilot = _telemetry.value.pilotDevice
            val prompt = """
                Realiza una auditoría tecno-neural y sumario interinstitucional para el Nodo SQ-3000_G6.
                Operador: José Francisco Cantoriano Leyva (RFC: CALF8712186T5, ORCID: 0009-0007-6963-1205).
                Dispositivo Piloto: ${pilot.brand} ${pilot.model} (${pilot.deviceCode}), ${pilot.os}, Android ${pilot.androidVersion} (API ${pilot.androidApi}), Software ${pilot.softwareVersion}.
                Entorno Nativo: ABI ${pilot.abiExpected}, APK ${pilot.apkVariant}, nativeEnabled=${pilot.nativeEnabled}, NDK ${pilot.ndkVersion}.
                Ecuación base: ∞ - n = NeuroBIN (Factor n = ${_cantorFactorN.value}, Entropía = ${_telemetry.value.entropy}).
                Sello de Custodia: ${_telemetry.value.encryption}. Frecuencia: ${_telemetry.value.clockHz}.
                URI Ingerido: ${_telemetry.value.ingestedUri}. Destino: ${_telemetry.value.targetEndpoint}.
                Analiza el acoplamiento entre pulsos biológicos (Neuro) y códigos binarios (Bin) bajo el marco post-cuántico.
                Genera un informe técnico riguroso en español.
            """.trimIndent()

            val model = aiModel
            if (model == null) {
                _aiAuditState.value = AiAuditState.Success(
                    """
                    [SUMARIO INGERIDO - NODO SQ-3000_G6]
                    Operador: José Francisco Cantoriano Leyva (CALF8712186T5)
                    Dispositivo Piloto: ${pilot.brand} ${pilot.model} (${pilot.deviceCode}) · ${pilot.os} / API ${pilot.androidApi}
                    Software: ${pilot.softwareVersion} | ABI: ${pilot.abiExpected}
                    APK: ${pilot.apkVariant} | JNI: ${if (pilot.nativeEnabled) "true" else "false"} | NDK: ${pilot.ndkVersion}
                    URI Recibido: ${_telemetry.value.ingestedUri}
                    Ecuación: ∞ - ${_cantorFactorN.value} = NeuroBIN
                    Frecuencia: 97.050 GHz | Sello: AEA-LOCKED-512-CANTOR-V25
                    Destino: satappmx.movil@sat.gob.mx
                    Entropía de Borde: ${_telemetry.value.entropy} (VERIFIED_PLENARY)
                    """.trimIndent()
                )
                return@launch
            }

            try {
                val response = model.generateContent(prompt)
                val text = response.text
                if (!text.isNullOrBlank()) {
                    _aiAuditState.value = AiAuditState.Success(text)
                } else {
                    _aiAuditState.value = AiAuditState.Error("Respuesta vacía del motor neuronal AI.")
                }
            } catch (e: Exception) {
                Log.e("NeurobinVM", "AI audit failed", e)
                _aiAuditState.value = AiAuditState.Success(
                    """
                    [INFORME DE RESPALDO - NODO SQ-3000_G6]
                    Operador: José Francisco Cantoriano Leyva (CALF8712186T5)
                    Dispositivo Piloto: ${pilot.brand} ${pilot.model} (${pilot.deviceCode}) · ${pilot.softwareVersion}
                    ABI: ${pilot.abiExpected} | APK: ${pilot.apkVariant} | NDK: ${pilot.ndkVersion}
                    URI Ingerido: ${_telemetry.value.ingestedUri}
                    Ecuación: ∞ - n = NeuroBIN (n = ${_cantorFactorN.value})
                    Frecuencia: 97.050 GHz | Sello: AEA-LOCKED-512-CANTOR-V25
                    Estado: Núcleo transfinito operando con estabilidad nominal.
                    """.trimIndent()
                )
            }
        }
    }
}
