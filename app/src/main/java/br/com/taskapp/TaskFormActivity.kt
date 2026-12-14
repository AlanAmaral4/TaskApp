package br.com.taskapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import br.com.taskapp.ui.screen.TaskFormScreen
import br.com.taskapp.ui.theme.TaskAppTheme
import br.com.taskapp.ui.viewmodel.TaskFormViewModel

class TaskFormActivity : ComponentActivity() {

    private val viewModel by viewModels<TaskFormViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TaskAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    TaskFormScreen(
                        viewModel = viewModel,
                        modifier = Modifier.padding(paddingValues = innerPadding),
                        onNavigateBack = {
                            finish()
                        }
                    )
                }
            }
        }
    }
}