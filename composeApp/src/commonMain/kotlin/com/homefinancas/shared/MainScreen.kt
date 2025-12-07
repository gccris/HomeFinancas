import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeFinancasApp() {
    var nome by remember { mutableStateOf("") }
    var valor by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("") }

    Column(Modifier.padding(16.dp)) {
        OutlinedTextField(
            value = nome,
            onValueChange = { nome = it },
            label = { Text("Nome do gasto") }
        )
        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value = valor,
            onValueChange = { valor = it },
            label = { Text("Valor do gasto") }
        )
        Spacer(Modifier.height(16.dp))

        Button(onClick = {
            resultado = "Gasto: $nome – R$ $valor"
        }) {
            Text("Registrar")
        }

        Spacer(Modifier.height(16.dp))

        Text(resultado)
    }
}