package com.example.pw27.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
fun ReleaseLevel3(vm: ReleaseAuditViewModel = viewModel()) {
    val info = vm.diagnostics
    val nodes by vm.nodes.collectAsState()
    val meta = vm.playMeta

    Box(
        modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(14.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(modifier = Modifier.widthIn(max = 560.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Просунутий: релізна перевірка та Google Play", style = MaterialTheme.typography.titleMedium)

            Text("Перевірка функцій підстанції (ліміт ${info.alertLimitMw} МВт):", style = MaterialTheme.typography.titleSmall)
            nodes.forEach { node ->
                val overloaded = node.powerMw > info.alertLimitMw
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = if (overloaded) MaterialTheme.colorScheme.errorContainer else MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(10.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(node.code, style = MaterialTheme.typography.titleSmall)
                            Text("${String.format("%.1f", node.powerMw)} МВт • ${node.voltageKv} кВ")
                        }
                        OutlinedButton(onClick = { vm.increaseTestLoad(node.code) }) {
                            Text("+4 МВт")
                        }
                    }
                }
            }

            Text("Метадані для Google Play Console:", style = MaterialTheme.typography.titleSmall)
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text("Назва: ${meta.appTitle}", style = MaterialTheme.typography.titleSmall)
                    Text("Короткий опис: ${meta.shortDescription}", style = MaterialTheme.typography.bodySmall)
                    Text("Повний опис: ${meta.fullDescription}", style = MaterialTheme.typography.bodySmall)
                    Text("Категорія: ${meta.category} • Вік: ${meta.contentRating}", style = MaterialTheme.typography.labelSmall)
                }
            }
        }
    }
}