package com.mk.perudecide.ui.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.HowToVote
import androidx.compose.material.icons.automirrored.filled.Article
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.mk.perudecide.navigation.AppNavHost
import com.mk.perudecide.ui.components.BottomBar
import com.mk.perudecide.ui.components.BottomItem


@Composable
fun MainScreen() {

  val navController = rememberNavController()
  val backStack by navController.currentBackStackEntryAsState()
  val currentRoute = backStack?.destination?.route

  val items = listOf(
    BottomItem("home", "Inicio", Icons.Filled.Home),
    BottomItem("calendario", "Calendario", Icons.Filled.CalendarMonth),
    BottomItem("mivoto", "Mi Voto", Icons.Filled.HowToVote),
    BottomItem("noticias", "Noticias", Icons.AutoMirrored.Filled.Article) // corregido
  )

  Scaffold(
    modifier = Modifier.fillMaxSize(),
    bottomBar = {
      BottomBar(
        items = items,
        currentRoute = currentRoute,
        onNavigate = { navController.navigate(it) }
      )
    }
  ) { innerPadding ->
    AppNavHost(
      navController = navController,
      modifier = Modifier.padding(innerPadding)
    )
  }
}
