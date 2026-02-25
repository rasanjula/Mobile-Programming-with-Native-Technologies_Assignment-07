package com.example.bmiviewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class BmiViewModel : ViewModel() {

    var height = mutableStateOf("")
    var weight = mutableStateOf("")

    val bmiText: String
        get() {
            val h = height.value.toDoubleOrNull()
            val w = weight.value.toDoubleOrNull()

            if (h == null || w == null || h <= 0.0 || w <= 0.0) return ""
            val bmi = w / (h * h)
            return "%.1f".format(bmi)
        }
}