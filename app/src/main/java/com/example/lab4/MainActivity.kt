package com.example.lab4

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etEpsilon = findViewById<EditText>(R.id.etEpsilon)
        val btnCalc   = findViewById<Button>(R.id.btnCalculate)
        val tvResult  = findViewById<TextView>(R.id.tvResult)

        btnCalc.setOnClickListener {
            val text = etEpsilon.text.toString().trim().replace(',', '.')
            val eps = text.toDoubleOrNull()

            if (eps == null || eps <= 0.0) {
                tvResult.text = "Ошибка: введите положительное число, например 1e-6"
                return@setOnClickListener
            }

            tvResult.text = calculateSeries(eps)
        }
    }
    private fun calculateSeries(eps: Double): String {
        return "—"
    }
}