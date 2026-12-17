package id.antasari.p06.wargahub.components

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

@Composable
fun AppBottomBar() {
    NavigationBar {
        NavigationBarItem(
            selected = true,
            onClick = {},
            icon = {},
            label = { Text("Beranda") }
        )

        NavigationBarItem(
            selected = false,
            onClick = {},
            icon = {},
            label = { Text("Profil") }
        )

        NavigationBarItem(
            selected = false,
            onClick = {},
            icon = {},
            label = { Text("Pengaturan") }
        )
    }
}