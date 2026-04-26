package com.example.ejerpracticos

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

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

        findViewById<Button>(R.id.btnEx1).setOnClickListener {
            startActivity(Intent(this, AreaPerimetroActivity::class.java))
        }
        findViewById<Button>(R.id.btnEx2).setOnClickListener {
            startActivity(Intent(this, ConversorTemperaturaActivity::class.java))
        }
        findViewById<Button>(R.id.btnEx3).setOnClickListener {
            startActivity(Intent(this, TablaMultiplicarActivity::class.java))
        }
        findViewById<Button>(R.id.btnEx4).setOnClickListener {
            startActivity(Intent(this, CalculadoraIMCActivity::class.java))
        }
        findViewById<Button>(R.id.btnEx5).setOnClickListener {
            startActivity(Intent(this, NumerosPrimosActivity::class.java))
        }
        findViewById<Button>(R.id.btnEx6).setOnClickListener {
            startActivity(Intent(this, AdivinaNumeroActivity::class.java))
        }
        findViewById<Button>(R.id.btnEx7).setOnClickListener {
            startActivity(Intent(this, InteresCompuestoActivity::class.java))
        }
        findViewById<Button>(R.id.btnEx8).setOnClickListener {
            startActivity(Intent(this, ConversorMonedaActivity::class.java))
        }
    }
}