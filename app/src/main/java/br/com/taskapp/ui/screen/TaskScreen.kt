package br.com.taskapp.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.taskapp.model.Task
import br.com.taskapp.model.sampleTasks
import br.com.taskapp.ui.components.FilterTextField
import br.com.taskapp.ui.components.SummaryCard
import br.com.taskapp.ui.components.TaskItemCard
import br.com.taskapp.ui.theme.TaskAppTheme

@Composable
fun TaskScreen(
    tasks: List<Task>,
    filterText: String,
    modifier: Modifier = Modifier,
    onFilterChange: (String) -> Unit,
    onToggleDone: (Task) -> Unit,
    onDeleteClick: (Task) -> Unit,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        SummaryCard(
            doneCount = tasks.count { it.isDone },
            totalCount = tasks.size,
            modifier = Modifier.padding(top = 16.dp),
        )
        FilterTextField(
            filterText = filterText,
            onFilterChange = onFilterChange
        )
        Text(
            text = "Minhas tarefas",
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(bottom = 80.dp)
        ) {
            items(tasks) { task ->
                TaskItemCard(
                    task = task,
                    onToggleDone = { onToggleDone(task) },
                    onDeleteClick = { onDeleteClick(task) }
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun TaskScreenPreview() {
    TaskAppTheme {
        TaskScreen(
            tasks = sampleTasks,
            filterText = "",
            onFilterChange = {},
            onToggleDone = {},
            onDeleteClick = {},
        )
    }
}