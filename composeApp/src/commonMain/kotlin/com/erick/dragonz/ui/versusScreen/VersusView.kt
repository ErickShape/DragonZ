package com.erick.dragonz.ui.versusScreen
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import com.erick.dragonz.data.model.Character
import com.erick.dragonz.data.model.Transformation
import com.erick.dragonz.ui.components.CustomScaffold
import com.erick.dragonz.utils.Screens
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.annotation.KoinExperimentalAPI

@OptIn(KoinExperimentalAPI::class, ExperimentalMaterial3Api::class)
@Composable
fun VersusView(
    onNavigate: (String) -> Unit,
    onBack: () -> Unit,
    viewModel: VersusViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsState()
    val currentRoute = Screens.VERSUS

    CustomScaffold(
        topBar = {
            TopAppBar(
                title = { Text("Versus") },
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
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Box(modifier = Modifier.weight(1f).padding(end = 4.dp)) {
                    CharacterDropdown(
                        label = "Guerrero 1",
                        options = state.characters,
                        selected = state.player1,
                        onSelected = { viewModel.selectPlayer1(it) }
                    )
                }
                Box(modifier = Modifier.weight(1f).padding(start = 4.dp)) {
                    CharacterDropdown(
                        label = "Guerrero 2",
                        options = state.characters,
                        selected = state.player2,
                        onSelected = { viewModel.selectPlayer2(it) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth()
                    .height(300.dp),
                verticalAlignment = Alignment.Bottom
            ) {
                Column(
                    modifier = Modifier.weight(1f)
                        .fillMaxHeight(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(modifier = Modifier.weight(1f)) {
                        val image1 = state.trans1?.image ?: state.player1?.image
                        PlayerImage(imageUrl = image1, borderColor = Color.Blue)
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = state.power1.formatToKMP(),
                        color = Color.Blue,
                        fontWeight = FontWeight.Bold,
                        fontSize = 10.sp,
                        maxLines = 1
                    )
                }


                Column(
                    modifier = Modifier.weight(0.5f).fillMaxHeight(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(
                        modifier = Modifier.weight(1f).padding(10.dp),
                        contentAlignment = Alignment.BottomCenter
                    ) {
                        PowerBarsComparison(p1 = state.power1, p2 = state.power2)
                    }
                    Spacer(modifier = Modifier.height(20.dp))
                }


                Column(
                    modifier = Modifier.weight(1f).fillMaxHeight(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Box(modifier = Modifier.weight(1f)) {
                        val image2 = state.trans2?.image ?: state.player2?.image
                        PlayerImage(imageUrl = image2, borderColor = Color.Red)
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = state.power2.formatToKMP(),
                        color = Color.Red,
                        fontWeight = FontWeight.Bold,
                        fontSize = 10.sp,
                        maxLines = 1
                    )


                }
            }

            Spacer(modifier = Modifier.height(5.dp))

            Row(modifier = Modifier.fillMaxSize()) {
                Column(modifier = Modifier.weight(1f).padding(end = 4.dp)) {
                    if (state.player1 != null) {
                        if (state.player1!!.transformations.isNotEmpty()) {
                            Text(
                                "Transformaciones P1",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                            TransformationsList(
                                baseName = "Base Form",
                                transformations = state.player1!!.transformations,
                                selectedTrans = state.trans1,
                                onSelect = { viewModel.selectTrans1(it) },
                                color = Color.Blue
                            )
                        } else {
                            WhatIfSection(state.whatIfP1) { viewModel.toggleWhatIfP1(it) }
                        }
                    }
                }

                Spacer(modifier = Modifier.width(16.dp))

                Column(modifier = Modifier.weight(1f).padding(end = 4.dp)) {
                    if (state.player2 != null) {
                        if (state.player2!!.transformations.isNotEmpty()) {
                            Text(
                                "Transformaciones P2",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                            TransformationsList(
                                baseName = "Base Form",
                                transformations = state.player2!!.transformations,
                                selectedTrans = state.trans2,
                                onSelect = { viewModel.selectTrans2(it) },
                                color = Color.Blue
                            )
                        } else {
                            WhatIfSection(state.whatIfP2) { viewModel.toggleWhatIfP2(it) }
                        }
                    }
                }
            }
        }
    }




}


@Composable
fun PowerBarsComparison(p1: Long, p2: Long) {
    val maxPower = maxOf(p1, p2).coerceAtLeast(1L)

    val p1Fill by animateFloatAsState(targetValue = p1.toFloat() / maxPower)
    val p2Fill by animateFloatAsState(targetValue = p2.toFloat() / maxPower)

    Row(
        modifier = Modifier.fillMaxSize(),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.Bottom
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight(p1Fill)
                .background(Color.Blue, RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp))
        )
        Spacer(modifier = Modifier.width(4.dp))
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight(p2Fill)
                .background(Color.Red, RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp))
        )
    }
}

@Composable
fun TransformationsList(
    baseName: String,
    transformations: List<Transformation>,
    selectedTrans: Transformation?,
    onSelect: (Transformation?) -> Unit,
    color: Color
) {
    LazyColumn {
        item {
            SelectableItem(
                text = baseName,
                isSelected = selectedTrans == null,
                color = color,
                onClick = { onSelect(null) }
            )
        }
        items(transformations) { trans ->
            SelectableItem(
                text = trans.name,
                isSelected = selectedTrans?.id == trans.id,
                color = color,
                onClick = { onSelect(trans) }
            )
        }
    }
}

@Composable
fun WhatIfSection(
    activeOptions: Set<String>,
    onOptionToggled: (String) -> Unit
) {

    LazyColumn {
        item{
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(2.dp, Color.Black)
                    .padding(8.dp)
            ) {
                Text("WHAT IF", fontWeight = FontWeight.ExtraBold, fontSize = 14.sp)

                Text("power ups", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                WhatIfItem("ultimate", "Ultimate (Místico)", activeOptions, onOptionToggled)
                WhatIfItem("patriarky", "Patriarck Liberation", activeOptions, onOptionToggled)
                WhatIfItem("Androide", "Hacerlo Androide", activeOptions, onOptionToggled)

                Spacer(modifier = Modifier.height(8.dp))

                Text("techniques", fontWeight = FontWeight.Bold, fontSize = 12.sp)
                WhatIfItem("kaioken x5", "Kaioken x5", activeOptions, onOptionToggled)
                WhatIfItem("kaioken x10", "Kaioken x10", activeOptions, onOptionToggled)
                WhatIfItem("kaioken x20", "Kaioken x20", activeOptions, onOptionToggled)
            }
        }
    }
}

@Composable
fun WhatIfItem(id: String, label: String, activeOptions: Set<String>, onOptionToggled: (String) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onOptionToggled(id) }
            .padding(vertical = 2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(18.dp)
                .border(2.dp, Color.Black, RoundedCornerShape(4.dp))
                .background(if (activeOptions.contains(id)) Color.Black else Color.Transparent),
            contentAlignment = Alignment.Center
        ) {
            if (activeOptions.contains(id)) {
                Icon(Icons.Default.Check, null, tint = Color.White, modifier = Modifier.size(14.dp))
            }
        }
        Spacer(modifier = Modifier.width(8.dp))
        Text(label, fontSize = 11.sp)
    }
}

@Composable
fun SelectableItem(text: String, isSelected: Boolean, color: Color, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .border(2.dp, if (isSelected) color else Color.Gray, RoundedCornerShape(8.dp))
            .clip(RoundedCornerShape(8.dp))
            .clickable { onClick() }
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(20.dp)
                .border(2.dp, color, RoundedCornerShape(4.dp))
                .background(if (isSelected) color else Color.Transparent),
            contentAlignment = Alignment.Center
        ) {
            if (isSelected) {
                Icon(Icons.Default.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(16.dp))
            }
        }
        Spacer(modifier = Modifier.width(8.dp))
        Text(text, fontSize = 12.sp, maxLines = 1, overflow = TextOverflow.Ellipsis)
    }
}

@Composable
fun PlayerImage(imageUrl: String?, borderColor: Color) {
    Card(
        modifier = Modifier
            .fillMaxHeight()
            .wrapContentWidth()
            .border(4.dp, borderColor, RoundedCornerShape(16.dp)),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(8.dp)
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            if (imageUrl != null) {
                AsyncImage(
                    model = imageUrl,
                    contentDescription = null,
                    contentScale = ContentScale.FillHeight,
                    modifier = Modifier
                        .fillMaxHeight()
                        .wrapContentWidth()
                )
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxHeight()
                        .aspectRatio(0.7f)
                        .background(Color.LightGray)
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharacterDropdown(
    label: String,
    options: List<Character>,
    selected: Character?,
    onSelected: (Character) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded }
    ) {
        OutlinedTextField(
            value = selected?.name ?: "Seleccionar",
            onValueChange = {},
            readOnly = true,
            label = { Text(label, fontSize = 10.sp) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier.menuAnchor().fillMaxWidth(),
            textStyle = LocalTextStyle.current.copy(fontSize = 12.sp)
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option.name) },
                    onClick = {
                        onSelected(option)
                        expanded = false
                    }
                )
            }
        }
    }
}

fun Long.formatToKMP(): String {
    val str = this.toString()
    val result = StringBuilder()
    var count = 0
    for (i in str.length - 1 downTo 0) {
        result.append(str[i])
        count++
        if (count % 3 == 0 && i > 0) {
            result.append(",")
        }
    }
    return result.reverse().toString()
}