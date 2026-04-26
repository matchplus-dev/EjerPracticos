package com.example.ejerpracticos

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ValidadorPasswordActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_validador_password)

        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnValidar = findViewById<Button>(R.id.btnValidar)
        val tvResultado = findViewById<TextView>(R.id.tvResultado)

        btnValidar.setOnClickListener {
            val password = etPassword.text.toString()
            
            val tieneOcho = password.length >= 8
            val tieneMayuscula = password.any { it.isUpperCase() }
            val tieneNumero = password.any { it.isDigit() }

            if (tieneOcho && tieneMayuscula && tieneNumero) {
                tvResultado.text = "¡Contraseña Segura!"
                tvResultado.setTextColor(Color.GREEN)
            } else {
                val mensaje = StringBuilder("Contraseña Débil:\n")
                if (!tieneOcho) mensaje.append("- Falta longitud (mín. 8)\n")
                if (!tieneMayuscula) mensaje.append("- Falta una mayúscula\n")
                if (!tieneNumero) mensaje.append("- Falta un número\n")
                
                tvResultado.text = mensaje.toString()
                tvResultado.setTextColor(Color.RED)
            }
        }
    }
}