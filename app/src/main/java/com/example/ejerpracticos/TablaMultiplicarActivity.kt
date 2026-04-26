package com.example.ejerpracticos

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class TablaMultiplicarActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tabla_multiplicar)

        val etNumero = findViewById<EditText>(R.id.etNumero)
        val btnGenerar = findViewById<Button>(R.id.btnGenerar)
        val tvResultado = findViewById<TextView>(R.id.tvResultado)

        btnGenerar.setOnClickListener {
            val num = etNumero.text.toString().toIntOrNull()
            if (num != null) {
                val tabla = StringBuilder()
                for (i in 1..10) {
                    tabla.append("$num x $i = ${num * i}\n")
                }
                tvResultado.text = tabla.toString()
            } else {
                tvResultado.text = "Ingrese un número válido"
            }
        }
    }
}