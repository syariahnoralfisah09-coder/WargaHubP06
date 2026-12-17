package id.antasari.p06.wargahub.components

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar(
    title: String
) {
    CenterAlignedTopAppBar(
        title = {
            Text(text = title)
        }
    )
}