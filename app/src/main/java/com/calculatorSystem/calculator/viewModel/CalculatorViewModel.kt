package com.calculatorSystem.calculator.viewModel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import net.objecthunter.exp4j.ExpressionBuilder

class CalculatorViewModel : ViewModel() {

    private val _expression = MutableStateFlow("")
    val expression: StateFlow<String> = _expression

    fun onButtonClick(value: String) {
        _expression.value += value
    }

    fun onClear() {
        _expression.value = ""
    }

    fun onEquals() {
        val result = eval(_expression.value)
        println("result: $result");
        _expression.value = result.toString()
    }

    private fun eval(expr: String): Double {
        val expression = ExpressionBuilder(expr).build()
        return expression.evaluate()
    }
}
