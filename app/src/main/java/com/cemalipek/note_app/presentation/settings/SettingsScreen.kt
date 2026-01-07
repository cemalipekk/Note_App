package com.cemalipek.note_app.presentation.settings

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.cemalipek.note_app.presentation.common.SimpleScreen

@Composable
fun SettingsScreen(
    onMenuClick : () -> Unit
){
    SimpleScreen(title = "Ayarlar", onMenuClick = onMenuClick) {
        Text("Ayarlar ekranı.")
        Spacer(Modifier.height(12.dp))
        Text("İleride: Tema (dark/light), grid sütun sayısı, dil vb.")
    }
}