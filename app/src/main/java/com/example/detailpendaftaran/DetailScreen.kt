package com.example.detailpendaftaran

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun DetailScreen(userData: UserData, onLogout: () -> Unit) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Detail Pengguna") }) }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Selamat Datang ${userData.nama}!", style = MaterialTheme.typography.h6)

            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("NIM: ${userData.nim}")
                    Text("Nama: ${userData.nama}")
                    Text("Email: ${userData.email}")
                    Text("Alamat: ${userData.alamat}")
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Button(onClick = onLogout, modifier = Modifier.fillMaxWidth()) {
                Text("LOGOUT")
            }
        }
    }
}
