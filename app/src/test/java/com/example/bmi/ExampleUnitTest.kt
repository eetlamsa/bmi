package com.example.bmi

import org.junit.Test

import org.junit.Assert.*

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ExampleUnitTest {
    @Test
    fun bmi_isCalculatedFromHeightAndWeight() {
        val viewModel = BmiViewModel()
        val bmi = viewModel.bmi

        assertEquals(25.5, bmi!!, 0.1)
    }

    @Test
    fun invalidHeight_returnsNull() {
        val viewModel = BmiViewModel()
        viewModel.onHeightChange("0")

        assertNull(viewModel.bmi)
    }
}