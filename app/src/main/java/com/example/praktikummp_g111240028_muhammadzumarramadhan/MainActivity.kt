package com.example.praktikummp_g111240028_muhammadzumarramadhan

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.EditText
import android.widget.Button
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inisialisasi Objek Activity
        val inputNIM = findViewById<EditText>(R.id.inputNIM)
        val inputPassword = findViewById<EditText>(R.id.inputPassword)
        val btnMasuk = findViewById<Button>(R.id.btnMasuk)
        val btnDaftar = findViewById<Button>(R.id.btnDaftar)
        val btnTutup = findViewById<Button>(R.id.btnTutup)

        btnMasuk.setOnClickListener {
            val dataNIM: String = inputNIM.text.toString()
            val dataPassword: String = inputPassword.text.toString()
            // Tampilkan Hasil
            Toast.makeText(applicationContext, "$dataNIM $dataPassword", Toast.LENGTH_SHORT).show()
        }

        btnDaftar.setOnClickListener {
            // Tambahkan aksi untuk tombol daftar di sini
        }

        btnTutup.setOnClickListener {
            // Perintahkan Activity untuk Selesai
            finish()
        }
    }
}