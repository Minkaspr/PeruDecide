package com.mk.perudecide.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.NavHostController
import com.mk.perudecide.ui.screens.home.HomeScreen
import com.mk.perudecide.ui.screens.calendario.CalendarioScreen
import com.mk.perudecide.ui.screens.mivoto.MiVotoScreen
import com.mk.perudecide.ui.screens.noticias.NoticiasScreen

@Composable
fun AppNavHost(
  navController: NavHostController,
  modifier: Modifier = Modifier
) {

  NavHost(
    navController = navController,
    startDestination = "home",
    modifier = modifier
  ) {

    composable("home") { HomeScreen() }
    composable("calendario") { CalendarioScreen() }
    composable("mivoto") { MiVotoScreen() }
    composable("noticias") { NoticiasScreen() }
  }
}
