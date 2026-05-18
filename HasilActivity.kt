package com.example.myapplication

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class HasilActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val nama = intent.getStringExtra("NAMA") ?: ""
        val nim = intent.getStringExtra("NIM") ?: ""
        val prodi = intent.getStringExtra("PRODI") ?: ""
        val email = intent.getStringExtra("EMAIL") ?: ""
        val semester = intent.getStringExtra("SEMESTER") ?: "" // Update 1: Tangkap data SEMESTER dari Intent

        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    HasilRegistrasiScreen(
                        nama = nama,
                        nim = nim,
                        prodi = prodi,
                        email = email,
                        semester = semester, // Update 2: Kirim data semester ke fungsi Composable
                        onOpenWebsite = {
                            // Update 3: Ganti URL ke website resmi Program Studi Teknik Informatika
                            val browserIntent = Intent(
                                Intent.ACTION_VIEW,
                                Uri.parse("https://ti.ummi.ac.id")
                            )
                            startActivity(browserIntent)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun HasilRegistrasiScreen(
    nama: String,
    nim: String,
    prodi: String,
    email: String,
    semester: String, // Update 4: Tambah parameter semester di Composable
    onOpenWebsite: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = "Hasil Registrasi Seminar",
            style = MaterialTheme.typography.headlineSmall
        )
        Spacer(modifier = Modifier.height(20.dp))
        Text(text = "Nama : $nama")
        Text(text = "NIM : $nim")
        Text(text = "Prodi : $prodi")
        Text(text = "Email : $email")
        Text(text = "Semester : $semester") // Update 5: Tampilkan text Semester di layar

        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = onOpenWebsite,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Buka Website Prodi")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewHasilRegistrasiScreen() {
    MaterialTheme{
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ){
            HasilRegistrasiScreen(
                nama = "Budi Santoso",
                nim = "2430511081",
                prodi = "Teknik Informatika",
                email = "budigaming@email.com",
                semester = "4", // Update 6: Tambah data dummy semester untuk Preview
                onOpenWebsite = {}
            )
        }
    }
}