package com.luxor.launcher

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(colorScheme = darkColorScheme()) {
                Surface(modifier = Modifier.fillMaxSize()) {
                    LuxorLauncherScreen()
                }
            }
        }
    }
}

@Composable
fun LuxorLauncherScreen() {
    val context = LocalContext.current
    val versions = listOf("1.21.4 - Fabric", "1.20.1 - Forge", "1.19.2 - Vanilla")
    val renderers = listOf("MobileGlues", "NG-GL4ES", "Mesa Zink")

    var selectedVersion by remember { mutableStateOf(versions.first()) }
    var selectedRenderer by remember { mutableStateOf(renderers.first()) }

    Row(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        // Panel Kiri: Pilihan Versi & Renderer
        Column(
            modifier = Modifier.weight(1.5f),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Luxor Launcher", style = MaterialTheme.typography.headlineSmall)

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Pilih Versi", style = MaterialTheme.typography.titleMedium)
                    versions.forEach { ver ->
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            RadioButton(
                                selected = selectedVersion == ver,
                                onClick = { selectedVersion = ver }
                            )
                            Text(ver)
                        }
                    }
                }
            }

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("Renderer", style = MaterialTheme.typography.titleMedium)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        renderers.forEach { renderer ->
                            FilterChip(
                                selected = selectedRenderer == renderer,
                                onClick = { selectedRenderer = renderer },
                                label = { Text(renderer) }
                            )
                        }
                    }
                }
            }
        }

        // Panel Kanan: Tombol Play
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight(),
            verticalArrangement = Arrangement.Bottom,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Siap: $selectedVersion", style = MaterialTheme.typography.bodyMedium)
            Text("Grafis: $selectedRenderer", style = MaterialTheme.typography.bodySmall)
            Spacer(modifier = Modifier.height(12.dp))
            Button(
                onClick = {
                    Toast.makeText(
                        context,
                        "Menyiapkan $selectedVersion dengan $selectedRenderer...",
                        Toast.LENGTH_SHORT
                    ).show()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Text("PLAY")
            }
        }
    }
}
