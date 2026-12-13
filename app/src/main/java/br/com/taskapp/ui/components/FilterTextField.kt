package br.com.taskapp.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import br.com.taskapp.R
import br.com.taskapp.ui.theme.TaskAppTheme

@Composable
fun FilterTextField(
    filterText: String,
    modifier: Modifier = Modifier,
    onFilterChange: (String) -> Unit,
) {
    OutlinedTextField(
        value = filterText,
        onValueChange = onFilterChange,
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(50),
        singleLine = true,
        leadingIcon = {
            Icon(
                painter = painterResource(R.drawable.outline_search_24),
                contentDescription = null,
            )
        },
        label = { Text(text = "Filtrar tarefas") },
        placeholder = { Text(text = "Digite título ou categoria...") }
    )
}

@Preview(showBackground = true)
@Composable
private fun FilterTextFieldPreview() {
    TaskAppTheme {
        FilterTextField(
            filterText = "",
            onFilterChange = {},
        )
    }
}