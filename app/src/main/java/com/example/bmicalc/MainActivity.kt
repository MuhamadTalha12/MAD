package com.example.bmicalc

import android.content.Intent
import android.os.Bundle
import android.view.SoundEffectConstants
import android.view.inputmethod.EditorInfo
import androidx.appcompat.app.AppCompatActivity
import com.example.bmicalc.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.etWeight.setOnEditorActionListener { v, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                v.playSoundEffect(SoundEffectConstants.CLICK)
                onCalculateClicked()
                true
            } else false
        }

        binding.btnCalculate.setOnClickListener {
            it.playSoundEffect(SoundEffectConstants.CLICK)
            onCalculateClicked()
        }
    }

    private fun onCalculateClicked() {
        clearErrors()

        val name   = binding.etName.text?.toString()?.trim() ?: ""
        val ageStr = binding.etAge.text?.toString()?.trim() ?: ""
        val heightStr = binding.etHeight.text?.toString()?.trim() ?: ""
        val weightStr = binding.etWeight.text?.toString()?.trim() ?: ""

        if (name.isEmpty()) {
            binding.tilName.error = getString(R.string.error_empty_name)
            binding.etName.requestFocus()
            return
        }

        if (ageStr.isEmpty()) {
            binding.tilAge.error = getString(R.string.error_empty_age)
            binding.etAge.requestFocus()
            return
        }
        val age = ageStr.toIntOrNull()
        if (age == null || age !in 1..120) {
            binding.tilAge.error = getString(R.string.error_invalid_age)
            binding.etAge.requestFocus()
            return
        }

        if (heightStr.isEmpty()) {
            binding.tilHeight.error = getString(R.string.error_empty_height)
            binding.etHeight.requestFocus()
            return
        }
        val height = heightStr.toDoubleOrNull()
        if (height == null || height <= 0.0) {
            binding.tilHeight.error = getString(R.string.error_invalid_height)
            binding.etHeight.requestFocus()
            return
        }

        if (weightStr.isEmpty()) {
            binding.tilWeight.error = getString(R.string.error_empty_weight)
            binding.etWeight.requestFocus()
            return
        }
        val weight = weightStr.toDoubleOrNull()
        if (weight == null || weight <= 0.0) {
            binding.tilWeight.error = getString(R.string.error_invalid_weight)
            binding.etWeight.requestFocus()
            return
        }

        val intent = Intent(this, ResultActivity::class.java).apply {
            putExtra("NAME", name)
            putExtra("AGE", age)
            putExtra("HEIGHT_CM", height)
            putExtra("WEIGHT_KG", weight)
        }
        startActivity(intent)
        // Add a smooth transition animation
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
    }

    private fun clearErrors() {
        binding.tilName.error   = null
        binding.tilAge.error    = null
        binding.tilHeight.error = null
        binding.tilWeight.error = null
    }
}
