package com.cemalipek.note_app.presentation.settings

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.cemalipek.note_app.ThemePReferences.ThemeMode
import com.cemalipek.note_app.ThemePReferences.ThemeViewModel
import com.cemalipek.note_app.presentation.common.SimpleScreen

@Composable
fun SettingsScreen(
    onMenuClick : () -> Unit,
    vm: ThemeViewModel = hiltViewModel()
) {
    SimpleScreen(title = "Ayarlar", onMenuClick = onMenuClick) {

        val mode = vm.themeMode.collectAsStateWithLifecycle().value

        Column(Modifier.padding(16.dp)) {
            Text("Tema")
            Spacer(Modifier.height(12.dp))

            ThemeRow("Sistem", mode == ThemeMode.SYSTEM) { vm.setTheme(ThemeMode.SYSTEM) }
            ThemeRow("Açık", mode == ThemeMode.LIGHT) { vm.setTheme(ThemeMode.LIGHT) }
            ThemeRow("Koyu", mode == ThemeMode.DARK) { vm.setTheme(ThemeMode.DARK) }
        }
    }
}

@Composable
private fun ThemeRow(text: String, selected: Boolean, onClick: () -> Unit) {
    Row(
        Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(selected = selected, onClick = onClick)
        Text(text, modifier = Modifier.padding(start = 8.dp))
    }
}

