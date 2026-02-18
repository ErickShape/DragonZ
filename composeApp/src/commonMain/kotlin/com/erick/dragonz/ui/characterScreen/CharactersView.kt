package com.erick.dragonz.ui.characterScreen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import com.erick.dragonz.data.model.Character
import com.erick.dragonz.data.model.PaginationMeta
import com.erick.dragonz.platform.debugLog
import com.erick.dragonz.ui.components.CustomScaffold
import com.erick.dragonz.utils.Screens
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.annotation.KoinExperimentalAPI

@OptIn(KoinExperimentalAPI::class, ExperimentalMaterial3Api::class)
@Composable
fun CharactersView(
    viewModel: CharactersViewModel = koinViewModel(),
    onNavigate: (String) -> Unit,
    onBack: () -> Unit,
    onCharacterClick: (Int) -> Unit
){

    LaunchedEffect(Unit){
        debugLog("esta pantalla principal si se esta mostrando")
    }
    val state by viewModel.state.collectAsState()
    val currentRoute = Screens.HOME

    CustomScaffold(
        topBar = {
            TopAppBar(
                title = { Text("Personajes Dragon Ball") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Atrás")
                    }
                }
            )
        },
        currentRoute = currentRoute,
        onNavigate = onNavigate,
        showBottomBar = true
    ) { innerPadding ->

        Column(
            modifier = Modifier.fillMaxSize().padding(innerPadding).padding(horizontal = 16.dp)
        ) {

            when (val s = state) {
                is CharactersState.Loading -> CircularProgressIndicator(
                    Modifier.align(Alignment.CenterHorizontally)
                )

                is CharactersState.Error -> {
                    Text("Error: ${s.message}", color = Color.Red)
                    debugLog(s.message)
                }

                is CharactersState.Success -> {
                    LazyColumn(modifier = Modifier.weight(1f)) {
                        items(s.data.items) { character ->
                            CharacterCard(
                                character = character,
                                onClick = { onCharacterClick(character.id) }
                            )
                        }
                    }

                    PaginationButtons(s.data.meta, onPageClick = { viewModel.loadCharacters(it) })
                }
            }
        }
    }
}

@Composable
fun CharacterCard(character: Character, onClick: () -> Unit ) {
    Card(
        onClick = onClick,
        elevation = CardDefaults.cardElevation(8.dp),
        modifier = Modifier
            .padding(vertical = 8.dp)
            .fillMaxWidth()
    ) {
        Row(modifier = Modifier.padding(8.dp)) {
            AsyncImage(
                model = character.image,
                contentDescription = character.name,
                modifier = Modifier.size(80.dp)
            )
            Column(modifier = Modifier.padding(start = 8.dp)) {
                Text(character.name, fontWeight = FontWeight.Bold)
                Text("Ki: ${character.ki}")
                Text("Raza: ${character.race}", style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}
@Composable
fun PaginationButtons(
    meta: PaginationMeta,
    onPageClick: (Int) -> Unit
) {
    Card(
        elevation = CardDefaults.cardElevation(8.dp),
        shape = RoundedCornerShape(24.dp),
        modifier = Modifier.padding(8.dp)

    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
        ) {
            IconButton(
                onClick = { onPageClick(meta.currentPage - 1) },
                enabled = meta.currentPage > 1
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Anterior")
            }

            Text(
                text = "${meta.currentPage} / ${meta.totalPages}",
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            IconButton(
                onClick = { onPageClick(meta.currentPage + 1) },
                enabled = meta.currentPage < meta.totalPages
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Siguiente")
            }
        }
    }
}