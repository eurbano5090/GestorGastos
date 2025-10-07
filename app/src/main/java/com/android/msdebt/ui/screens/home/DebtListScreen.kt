package com.android.msdebt.ui.screens.home

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController
import com.android.msdebt.data.models.DebtItem
import com.android.msdebt.ui.theme.Purple40
import com.android.msdebt.viewModel.home.DebtViewModel
import kotlin.collections.get

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DebtListScreen
    (viewModel: DebtViewModel ,
    navController: NavController
)
    {
        val context = LocalContext.current

        // Carga los datos cuando se crea el Composable
        LaunchedEffect(Unit) {
            viewModel.loadDebts(context)
        }
        Scaffold(
            topBar = {
                TopAppBar(
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Purple40
                    ),
                    title = { Text("Lista de Gastos") },
                    actions = {
                        IconButton(onClick = {
                            navController.navigate("done")
                        }) {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = "Ver pagados",
                                tint = MaterialTheme.colorScheme.onTertiary
                            )
                        }
                        IconButton(onClick = {
                            navController.navigate("add")
                        }) {
                            Icon(
                                imageVector = Icons.Default.AddCircle,
                                contentDescription = "Agregar Gasto",
                                tint = MaterialTheme.colorScheme.onTertiary
                            )
                        }
                    }
                )
            }
        )  { padding ->
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding)
            ) {
                items(viewModel.pendingDebts.size) { debt ->
                    DebtItem(
                        debtItem = viewModel.pendingDebts[debt],
                        navController = navController,
                        toggleDone = { id ->
                            viewModel.toggleDone(id)
                            viewModel.saveDebts(context)
                        },
                        removeDebts = { id ->
                            viewModel.removeDebts(id)
                            viewModel.saveDebts(context)
                        })
                }
            }

        }
}