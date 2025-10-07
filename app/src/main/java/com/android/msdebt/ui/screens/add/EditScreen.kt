package com.android.msdebt.ui.screens.add

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.android.msdebt.data.models.DebtItem
import com.android.msdebt.ui.theme.Purple40
import com.android.msdebt.viewModel.home.DebtViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditScreen (
    navController: NavController,
    debtItemId: String,
    viewModel: DebtViewModel,
    modifier: Modifier = Modifier){

    val context = LocalContext.current
    val debt = viewModel.findById(debtItemId)
    var name by remember { mutableStateOf(debt?.name ?: "") }
    var category by remember { mutableStateOf(debt?.category ?: "") }
    var amountText by remember { mutableStateOf(debt?.amount?.toString() ?: "") }

    Scaffold(
    topBar = {
        TopAppBar(
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = Purple40
            ),
            title = { Text("Editar Gasto") },
            navigationIcon = {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Volver"
                    )
                }
            }
        )}
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Nombre del gasto") },
                modifier = Modifier.fillMaxWidth().padding(5.dp)
            )
            OutlinedTextField(
                value = category,
                onValueChange = { category = it },
                label = { Text("Categoria del gasto") },
                modifier = Modifier.fillMaxWidth().padding(5.dp)
            )
            OutlinedTextField(
                value = amountText,
                onValueChange = { newValue ->
                    amountText = newValue
                },
                label = { Text("Monto del gasto") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(5.dp),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )
            Spacer(modifier = Modifier.height(16.dp))

            Button(onClick = {

                val editDebt = DebtItem(
                    id = debtItemId,
                    name = name,
                    category = category,
                   amount = amountText.toIntOrNull() ?: 0,
                    isDone = debt?.isDone ?: false
                )

                viewModel.updateDebts(editDebt)
                viewModel.saveDebts(context)
                navController.popBackStack()
            }) {
                Text("Guardar cambios")
            }
        }
    }
}