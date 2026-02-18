package com.erick.dragonz.ui.characterDetailScreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.erick.dragonz.data.model.Character
import com.erick.dragonz.data.model.Transformation
import com.erick.dragonz.domain.myCalculatedPower
import com.erick.dragonz.domain.myPowerLevel
import com.erick.dragonz.ui.components.CustomScaffold
import com.erick.dragonz.utils.Screens
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.annotation.KoinExperimentalAPI

@OptIn(ExperimentalMaterial3Api::class, KoinExperimentalAPI::class)
@Composable
fun CharacterDetailView(
    characterId: Int,
    onBack: () -> Unit,
    onNavigate: (String) -> Unit,
    viewModel: CharacterDetailViewModel = koinViewModel()
) {
    LaunchedEffect(characterId) {
        viewModel.loadCharacter(characterId)
    }
    val currentRoute = Screens.DETAIL_ROUTE


    val state by viewModel.state.collectAsState()

    CustomScaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalles del Guerrero") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Atrás")
                    }
                }
            )
        },
        currentRoute = currentRoute,
        onNavigate = onNavigate
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding).padding(horizontal = 16.dp).fillMaxSize()) {

            when (val s = state) {
                is DetailState.Loading -> CircularProgressIndicator(
                    Modifier.align(
                        Alignment.Center
                    )
                )

                is DetailState.Error -> Text(
                    "Error: ${s.message}",
                    Modifier.align(Alignment.Center)
                )

                is DetailState.Success -> CharacterContent(s.character)
            }
        }
    }
}

@Composable
fun CharacterContent(character: Character) {
    Column(
        modifier = Modifier
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AsyncImage(
            model = character.image,
            contentDescription = character.name,
            modifier = Modifier.height(250.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(text = character.name, style = typography.bodyMedium, fontWeight = FontWeight.Bold)
        Text(character.race, style = typography.bodyMedium, color = Color.Gray)
        Text("Poder Base (Scouter): ${character.myPowerLevel()}", style = typography.headlineMedium)

        Spacer(modifier = Modifier.height(8.dp))

        Text(character.description, style = typography.bodySmall)

        Spacer(modifier = Modifier.height(24.dp))

        if (character.transformations.isNotEmpty()) {
            Text(
                "Transformaciones",
                style = typography.titleMedium,
                modifier = Modifier.align(Alignment.Start)
            )
            Spacer(modifier = Modifier.height(8.dp))

            LazyRow(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                items(character.transformations) { trans ->
                    TransformationCard(
                        trans = trans,
                        characterId = character.id
                    )
                }
            }
        } else {
            Text("Este personaje no tiene transformaciones registradas.")
        }
    }
}

@Composable
fun TransformationCard(trans: Transformation, characterId: Int) {
    Card(elevation = CardDefaults.cardElevation(8.dp), modifier = Modifier.width(150.dp)) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(8.dp)) {

            AsyncImage(
                model = trans.image,
                contentDescription = trans.name,
                modifier = Modifier.height(120.dp).fillMaxWidth()
            )

            Text(
                trans.name,
                style = typography.titleSmall,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 4.dp)
            )

            Text(
                "Ki: ${trans.myCalculatedPower(characterId)}",
                style = typography.bodyMedium,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}