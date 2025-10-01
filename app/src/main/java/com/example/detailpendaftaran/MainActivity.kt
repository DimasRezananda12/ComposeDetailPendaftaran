package com.example.detailpendaftaran

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.compose.material.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PendaftaranApp()
        }
    }
}

@Composable
fun PendaftaranApp() {
    var currentScreen by remember { mutableStateOf("pendaftaran") }
    var userData by remember { mutableStateOf(UserData()) }

    when (currentScreen) {
        "pendaftaran" -> PendaftaranScreen(
            onNavigateToLogin = { data ->
                userData = data
                currentScreen = "login"
            }
        )
        "login" -> LoginScreen(
            userData = userData,
            onNavigateToDetail = { currentScreen = "detail" }
        )
        "detail" -> DetailScreen(
            userData = userData,
            onLogout = { currentScreen = "pendaftaran" }
        )
    }
}

data class UserData(
    val nim: String = "",
    val nama: String = "",
    val email: String = "",
    val alamat: String = "",
    val password: String = ""
)
