package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.entry
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay

/* 1) Destinations sous forme de classes (style Navigation 3) */
class Accueil
class Inscription
class Desole

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { App() }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun App() {
    /* 2) Pile de navigation: on démarre sur Accueil */
    val backStack = remember { mutableStateListOf<Any>(Accueil()) }



    /* 5) TopBar commune; titre selon l’écran courant */
    val title = "cocou"
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title) },
                navigationIcon = {
                    IconButton(onClick = { /* menu */ }) {
                        Icon(Icons.Default.Menu, contentDescription = "Menu")
                    }
                },
                actions = {
                    IconButton(onClick = { /* favoris */ }) {
                        Icon(Icons.Default.Favorite, contentDescription = "Favori")
                    }
                }
            )
        }
    ) { innerPadding ->
        /* 6) Affichage de la destination courante */
        Box(Modifier.padding(innerPadding).fillMaxSize()) {
            NavDisplay(
                backStack = backStack,
                entryProvider = entryProvider {
                    entry<Accueil> { EventsScreen(onInscription = { backStack.add(Inscription())}, onDesole ={backStack.add(Desole())} ) }
                    entry<Inscription> { InscriptionScreen (onBack = {backStack.removeLastOrNull()}) }
                    entry<Desole> { DesoleScreen(onBack = {backStack.removeLastOrNull()}) }
                }
            )
        }
    }
}

/* --- Écrans --- */

@Composable
fun EventsScreen(onInscription: () -> Unit, onDesole: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Bloc milieu centré
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.event),
                contentDescription = "Affiche de l'évènement",
                modifier = Modifier
                    .fillMaxWidth()
                    .height(220.dp),
                contentScale = ContentScale.Crop
            )
            Spacer(Modifier.height(16.dp))
            Text("Où : Ecole ingénieur ISIS", fontWeight = FontWeight.SemiBold)
            Text("Quand : 24 octobre")
        }
        // Boutons bas
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Button(modifier = Modifier.weight(1f), onClick = onInscription) {
                Text("Inscription")
            }
            OutlinedButton(modifier = Modifier.weight(1f), onClick = onDesole) {
                Text("Pas intéressé")
            }
        }
    }
}



@Preview(showBackground = true)
@Composable
fun EventsScreenPreview() {
    EventsScreen(onInscription = {}, onDesole = {})
}
