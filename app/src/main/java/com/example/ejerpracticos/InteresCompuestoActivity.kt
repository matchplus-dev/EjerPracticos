package com.example.ejerpracticos

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.pow

class InteresCompuestoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_interes_compuesto)

        val etCapital = findViewById<EditText>(R.id.etCapital)
        val etTasa = findViewById<EditText>(R.id.etTasa)
        val etAnios = findViewById<EditText>(R.id.etAnios)
        val btnCalcular = findViewById<Button>(R.id.btnCalcular)
        val tvResultado = findViewById<TextView>(R.id.tvResultado)

        btnCalcular.setOnClickListener {
            val p = etCapital.text.toString().toDoubleOrNull() ?: 0.0
            val r = (etTasa.text.toString().toDoubleOrNull() ?: 0.0) / 100
            val t = etAnios.text.toString().toIntOrNull() ?: 0

            if (p > 0 && r > 0 && t > 0) {
                val sb = StringBuilder()
                sb.append("Crecimiento año tras año:\n\n")
                for (i in 1..t) {
                    val monto = p * (1 + r).pow(i)
                    sb.append("Año $i: $%.2f\n".format(monto))
                }
                tvResultado.text = sb.toString()
            } else {
                tvResultado.text = "Ingrese datos válidos"
            }
        }
    }
}