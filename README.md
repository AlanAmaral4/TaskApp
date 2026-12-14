# TaskApp

Aplicativo Android de **lista de tarefas**, feito em **Kotlin** com **Jetpack Compose** (Material 3).

Projeto desenvolvido como **Trabalho Final** da cadeira de **Programação para Dispositivos Móveis I**, aplicando gerenciamento de estado com **ViewModel**, **StateFlow** e **fluxo unidirecional de dados (UDF)**.

## Funcionalidades

- **Lista de tarefas** com título e categoria.
- **Concluir tarefa**: a caixinha marca ou desmarca a tarefa, e o título da tarefa concluída aparece riscado.
- **Resumo** com o contador de tarefas concluídas (por exemplo, "1 de 4 concluídas"), calculado a partir da lista exibida.
- **Filtro** por título ou categoria, sem diferenciar maiúsculas de minúsculas. O contador é recalculado para as tarefas filtradas.
- **Cadastro** de novas tarefas. Título e categoria são obrigatórios: se algum estiver vazio (ou só com espaços), a tarefa não é salva e o formulário continua aberto.
- **Exclusão** de tarefas, com o filtro ativo continuando aplicado.
- **Atualização automática**: a lista reflete na hora o que foi cadastrado, concluído ou excluído.
- **Estado preservado na rotação da tela**: o texto do filtro e os campos do formulário não se perdem ao girar o aparelho.

## Arquitetura

O app segue o fluxo unidirecional de dados: o estado desce e os eventos sobem.

```
TaskDao  →  ViewModel (StateFlow<UiState>)  →  tela stateful  →  tela stateless
                     ↑                                                │
                     └──────────── eventos (lambdas) ─────────────────┘
```

- **`TaskDao`** simula um banco de dados em memória com um `StateFlow`. A lista fica num `companion object`, então as duas telas compartilham os mesmos dados.
- **ViewModels** guardam o estado de cada tela num `MutableStateFlow` privado e o expõem como `StateFlow` só de leitura (*backing property*). As mudanças usam `.update { it.copy(...) }`. O `TaskViewModel` observa o DAO e refiltra a lista sempre que ela muda.
- **Telas** têm duas versões: a *stateful*, que recebe o ViewModel e coleta o estado com `collectAsState()`, e a *stateless*, que só desenha o que recebe e avisa os eventos por lambdas. Os `@Preview` usam a versão stateless.
- **Navegação** é feita por Activities: `MainActivity` (lista) abre `TaskFormActivity` (cadastro) pelo botão "+", e o formulário fecha com `finish()` ao salvar.

## Estrutura

```
app/src/main/java/br/com/taskapp/
├── MainActivity.kt              # tela principal
├── TaskFormActivity.kt          # tela de cadastro
├── dao/TaskDao.kt               # dados em memória
├── model/Task.kt                # modelo e dados de exemplo
└── ui/
    ├── components/              # SummaryCard, FilterTextField, TaskItemCard
    ├── screen/                  # TaskScreen e TaskFormScreen (+ UiStates)
    ├── theme/                   # tema Material 3
    └── viewmodel/               # TaskViewModel e TaskFormViewModel
```

## Tecnologias

- Kotlin 2.2
- Jetpack Compose com Material 3
- Android Architecture Components: `ViewModel` e `viewModelScope`
- Kotlin Coroutines e `StateFlow`
- Android Gradle Plugin 9.5 e Gradle 9.6
- `minSdk` 24 (Android 7.0) e `compileSdk` 37

## Como executar

1. Clone o repositório.
2. Abra a pasta no **Android Studio**.
3. Aguarde a sincronização do Gradle.
4. Rode a configuração **app** num emulador ou aparelho com Android 7.0 ou superior.

Pela linha de comando:

```bash
./gradlew assembleDebug     # gera o APK de debug
./gradlew installDebug      # instala no emulador/aparelho conectado
```
