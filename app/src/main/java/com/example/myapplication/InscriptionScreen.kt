package com.example.myapplication

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun InscriptionScreen(onBack: () -> Unit,
    viewModel: MainViewModel = viewModel()
) {
    val dice by viewModel.diceState.collectAsStateWithLifecycle()   // 0 au départ
    val onRoll by viewModel.onRoll.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically)
    ) {
        Text(
            "Générez votre numéro de passage",
            style = MaterialTheme.typography.titleMedium
        )

        // Image du dé : si 0 → montrer le dé 1 par défaut
        val shown = if (dice == 0) 1 else dice
        Image(
            painter = painterResource(
                id = when (shown) {
                    1 -> R.drawable.dice_1
                    2 -> R.drawable.dice_2
                    3 -> R.drawable.dice_3
                    4 -> R.drawable.dice_4
                    5 -> R.drawable.dice_5
                    else -> R.drawable.dice_6
                }
            ),
            contentDescription = "Dé $shown",
            modifier = Modifier.size(160.dp)
        )

        // Spinner visible si onRoll == true
        if (onRoll) {
            CircularProgressIndicator()
        }

        // Résultat final (le dernier tirage)
        if (dice != 0) {
            Text("$dice", style = MaterialTheme.typography.displaySmall)
        }

        // Bouton : cacher pendant le tirage, renommer après le premier tirage
        val alpha = if (onRoll) 0f else 1f
        Button(
            onClick = { viewModel.roll() },
            modifier = Modifier.alpha(alpha),
            enabled = !onRoll
        ) {
            Text(if (dice == 0) "Roll" else "Reroll")
        }
    }
}