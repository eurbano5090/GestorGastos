package com.android.msdebt.ui.screens.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.android.msdebt.data.models.DebtItem
import com.android.msdebt.ui.theme.MyGradient
import com.android.msdebt.ui.theme.Purple40

@Composable
fun DebtItem (
    debtItem: DebtItem,
    toggleDone: (String) -> Unit,
    removeDebts: (String) -> Unit,
    navController: NavController,
    modifier: Modifier = Modifier
) {
    Card(
    modifier = modifier
    .fillMaxWidth()
    .padding(horizontal = 16.dp, vertical = 4.dp)
    .clickable { navController.navigate("debtDetail/${debtItem.id}") },
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    colors = CardDefaults.cardColors(
    containerColor = MaterialTheme.colorScheme.surfaceVariant
    )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(MyGradient)
                .clip(CircleShape)
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = debtItem.isDone,
                onCheckedChange = { toggleDone(debtItem.id) }
            )

            Spacer(modifier = Modifier.width(8.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = debtItem.name,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = if (debtItem.isDone) FontWeight.Normal else FontWeight.Bold,
                    color = if (debtItem.isDone)
                        MaterialTheme.colorScheme.outline
                    else
                        Purple40
                )
            }


            IconButton(onClick = { removeDebts(debtItem.id) }) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Eliminar gasto",
                    tint = Purple40
                )
            }
        }
    }
}