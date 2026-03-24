package com.example.mytugas2

import android.os.Bundle
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val inputTest : EditText = findViewById(R.id.inputTest);
        val tinggiTest : EditText = findViewById(R.id.tinggiTest);
        val buttonTest : Button = findViewById(R.id.buttonTest);
        val outputTest : TextView = findViewById(R.id.outputTest);

        buttonTest.setOnClickListener {
            val inputText = inputTest.text.toString();
            val tinggiText = tinggiTest.text.toString();

            if (inputText.isEmpty() || tinggiText.isEmpty()) {
                outputTest.text = "Salah satu input atau keduanya kosong !";
            } else {
                val berat = inputText.toFloatOrNull();
                val tinggi = tinggiText.toFloatOrNull();
                if (berat == null || tinggi == null) {
                    outputTest.text = "Input harus berupa angka, bukan huruf !";
                } else {
                    val tinggiMeter = tinggi / 100.0
                    val bmi = berat / (tinggiMeter * tinggiMeter)

                    val kategori = when {
                        bmi < 18.5 -> "Kurus"
                        bmi < 25.0 -> "Normal"
                        bmi < 30.0 -> "Gemuk"
                        else -> "Obesitas"
                    }

                    if (kategori === "Kurus") {
                        outputTest.text = "Berat: $berat\nTinggi: $tinggi\nKategori: $kategori\n\nKurus bukannya tidak baik kawan, tapi rawan dibilang kurang gizi xixixi.";
                    } else if (kategori == "Normal") {
                        outputTest.text = "Berat: $berat\nTinggi: $tinggi\nKategori: $kategori\n\nMantap, ini dia berat badan ideal yang diimpikan banyak orang (kayaknya).";
                    } else if (kategori == "Gemuk") {
                        outputTest.text = "Berat: $berat\nTinggi: $tinggi\nKategori: $kategori\n\nAlamak, sebaiknya diet kawanku sebelum keterusan sampe obesitas.";
                    } else {
                        outputTest.text = "OMAKK !!!\n\nBerat: $berat\nTinggi: $tinggi\nKategori: $kategori\n\nSebaiknya jangan gegabah kawan, segala macam penyakit mengintai.";
                    }
                }
            }
        }
    }
}