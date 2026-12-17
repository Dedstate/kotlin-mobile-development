# Module 3 — Part 3 (task 7)

TodoList architecture scaffold for Clean Architecture, MVVM and unidirectional data flow.

```text
com.example.todolist
├── data
│   ├── local/TodoJsonDataSource.kt
│   ├── model/TodoItemDto.kt
│   └── repository/TodoRepositoryImpl.kt
├── domain
│   ├── model/TodoItem.kt
│   ├── repository/TodoRepository.kt
│   └── usecase/
├── presentation
│   ├── ui/component/
│   ├── ui/screen/
│   └── viewmodel/
├── navigation/TodoNavGraph.kt
└── MainActivity.kt
```

- **Clean Architecture:** the repository contract and use cases belong to Domain; Data implements the contract and declares a JSON source. Task changes are exposed as `Flow<List<TodoItem>>` through `ObserveTodosUseCase`; writes use suspending functions.
- **MVVM:** the ViewModel owns the UI state and receives UI actions.
- **UDF:** UI actions go to the ViewModel; the read-only state flows back to the UI.

The data source, repository operations and ViewModel action handling are intentionally unimplemented. Screens are placeholders. The sample JSON and navigation graph are included as structural references.

Task 8 (unit and UI tests) is omitted under the revised coursework requirements.
