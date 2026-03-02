package com.example.bmicalc

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.bmicalc.databinding.ActivityResultBinding

class ResultActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResultBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val name     = intent.getStringExtra("NAME") ?: ""
        val age      = intent.getIntExtra("AGE", 0)
        val heightCm = intent.getDoubleExtra("HEIGHT_CM", 0.0)
        val weightKg = intent.getDoubleExtra("WEIGHT_KG", 0.0)

        val heightM = heightCm / 100.0
        val bmi     = if (heightM > 0) weightKg / (heightM * heightM) else 0.0

        val (categoryLabel, categoryColorRes) = when {
            bmi < 18.5 -> "UNDERWEIGHT" to R.color.bmi_underweight
            bmi < 25.0 -> "NORMAL"      to R.color.bmi_normal
            bmi < 30.0 -> "OVERWEIGHT"  to R.color.bmi_overweight
            else       -> "OBESE"       to R.color.bmi_obese
        }
        
        val categoryColor = ContextCompat.getColor(this, categoryColorRes)

        binding.tvName.text = name
        binding.tvInfo.text = "$age years | ${heightCm}cm | ${weightKg}kg"

        binding.tvBmiValue.text = String.format("%.1f", bmi)
        binding.tvBmiCategory.text = categoryLabel
        binding.tvBmiCategory.setTextColor(categoryColor)

        binding.btnRecalculate.setOnClickListener {
            finish()
        }
    }
}
