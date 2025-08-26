package com.calculatorSystem.calculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.calculatorSystem.calculator.ui.CalculatorScreen
import com.calculatorSystem.calculator.viewModel.CalculatorViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val calculatorViewModel: CalculatorViewModel = viewModel();
            CalculatorScreen(calculatorViewModel)
        }
    }
}
