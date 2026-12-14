package br.com.taskapp

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import br.com.taskapp.ui.screen.TaskScreen
import br.com.taskapp.ui.theme.TaskAppTheme
import br.com.taskapp.ui.viewmodel.TaskViewModel

class MainActivity : ComponentActivity() {

    private val viewModel by viewModels<TaskViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TaskAppTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    floatingActionButton = {
                        FloatingActionButton(
                            onClick = {
                                val intent = Intent(this, TaskFormActivity::class.java)
                                startActivity(intent)
                            },
                            modifier = Modifier.border(
                                width = 1.5.dp,
                                color = MaterialTheme.colorScheme.onSurface,
                                shape = FloatingActionButtonDefaults.shape,
                            ),
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.outline_add_24),
                                contentDescription = "Nova tarefa",
                            )
                        }
                    }
                ) { innerPadding ->
                    TaskScreen(
                        viewModel = viewModel,
                        modifier = Modifier.padding(innerPadding),
                    )
                }
            }
        }
    }
}