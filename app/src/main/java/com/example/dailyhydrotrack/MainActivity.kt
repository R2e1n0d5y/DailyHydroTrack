package com.example.dailyhydrotrack

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etBeratBadan = findViewById<EditText>(R.id.etBeratBadan)
        val btnHitung = findViewById<Button>(R.id.btnHitung)
        val tvHasil = findViewById<TextView>(R.id.tvHasil)

        btnHitung.setOnClickListener {
            val inputBerat = etBeratBadan.text.toString()

            if (inputBerat.isEmpty()) {
                Toast.makeText(this, "Berat badan harus diisi!", Toast.LENGTH_SHORT).show()
            } else {
                val berat = inputBerat.toDouble()
                val kebutuhanMl = berat * 30
                val kebutuhanLiter = kebutuhanMl / 1000

                tvHasil.text = "Kebutuhan air per hari:\n${kebutuhanMl.toInt()} ml\n%.2f liter"
                    .format(kebutuhanLiter)
            }
        }
    }
}