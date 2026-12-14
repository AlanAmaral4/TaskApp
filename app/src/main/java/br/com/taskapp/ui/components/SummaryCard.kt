package br.com.taskapp.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.taskapp.model.sampleTasks
import br.com.taskapp.ui.theme.TaskAppTheme

@Composable
fun SummaryCard(
    doneCount: Int,
    totalCount: Int,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.onSurface),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Resumo",
                style = MaterialTheme.typography.bodyMedium,
            )
            Text(
                text = "$doneCount de $totalCount concluídas",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SummaryCardPreview() {
    TaskAppTheme {
        SummaryCard(
            doneCount = sampleTasks.count { it.isDone },
            totalCount = sampleTasks.size,
        )
    }
}