package br.com.taskapp.ui.screen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.taskapp.ui.theme.TaskAppTheme
import br.com.taskapp.ui.viewmodel.TaskFormViewModel

data class TaskFormScreenUiState(
    val title: String = "",
    val category: String = "",
)

@Composable
fun TaskFormScreen(
    viewModel: TaskFormViewModel,
    modifier: Modifier = Modifier,
    onNavigateBack: () -> Unit,
) {
    val uiState by viewModel.uiState.collectAsState()

    TaskFormScreen(
        uiState = uiState,
        modifier = modifier,
        onTitleChange = { viewModel.updateTitle(newTitle = it) },
        onCategoryChange = { viewModel.updateCategory(newCategory = it) },
        onSaveClick = {
            if (viewModel.save()) {
                onNavigateBack()
            }
        }
    )
}

@Composable
fun TaskFormScreen(
    uiState: TaskFormScreenUiState,
    modifier: Modifier = Modifier,
    onTitleChange: (String) -> Unit,
    onCategoryChange: (String) -> Unit,
    onSaveClick: () -> Unit,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text(
            text = "Nova tarefa",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
        )
        OutlinedTextField(
            value = uiState.title,
            onValueChange = onTitleChange,
            label = { Text(text = "Título") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Sentences,
                imeAction = ImeAction.Next,
            ),
        )
        OutlinedTextField(
            value = uiState.category,
            onValueChange = onCategoryChange,
            label = { Text(text = "Categoria (ex.: Estudos, Casa)") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Sentences,
                imeAction = ImeAction.Done,
            ),
        )
        Button(
            onClick = onSaveClick,
            modifier = Modifier.fillMaxWidth(),
            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.onSurface),
        ) {
            Text(text = "Salvar tarefa")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun TaskFormScreenPreview() {
    TaskAppTheme {
        TaskFormScreen(
            uiState = TaskFormScreenUiState(
                title = "Compras",
                category = "Casa"
            ),
            onTitleChange = {},
            onCategoryChange = {},
            onSaveClick = {},
        )
    }
}