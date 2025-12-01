package com.example.doga_application.screens

import android.util.Patterns
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.doga_application.data.User
import com.example.doga_application.data.UserRepository


@Composable
fun LoginScreen(navController: NavHostController, repo: UserRepository) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var stay by remember { mutableStateOf(false) }
    var passwordVisible by remember {mutableStateOf(value = false)}

    Column(modifier = Modifier.padding(20.dp)) {

        Text("Login", style = MaterialTheme.typography.headlineSmall)

        Spacer(Modifier.height(20.dp))

        Text("Email:")
        TextField(
            value = email,
            onValueChange = { email = it },
            modifier = Modifier.fillMaxWidth().padding(8.dp),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email
            )
        )
        Spacer(Modifier.height(12.dp))
        val emailValid = Patterns.EMAIL_ADDRESS.matcher(email).matches()
        Text(
            text = when {
                email.isEmpty() -> ""
                emailValid -> "Érvényes email cím!"
                else -> "Érvénytelen email cím!"
            },
            color = if (emailValid) Color(0XFF00C853) else
                Color(0XFFD50000)
        )
        Text("Jelszó:")
        TextField(
            value = password,
            onValueChange = { password = it },
            modifier = Modifier.fillMaxWidth().padding(8.dp),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            ),
            visualTransformation = if (passwordVisible)
                VisualTransformation.None
            else
                PasswordVisualTransformation(),
            trailingIcon = {
                val image = if (passwordVisible)
                    Icons.Default.Favorite
                else
                    Icons.Default.FavoriteBorder
                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(imageVector = image, contentDescription = "")
                }
            }
        )

        Row {
            Checkbox(checked = stay, onCheckedChange = { stay = it })
            Text("maradjon bejelentkevze")
        }

        Button(
            onClick = {
                val ok = repo.login(User(email, password), stay)
                if (ok) navController.navigate("home")

            }
        ) {
            Text("Login")
        }
    }
}
