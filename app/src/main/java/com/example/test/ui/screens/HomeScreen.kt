package com.example.test.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavHostController, repo: UserRepository, habit: Habit?, onDeleteHabit: () -> Unit) {

    val userName = repo.getName()
    val displayName = if (userName.isNullOrBlank()) "Ismeretlen felhasználó" else userName

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Habit Tracker App") },
                actions = {
                    IconButton(onClick = { navController.navigate("addHabit") }) {
                        Icon(Icons.Default.Add, contentDescription = "Szokás hozzáadása")
                    }
                    IconButton(onClick = { navController.navigate("settings") }) {
                        Icon(Icons.Default.Settings, contentDescription = "Beállítások")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding).padding(top = 40.dp, start = 20.dp, end = 20.dp)) {
            Text("Bejelentkezve: $displayName", style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(20.dp))
            // Szokás szekció
            Text("Szokás:", style = MaterialTheme.typography.titleMedium)
            val h = habit
            if (h != null) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("- ${h.name} (Cél: ${h.goal})", style = MaterialTheme.typography.bodyLarge)
                    Spacer(Modifier.width(8.dp))
                    IconButton(onClick = { onDeleteHabit() }) {
                        Icon(Icons.Default.Delete, contentDescription = "Szokás törlése")
                    }
                }
                Spacer(Modifier.height(10.dp))
                var completed by remember { mutableStateOf(false) }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Checkbox(checked = completed, onCheckedChange = { completed = it })
                    Text(if (completed) "Teljesítve" else "Ma még nem teljesítve", style = MaterialTheme.typography.bodyMedium)
                }
            } else {
                Text("Nincs szokás megadva", style = MaterialTheme.typography.bodyLarge)
            }
            Spacer(Modifier.height(20.dp))
            Button(onClick = {
                repo.logout()
                navController.navigate("login")
            }) {
                Text("Kijelentkezés")
            }
        }
    }
}
