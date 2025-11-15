package com.mk.perudecide.ui.components

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector

data class BottomItem(
  val route: String,
  val title: String,
  val icon: ImageVector
)

@Composable
fun BottomBar(
  items: List<BottomItem>,
  currentRoute: String?,
  onNavigate: (String) -> Unit
) {
  NavigationBar {
    items.forEach { item ->
      NavigationBarItem(
        selected = currentRoute == item.route,
        onClick = { onNavigate(item.route) },
        label = { Text(item.title) },
        icon = { Icon(item.icon, contentDescription = item.title) }
      )
    }
  }
}
