package com.example.doga_application.screens

import com.example.doga_application.data.UserRepository


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@Composable
fun HomeScreen(navController: NavHostController, repo: UserRepository) {

    var newTask by remember { mutableStateOf("") }
    var tasks by remember { mutableStateOf(listOf<Pair<String, Boolean>>()) }
    var ujCel by remember { mutableStateOf("") }
    var cels by remember { mutableStateOf(listOf<String>()) }


    Column(modifier = Modifier.padding(20.dp)) {

        Text("Bejelentkezve: ${repo.getName()}", style = MaterialTheme.typography.headlineSmall)

        Spacer(Modifier.height(20.dp))

        Row {
            Button(onClick = { navController.navigate("settings") }) {
                Text("Beállítások")
            }
            Spacer(Modifier.width(10.dp))
            Button(onClick = {
                repo.logout()
                navController.navigate("login")
            }) {
                Text("Kijelentkezés")
            }
        }

        Spacer(Modifier.height(20.dp))

        OutlinedTextField(
            value = newTask,
            onValueChange = { newTask = it },
            label = { Text("Új feladat") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value=ujCel,
            onValueChange = { ujCel = it },
            label = { Text("Új cél") },
            modifier = Modifier.fillMaxWidth()

        )


        Spacer(Modifier.height(10.dp))

        Button(onClick = {
            if (newTask.isNotBlank()) {
                tasks = tasks + Pair(newTask, false)
                newTask = ""
            }
            if (ujCel.isNotBlank()) {
                cels = cels + ujCel
                ujCel = ""
            }
        }) {
            Text("Hozzáadás")
        }

        Spacer(Modifier.height(20.dp))

        Text("Feladatok", style = MaterialTheme.typography.titleLarge)
        LazyColumn {
            itemsIndexed(tasks) { index, item ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = item.second,
                        onCheckedChange = { checked ->
                            tasks = tasks.toMutableList().also {
                                it[index] = it[index].copy(second = checked)
                            }
                        }
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(item.first, modifier = Modifier.weight(1f))
                    IconButton(onClick = {
                        tasks = tasks.toMutableList().also {
                            it.removeAt(index)
                        }
                    }) {
                        Icon(Icons.Filled.Delete, contentDescription = "Feladat törlése")
                    }
                }
            }
        }
        Spacer(Modifier.height(20.dp))
        Text("Célok", style = MaterialTheme.typography.titleLarge)
        LazyColumn {
            itemsIndexed(cels) { index, cel ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = cel, modifier = Modifier.weight(1f))
                    IconButton(onClick = {
                        cels = cels.toMutableList().also { it.removeAt(index) }
                    }) {
                        Icon(Icons.Filled.Delete, contentDescription = "Cél törlése")
                    }
                }
            }
        }
    }
}