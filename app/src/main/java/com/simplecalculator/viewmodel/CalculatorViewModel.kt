import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class CalculatorViewModel : ViewModel() {
    var display by mutableStateOf("0")
    private var result = 0.0
    private var operator = ""

    fun onButtonClicked(buttonText: String) {
        when (buttonText) {
            "1", "2", "3", "4", "5", "6", "7", "8", "9", "0" ->
                if (display == "0") display = buttonText else display += buttonText
            "." -> if (!display.contains(".")) display += "."
            "+", "-", "*", "/" -> {
                result = display.toDouble()
                operator = buttonText
                display = "0"
            }
            "=" -> when (operator) {
                "+" -> display = (result + display.toDouble()).toString()
                "-" -> display = (result - display.toDouble()).toString()
                "*" -> display = (result * display.toDouble()).toString()
                "/" ->
                    if (display != "0") display = (result / display.toDouble()).toString() else
                        display = "Error! Division by zero is not allowed."
            }
            "C" -> {
                display = "0"
                result = 0.0
                operator = ""
            }
        }
    }
}
