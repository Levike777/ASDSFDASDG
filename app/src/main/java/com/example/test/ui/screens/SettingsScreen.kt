package com.example.test.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.material3.Switch
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController


@Composable
fun SettingsScreen(navController: NavHostController, repo: SettingsRepository) {

    var fontSize by remember { mutableStateOf(repo.getFontSize()) }
    var darkMode by remember { mutableStateOf(repo.isDarkMode()) }

    Column(modifier = Modifier.padding(20.dp)) {

        Text("Beállítások", style = MaterialTheme.typography.headlineSmall)

        Spacer(Modifier.height(20.dp))

        // 🔙 Vissza a HomeScreenre
        Button(onClick = { navController.navigate("home")
        }) {
            Text("Vissza")
        }

        Spacer(Modifier.height(20.dp))

        Text("Betűméret: ${fontSize.toInt()}")
        Slider(
            value = fontSize,
            onValueChange = {
                fontSize = it
                repo.saveFontSize(it)
            },
            valueRange = 12f..30f
        )

        Spacer(Modifier.height(20.dp))

        Row {
            Switch(
                checked = darkMode,
                onCheckedChange = {
                    darkMode = it
                    repo.saveDarkMode(it)
                }
            )
            Text("Sötét mód")
        }
    }
}
