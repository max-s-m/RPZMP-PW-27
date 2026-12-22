package com.example.pw27.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pw27.viewmodel.ReleaseAuditViewModel

@Composable
fun ReleaseLevel2(vm: ReleaseAuditViewModel = viewModel()) {
    val info = vm.diagnostics

    Column(modifier = Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Text("Середній: Build Flavors та R8 / ProGuard", style = MaterialTheme.typography.titleMedium)

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
        ) {
            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text("Активний Flavor: ${info.flavor}", style = MaterialTheme.typography.titleSmall)
                Text("Режим підстанції: ${info.substationMode}")
                Text("Поріг тривоги Flavor: ${info.alertLimitMw} МВт")
            }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text("Перевірка R8 / ProGuard:", style = MaterialTheme.typography.titleSmall)
                Text("Захищена модель @Keep збережена: ${if (info.isR8SafeModelIntact) "ТАК" else "НІ"}")
                Text(
                    "Оптимізація та мінімізація ресурсів: " +
                            if (info.buildType == "release") "УВІМКНЕНО" else "Вимкнено (Debug)",
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}