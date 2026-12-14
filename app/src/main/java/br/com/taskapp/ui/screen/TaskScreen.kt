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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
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
import br.com.taskapp.ui.viewmodel.TaskViewModel

data class TaskScreenUiState(
    val tasks: List<Task> = emptyList(),
    val filterText: String = "",
    val doneCount: Int = 0,
)

@Composable
fun TaskScreen(
    viewModel: TaskViewModel,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()

    TaskScreen(
        uiState = uiState,
        modifier = modifier,
        onFilterChange = { viewModel.updateFilter(text = it) },
        onToggleDone = { viewModel.toggleDone(task = it) },
        onDeleteClick = { viewModel.removeTask(task = it) }
    )
}

@Composable
fun TaskScreen(
    uiState: TaskScreenUiState,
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
            doneCount = uiState.doneCount,
            totalCount = uiState.tasks.size,
            modifier = Modifier.padding(top = 16.dp),
        )
        FilterTextField(
            filterText = uiState.filterText,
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
            items(uiState.tasks) { task ->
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
            uiState = TaskScreenUiState(
                tasks = sampleTasks,
                doneCount = sampleTasks.count { it.isDone }
            ),
            onFilterChange = {},
            onToggleDone = {},
            onDeleteClick = {},
        )
    }
}