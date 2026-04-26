package com.example.ejerpracticos

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.PI
import kotlin.math.pow

class AreaPerimetroActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_area_perimetro)

        val rgFiguras = findViewById<RadioGroup>(R.id.rgFiguras)
        val etMedida1 = findViewById<EditText>(R.id.etMedida1)
        val etMedida2 = findViewById<EditText>(R.id.etMedida2)
        val btnCalcular = findViewById<Button>(R.id.btnCalcular)
        val tvResultado = findViewById<TextView>(R.id.tvResultado)

        rgFiguras.setOnCheckedChangeListener { _, checkedId ->
            when (checkedId) {
                R.id.rbCirculo -> {
                    etMedida1.hint = "Radio"
                    etMedida2.visibility = View.GONE
                }
                R.id.rbRectangulo -> {
                    etMedida1.hint = "Base"
                    etMedida2.hint = "Altura"
                    etMedida2.visibility = View.VISIBLE
                }
                R.id.rbTriangulo -> {
                    etMedida1.hint = "Base"
                    etMedida2.hint = "Altura"
                    etMedida2.visibility = View.VISIBLE
                }
            }
        }

        btnCalcular.setOnClickListener {
            val m1 = etMedida1.text.toString().toDoubleOrNull() ?: 0.0
            val m2 = etMedida2.text.toString().toDoubleOrNull() ?: 0.0
            var area = 0.0
            var perimetro = 0.0

            when (rgFiguras.checkedRadioButtonId) {
                R.id.rbCirculo -> {
                    area = PI * m1.pow(2)
                    perimetro = 2 * PI * m1
                }
                R.id.rbRectangulo -> {
                    area = m1 * m2
                    perimetro = 2 * (m1 + m2)
                }
                R.id.rbTriangulo -> {
                    area = (m1 * m2) / 2
                    // Simplificación para el perímetro del triángulo (asumiendo equilátero para el ejemplo o pidiendo lados)
                    perimetro = 3 * m1 
                }
            }
            tvResultado.text = "Área: %.2f\nPerímetro: %.2f".format(area, perimetro)
        }
    }
}