package com.erick.dragonz.ui.creditsScreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.erick.dragonz.platform.debugLog
import com.erick.dragonz.ui.characterScreen.CharactersViewModel
import com.erick.dragonz.ui.components.CustomScaffold
import com.erick.dragonz.utils.Screens
import dragonz.composeapp.generated.resources.Res
import dragonz.composeapp.generated.resources.me
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.annotation.KoinExperimentalAPI

@OptIn(KoinExperimentalAPI::class, ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun CreditsView(
    viewModel: CharactersViewModel = koinViewModel(),
    onNavigate: (String) -> Unit,
    onBack: () -> Unit,
) {
    LaunchedEffect(Unit) {
        debugLog("Créditos: Mostrando perfil profesional")
    }

    val uriHandler = LocalUriHandler.current
    val currentRoute = Screens.CREDITS

    CustomScaffold(
        topBar = {
            TopAppBar(
                title = { Text("Perfil del Desarrollador") },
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
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(MaterialTheme.colorScheme.primaryContainer)
                )

                Box(
                    modifier = Modifier
                        .size(150.dp)
                        .align(Alignment.BottomCenter)
                        .offset(y = 75.dp)
                ) {
                    Image(
                        painter = painterResource(resource = Res.drawable.me),
                        contentDescription = "Erick Alvarez",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxSize()
                            .clip(CircleShape)
                            .border(4.dp, MaterialTheme.colorScheme.background, CircleShape)
                    )
                }
            }

            Spacer(modifier = Modifier.height(85.dp))

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(horizontal = 16.dp)
            ) {
                Text(
                    text = "Erick Alvarez Castañeda",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.ExtraBold,
                    textAlign = TextAlign.Center
                )

                Text(
                    text = "Software Engineer & KMP Specialist",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Ingeniero Electrónico transformando lógica compleja en soluciones de negocio escalables.",
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                ContactButton(icon = Icons.Default.Email, text = "Email") {
                    uriHandler.openUri("mailto:ewrac.25@gmail.com")
                }
                Spacer(modifier = Modifier.width(16.dp))
                ContactButton(icon = Icons.Default.Share, text = "LinkedIn") {
                    uriHandler.openUri("https://linkedin.com/in/erick-alvarez-castañeda")
                }
            }

            Spacer(modifier = Modifier.height(32.dp))

            SectionTitle("La Diferencia")
            Card(
                modifier = Modifier
                    .padding(horizontal = 16.dp)
                    .fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f)
                )
            ) {
                Text(
                    text = "No solo escribo código; construyo productos. Mi experiencia previa como Sales Engineer en Cloud y Ciberseguridad me permite entender el 'por qué' del negocio antes de escribir el 'cómo' técnico. Especialista en Kotlin Multiplatform para reducir costos y tiempos de desarrollo sin sacrificar calidad nativa.",
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.bodyMedium,
                    lineHeight = 22.sp
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            SectionTitle("Arsenal Técnico")
            FlowRow(
                modifier = Modifier.padding(horizontal = 16.dp),
                horizontalArrangement = Arrangement.Center,
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                TechBadge("Kotlin Multiplatform")
                TechBadge("Jetpack Compose")
                TechBadge("Clean Architecture")
                TechBadge("Koin DI")
                TechBadge("MVVM / MVI")
                TechBadge("AI Integration")
                TechBadge("SaaS Systems")
            }

            Spacer(modifier = Modifier.height(24.dp))

            SectionTitle("Trayectoria Destacada")

            ExperienceItem(
                role = "FullStack Mobile Developer",
                company = "Freelance / Proyectos Propios",
                period = "2025 - Presente",
                description = "Despliegue de aplicaciones diversas para multiples clientes, actualizacion de estructura (ej. xml -> jetpack, noArch -> MVVM, CLEAN). Ciclo completo: DB, Backend y UI."
            )

            ExperienceItem(
                role = "Android & Web Frontend Developer",
                company = "Kripto Payment Solutions",
                period = "2024 - 2025",
                description = "Desarrollo de ecosistema POS Android integrado con SaaS. Implementación de Clean Architecture y optimización de UI/UX."
            )

            ExperienceItem(
                role = "FullStack Developer",
                company = "Freelance / Proyectos Propios",
                period = "2021 - 2024",
                description = "Despliegue de 7 aplicaciones (Ascend Shape, Sigma Focus, DragonZ). Y trabajo para multiples cliente que incluyó, Ciclo completo: DB, Backend y UI."
            )

            ExperienceItem(
                role = "Cloud Sales Engineer",
                company = "Canvia",
                period = "2021 - 2023",
                description = "Consultoría estratégica en Cloud (Azure/GCP), y Ciberseguridad. Liderazgo técnico en proyectos corporativos."
            )

            ExperienceItem(
                role = "Networking & Cybersecurity sales Engineer",
                company = "Canvia & Win Empresas",
                period = "2021 - 2023",
                description = "Consultoría estratégica en Networking & Cybersecurity (MultiBrand). Liderazgo técnico en proyectos corporativos."
            )

            Spacer(modifier = Modifier.height(48.dp))
        }
    }
}

@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        color = MaterialTheme.colorScheme.primary
    )
}

@Composable
fun ContactButton(icon: ImageVector, text: String, onClick: () -> Unit) {
    OutlinedButton(
        onClick = onClick,
        shape = RoundedCornerShape(12.dp)
    ) {
        Icon(icon, contentDescription = null, modifier = Modifier.size(18.dp))
        Spacer(modifier = Modifier.width(8.dp))
        Text(text)
    }
}

@Composable
fun TechBadge(name: String) {
    Surface(
        color = MaterialTheme.colorScheme.secondaryContainer,
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.padding(4.dp)
    ) {
        Text(
            text = name,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSecondaryContainer
        )
    }
}

@Composable
fun ExperienceItem(role: String, company: String, period: String, description: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Box(
                modifier = Modifier
                    .size(12.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primary)
            )
            Box(
                modifier = Modifier
                    .width(2.dp)
                    .height(IntrinsicSize.Max)
                    .heightIn(min = 80.dp)
                    .background(MaterialTheme.colorScheme.surfaceVariant)
            )
        }
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(text = role, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text(text = "$company • $period", fontSize = 12.sp, color = Color.Gray)
            Spacer(modifier = Modifier.height(4.dp))
            Text(text = description, style = MaterialTheme.typography.bodyMedium, fontSize = 14.sp)
        }
    }
}