package com.example.detailpendaftaran

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp

@Composable
fun LoginScreen(userData: UserData, onNavigateToDetail: () -> Unit) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf("") }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Login") }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = password, onValueChange = { password = it }, label = { Text("Password") }, visualTransformation = PasswordVisualTransformation(), modifier = Modifier.fillMaxWidth())

            if (errorMessage.isNotEmpty()) {
                Text(text = errorMessage, color = MaterialTheme.colors.error)
            }

            Button(
                onClick = {
                    when {
                        email.isEmpty() || password.isEmpty() ->
                            errorMessage = "Email dan Password harus diisi"
                        email != userData.email || password != userData.password ->
                            errorMessage = "Email atau Password salah"
                        else -> {
                            errorMessage = ""
                            onNavigateToDetail()
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("LOGIN")
            }
        }
    }
}
