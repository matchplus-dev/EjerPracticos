package com.example.ejerpracticos

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ContadorPalabrasActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_contador_palabras)

        val etTexto = findViewById<EditText>(R.id.etTexto)
        val btnContar = findViewById<Button>(R.id.btnContar)
        val tvResultado = findViewById<TextView>(R.id.tvResultado)

        btnContar.setOnClickListener {
            val texto = etTexto.text.toString().trim()
            if (texto.isNotEmpty()) {
                val palabras = texto.split("\\s+".toRegex()).size
                val caracteres = texto.length
                tvResultado.text = "Palabras: $palabras\nCaracteres: $caracteres"
            } else {
                tvResultado.text = "Palabras: 0\nCaracteres: 0"
            }
        }
    }
}