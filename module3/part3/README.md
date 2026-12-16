# Module 3 — Part 3 (tasks 7–8)

TodoList implements Clean Architecture with Data, Domain and Presentation layers.

- Data: JSON asset, DTO mapping and in-memory repository.
- Domain: TodoItem, repository contract, GetTodosUseCase and ToggleTodoUseCase.
- Presentation: ViewModel, list and detail screens, and reusable todo row.
- Navigation: list and detail destinations; details receive only the task ID.

The three original tasks are loaded from assets/todos.json. Toggling a checkbox updates the in-memory list and survives configuration changes through the ViewModel. Restarting the process reloads the original asset.

## Tests

```bash
./gradlew :module3:part3:testDebugUnitTest
./gradlew :module3:part3:connectedDebugAndroidTest
```

Two JVM tests exercise the real repository and domain use cases with a deterministic data source. Three instrumented Compose tests exercise the actual Activity: all JSON tasks, checkbox state, and List → Detail → List navigation. Run the latter on a connected device or emulator.
