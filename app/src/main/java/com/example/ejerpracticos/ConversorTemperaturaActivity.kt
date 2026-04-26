package com.example.ejerpracticos

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class ConversorTemperaturaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_conversor_temperatura)

        val spinner = findViewById<Spinner>(R.id.spinnerConversion)
        val etTemp = findViewById<EditText>(R.id.etTemperatura)
        val btnConvertir = findViewById<Button>(R.id.btnConvertir)
        val tvResultado = findViewById<TextView>(R.id.tvResultado)

        btnConvertir.setOnClickListener {
            val temp = etTemp.text.toString().toDoubleOrNull()
            if (temp != null) {
                val result = if (spinner.selectedItemPosition == 0) {
                    (temp * 9/5) + 32 // C to F
                } else {
                    (temp - 32) * 5/9 // F to C
                }
                tvResultado.text = "Resultado: %.2f".format(result)
            } else {
                Toast.makeText(this, "Ingrese un valor válido", Toast.LENGTH_SHORT).show()
            }
        }
    }
}