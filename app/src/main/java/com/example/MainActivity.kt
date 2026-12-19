package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Hub
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.SmartToy
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.data.NeurobinViewModel
import com.example.ui.DashboardScreen
import com.example.ui.GeminiAuditScreen
import com.example.ui.KumiEngineScreen
import com.example.ui.KumiUiScreen
import com.example.ui.MapScreen
import com.example.ui.TopologyScreen
import com.example.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    private val viewModel: NeurobinViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                var currentTab by remember { mutableIntStateOf(0) }
                val telemetry by viewModel.telemetry.collectAsState()
                val runtimeStatus by viewModel.runtimeStatus.collectAsState()
                val cantorFactorN by viewModel.cantorFactorN.collectAsState()
                val aiAuditState by viewModel.aiAuditState.collectAsState()

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        NavigationBar {
                            NavigationBarItem(
                                selected = currentTab == 0,
                                onClick = { currentTab = 0 },
                                icon = { Icon(Icons.Default.Dashboard, contentDescription = "Telemetría") },
                                label = { Text("Telemetría") }
                            )
                            NavigationBarItem(
                                selected = currentTab == 1,
                                onClick = { currentTab = 1 },
                                icon = { Icon(Icons.Default.Layers, contentDescription = "Kumi Engine") },
                                label = { Text("Engine") }
                            )
                            NavigationBarItem(
                                selected = currentTab == 2,
                                onClick = { currentTab = 2 },
                                icon = { Icon(Icons.Default.SmartToy, contentDescription = "Kumi-UI") },
                                label = { Text("Kumi-UI") }
                            )
                            NavigationBarItem(
                                selected = currentTab == 3,
                                onClick = { currentTab = 3 },
                                icon = { Icon(Icons.Default.Hub, contentDescription = "Topología") },
                                label = { Text("Topología") }
                            )
                            NavigationBarItem(
                                selected = currentTab == 4,
                                onClick = { currentTab = 4 },
                                icon = { Icon(Icons.Default.Psychology, contentDescription = "IA Neural") },
                                label = { Text("IA Neural") }
                            )
                            NavigationBarItem(
                                selected = currentTab == 5,
                                onClick = { currentTab = 5 },
                                icon = { Icon(Icons.Default.Map, contentDescription = "Ubicación Maps") },
                                label = { Text("Mapa") }
                            )
                        }
                    }
                ) { innerPadding ->
                    when (currentTab) {
                        0 -> DashboardScreen(
                            telemetry = telemetry,
                            runtimeStatus = runtimeStatus,
                            cantorFactorN = cantorFactorN,
                            onFactorChange = { viewModel.updateCantorFactor(it) },
                            aiAuditState = aiAuditState,
                            onRequestAudit = { viewModel.requestQuantumAudit() },
                            modifier = Modifier.padding(innerPadding)
                        )
                        1 -> KumiEngineScreen(
                            pilotDevice = telemetry.pilotDevice,
                            modifier = Modifier.padding(innerPadding)
                        )
                        2 -> KumiUiScreen(
                            modifier = Modifier.padding(innerPadding)
                        )
                        3 -> TopologyScreen(
                            modifier = Modifier.padding(innerPadding)
                        )
                        4 -> GeminiAuditScreen(
                            modifier = Modifier.padding(innerPadding)
                        )
                        5 -> MapScreen(
                            modifier = Modifier.padding(innerPadding)
                        )
                    }
                }
            }
        }
    }
}
