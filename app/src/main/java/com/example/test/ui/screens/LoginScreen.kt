package com.example.test.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController


@Composable
fun LoginScreen(navController: NavHostController, repo: UserRepository) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var stay by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf("") }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier.align(Alignment.Center).padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("Bejelentkezés", style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(20.dp))
            Text("Email:")
            BasicTextField(
                value = email,
                onValueChange = { email = it },
                modifier = Modifier.fillMaxWidth().padding(8.dp)
            )
            Text("Jelszó:")
            BasicTextField(
                value = password,
                onValueChange = { password = it },
                modifier = Modifier.fillMaxWidth().padding(8.dp)
            )
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = stay, onCheckedChange = { stay = it })
                Text("Maradjak bejelentkezve")
            }
            if (error.isNotEmpty()) {
                Text(error, color = MaterialTheme.colorScheme.error)
            }
            Button(
                onClick = {
                    if (email.isBlank() || password.isBlank()) {
                        error = "Az email és jelszó megadása kötelező!"
                    } else {
                        val ok = repo.login(User(email, password), stay)
                        if (ok) navController.navigate("home")
                    }
                }
            ) {
                Text("Belépés")
            }
        }
    }
}
