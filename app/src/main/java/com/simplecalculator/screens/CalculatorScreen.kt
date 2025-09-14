import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun CalculatorScreen(viewModel: CalculatorViewModel = viewModel()) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TextField(
            value = viewModel.display,
            onValueChange = { viewModel.onButtonClicked(it) },
            textStyle = MaterialTheme.typography.bodyMedium,
            readOnly = true,
            modifier = Modifier.padding(16.dp)
        )

        Box(modifier = Modifier.padding(16.dp)) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Button(onClick = { viewModel.onButtonClicked("7") }) { Text(text = "7") }
                    Button(onClick = { viewModel.onButtonClicked("8") }) { Text(text = "8") }
                    Button(onClick = { viewModel.onButtonClicked("9") }) { Text(text = "9") }
                    Button(onClick = { viewModel.onButtonClicked("/") }) { Text(text = "/") }
                }
                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Button(onClick = { viewModel.onButtonClicked("4") }) { Text(text = "4") }
                    Button(onClick = { viewModel.onButtonClicked("5") }) { Text(text = "5") }
                    Button(onClick = { viewModel.onButtonClicked("6") }) { Text(text = "6") }
                    Button(onClick = { viewModel.onButtonClicked("*") }) { Text(text = "*") }
                }
                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Button(onClick = { viewModel.onButtonClicked("1") }) { Text(text = "1") }
                    Button(onClick = { viewModel.onButtonClicked("2") }) { Text(text = "2") }
                    Button(onClick = { viewModel.onButtonClicked("3") }) { Text(text = "3") }
                    Button(onClick = { viewModel.onButtonClicked("-") }) { Text(text = "-") }
                }
                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Button(onClick = { viewModel.onButtonClicked("0") }) { Text(text = "0") }
                    Button(onClick = { viewModel.onButtonClicked(".") }) { Text(text = ".") }
                    Button(onClick = { viewModel.onButtonClicked("=") }) { Text(text = "=") }
                    Button(onClick = { viewModel.onButtonClicked("+") }) { Text(text = "+") }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Button(onClick = { viewModel.onButtonClicked("C") }) { Text(text = "C") } // Clear button
                }
            }
        }
    }
}
