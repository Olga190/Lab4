package com.example.lab4

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import kotlin.math.abs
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
        var sum = 0.0
        var n = 1L
        var added = 0
        var iterations = 0
        var lastAdded = 0.0

        while (true) {
            iterations++
            val nD = n.toDouble()
            val term = 1.0 / (nD * nD)
            if (abs(term) < eps) break
            sum += term
            lastAdded = term
            added++
            n++
        }
        return buildString {
            appendLine("Точность ε = $eps")
            appendLine()
            appendLine("Сумма S = $sum")
            appendLine("Последнее учтённое слагаемое = $lastAdded")
            appendLine("Количество повторений цикла = $iterations")
        }
    }
}