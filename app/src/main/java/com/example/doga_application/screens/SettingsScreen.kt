package com.example.doga_application.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@Composable
fun SettingsScreen(navController: NavHostController, repo: SettingsRepository) {

    var fontSize by remember { mutableStateOf(repo.getFontSize()) }
    var darkMode by remember { mutableStateOf(repo.isDarkMode()) }

    Column(modifier = Modifier.padding(20.dp)) {

        Text("Settings", style = MaterialTheme.typography.headlineSmall)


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

        Button(onClick = { navController.navigate("Home")
        }) {
            Text("Vissza")
        }
        Spacer(Modifier.height(20.dp))
        Row {
            Switch(
                checked = darkMode,
                onCheckedChange = {
                    darkMode = it
                    repo.saveDarkMode(it)
                }
            )
            Text("Dark mode")
        }
    }
}
