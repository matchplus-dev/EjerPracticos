package com.example.ejerpracticos

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ConversorMonedaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_conversor_moneda)

        val etMonto = findViewById<EditText>(R.id.etMonto)
        val btnConvertir = findViewById<Button>(R.id.btnConvertir)
        val tvResultado = findViewById<TextView>(R.id.tvResultado)

        // Tasas ficticias para el ejemplo
        val eur = 0.92
        val mxn = 17.05
        val cop = 3900.0
        val ars = 840.0

        btnConvertir.setOnClickListener {
            val usd = etMonto.text.toString().toDoubleOrNull() ?: 0.0
            if (usd > 0) {
                val res = """
                    USD: $usd
                    EUR: ${String.format("%.2f", usd * eur)}
                    MXN: ${String.format("%.2f", usd * mxn)}
                    COP: ${String.format("%.2f", usd * cop)}
                    ARS: ${String.format("%.2f", usd * ars)}
                """.trimIndent()
                tvResultado.text = res
            } else {
                tvResultado.text = "Ingrese un monto en USD"
            }
        }
    }
}