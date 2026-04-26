package com.example.ejerpracticos

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class NumerosPrimosActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_numeros_primos)

        val etLimite = findViewById<EditText>(R.id.etLimite)
        val btnGenerar = findViewById<Button>(R.id.btnGenerar)
        val tvResultado = findViewById<TextView>(R.id.tvResultado)

        btnGenerar.setOnClickListener {
            val limite = etLimite.text.toString().toIntOrNull()
            if (limite != null && limite >= 2) {
                val primos = mutableListOf<Int>()
                for (num in 2..limite) {
                    if (esPrimo(num)) {
                        primos.add(num)
                    }
                }
                tvResultado.text = primos.joinToString(", ")
            } else {
                tvResultado.text = "Ingrese un límite válido (mínimo 2)"
            }
        }
    }

    private fun esPrimo(n: Int): Boolean {
        if (n < 2) return false
        for (i in 2..Math.sqrt(n.toDouble()).toInt()) {
            if (n % i == 0) return false
        }
        return true
    }
}