package com.santacruz.listadetareas.ui.theme.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier

@Composable
fun BottomNavigationBar() {
    var selected by remember { mutableStateOf(0) }

    NavigationBar {
        NavigationBarItem(
            selected = selected == 0,
            onClick = {selected = 0},
            label = { Text("Pendientes")},
            icon = { Icon(Icons.Default.List, contentDescription = null)}
        )

        NavigationBarItem(
            selected = selected == 1,
            onClick = { selected = 1},
            label = { Text("Completados")},
            icon = { Icon(Icons.Default.Check, contentDescription = null)}
        )
    }
}