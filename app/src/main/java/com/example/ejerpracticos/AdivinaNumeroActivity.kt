package com.example.ejerpracticos

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class AdivinaNumeroActivity : AppCompatActivity() {
    private var numeroSecreto = 0
    private var intentos = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_adivina_numero)

        val etAdivina = findViewById<EditText>(R.id.etAdivina)
        val btnIntentar = findViewById<Button>(R.id.btnIntentar)
        val tvPista = findViewById<TextView>(R.id.tvPista)
        val tvIntentos = findViewById<TextView>(R.id.tvIntentos)
        val btnReiniciar = findViewById<Button>(R.id.btnReiniciar)

        nuevoJuego(tvPista, tvIntentos, btnReiniciar, btnIntentar)

        btnIntentar.setOnClickListener {
            val userNum = etAdivina.text.toString().toIntOrNull()
            if (userNum != null) {
                intentos++
                tvIntentos.text = "Intentos: $intentos"
                when {
                    userNum > numeroSecreto -> tvPista.text = "El número es menor"
                    userNum < numeroSecreto -> tvPista.text = "El número es mayor"
                    else -> {
                        tvPista.text = "¡FELICIDADES! Adivinaste el $numeroSecreto"
                        btnReiniciar.visibility = View.VISIBLE
                        btnIntentar.isEnabled = false
                    }
                }
                etAdivina.text.clear()
            }
        }

        btnReiniciar.setOnClickListener {
            nuevoJuego(tvPista, tvIntentos, btnReiniciar, btnIntentar)
        }
    }

    private fun nuevoJuego(tvPista: TextView, tvIntentos: TextView, btnReiniciar: Button, btnIntentar: Button) {
        numeroSecreto = (1..100).random()
        intentos = 0
        tvPista.text = "¡Suerte!"
        tvIntentos.text = "Intentos: 0"
        btnReiniciar.visibility = View.GONE
        btnIntentar.isEnabled = true
    }
}