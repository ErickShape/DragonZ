package com.erick.dragonz.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.erick.dragonz.platform.debugLog
import com.erick.dragonz.ui.characterDetailScreen.CharacterDetailView
import com.erick.dragonz.ui.characterScreen.CharactersView
import com.erick.dragonz.ui.creditsScreen.CreditsView
import com.erick.dragonz.ui.navigation.NavigationViewModel
import com.erick.dragonz.ui.versusScreen.VersusView
import com.erick.dragonz.utils.Screens
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.annotation.KoinExperimentalAPI


@OptIn(KoinExperimentalAPI::class)
@Composable
fun NavigationWrapper(
    viewModel: NavigationViewModel = koinViewModel(),
    startDestinationInput: String? = null
){
    val navController = rememberNavController()
    val startDestinationSaved by viewModel.resolvedStartDestination.collectAsState()
    val startDestinationState = startDestinationInput ?: startDestinationSaved

    LaunchedEffect(Unit){
        debugLog("esta pantalla principal si se esta mostrando")
    }


    if (startDestinationState != null) {
        NavHost(navController = navController, startDestination = startDestinationState) {

            composable(route = Screens.HOME) {
                CharactersView(
                    onNavigate = { navController.navigate(it) },
                    onBack = { }) { characterId ->
                    navController.navigate(Screens.createDetailRoute(characterId))
                }
            }

            composable(
                route = Screens.DETAIL_ROUTE,
                arguments = listOf(navArgument("characterId") { type = NavType.IntType })
            ) { backStackEntry ->
                val characterId = backStackEntry.arguments?.getInt("characterId") ?: 0

                CharacterDetailView(
                    onNavigate = { navController.navigate(it) },
                    characterId = characterId,
                    onBack = { navController.popBackStack() }
                )
            }

            composable(route = Screens.VERSUS) {
                VersusView(
                    onNavigate = { navController.navigate(it) },
                    onBack = { navController.popBackStack() })
            }

            composable(route = Screens.CREDITS) {
                CreditsView(
                    onNavigate = { navController.navigate(it) },
                    onBack = { navController.popBackStack() })
            }
        }
    } else {
//        LoadingText()
    }
}