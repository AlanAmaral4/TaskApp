package br.com.taskapp.model

data class Task(
    val title: String,
    val category: String,
    val isDone: Boolean = false,
)

val sampleTasks = listOf<Task>(
    Task(title = "Atividade de Android", category = "Estudos", isDone = true),
    Task(title = "Trabalho de Arquitetura de Software", category = "Estudos"),
    Task(title = "Projeto de Android", category = "Estudos"),
    Task(title = "Limpar o quarto", category = "Casa")
)