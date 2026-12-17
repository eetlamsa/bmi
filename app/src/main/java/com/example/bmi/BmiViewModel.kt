package com.example.bmi

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class BmiViewModel : ViewModel() {
    var height = mutableStateOf("1.88")
        private set

    var weight = mutableStateOf("90")
        private set

    fun onHeightChange(value: String) {
        height.value = value
    }

    fun onWeightChange(value: String) {
        weight.value = value
    }

    val bmi: Double?
        get() {
            val heightValue = height.value.replace(',', '.').toDoubleOrNull()
            val weightValue = weight.value.replace(',', '.').toDoubleOrNull()

            if (heightValue == null || weightValue == null ||
                heightValue <= 0.0 || weightValue <= 0.0
            ) {
                return null
            }

            return weightValue / (heightValue * heightValue)
        }
}
