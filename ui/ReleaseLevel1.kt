package com.example.pw27.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pw27.viewmodel.ReleaseAuditViewModel

@Composable
fun ReleaseLevel1(vm: ReleaseAuditViewModel = viewModel()) {
    val info = vm.diagnostics
    val steps by vm.checklist.collectAsState()

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("Базовий реліз: інформація збірки та підпису", style = MaterialTheme.typography.titleMedium)

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text("Package ID: ${info.applicationId}", style = MaterialTheme.typography.bodySmall)
                Text("Версія: ${info.versionName} (code ${info.versionCode})")
                Text("Тип збірки: ${info.buildType}")
                Text("SHA-256 підпису: ${info.signatureSha256}", style = MaterialTheme.typography.bodySmall)
            }
        }

        Text("Чекліст підготовки APK/AAB:", style = MaterialTheme.typography.titleSmall)
        LazyColumn(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            items(steps, key = { it.id }) { step ->
                Row(
                    modifier = Modifier.fillMaxWidth().clickable { vm.toggleStep(step.id) },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(checked = step.isDone, onCheckedChange = { vm.toggleStep(step.id) })
                    Text(step.title, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}