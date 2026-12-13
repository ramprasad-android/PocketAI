# CLAUDE.md - PocketAI Android Project Guidelines

## Build & Test Commands
- **Build App (Debug)**: `./gradlew assembleDebug`
- **Run Unit Tests**: `./gradlew testDebugUnitTest`
- **Run Lint**: `./gradlew lint`
- **Clean Build**: `./gradlew clean`
- **Generate Baseline Profile**: `./gradlew generateBaselineProfile`

## Project Architecture & Modules
PocketAI is a modularized Android application structured into:
- **`:app`**: Main entry point, navigation (Jetpack Navigation 3), MainActivity, and app-level DI.
- **`:core:...`**: Reusable core modules (`:core:common`, `:core:database`, `:core:datastore`, `:core:designsystem`, `:core:domain`, `:core:model`, `:core:network`, `:core:security`).
- **`:data:...`**: Data repositories and local/remote data sources (`:data:chat`).
- **`:feature:...`**: Feature UI modules (`:feature:chat`, `:feature:history`, `:feature:login`, `:feature:settings`, `:feature:tools`).

## Coding Standards & Conventions
- **Language**: Kotlin 2.2+ with Coroutines and Flow.
- **UI Framework**: Jetpack Compose with Material 3.
- **Dependency Injection**: Hilt (`@HiltViewModel`, `@AndroidEntryPoint`, `@Singleton`).
- **Serialization**: kotlinx.serialization.
- **Security**: Google Tink encryption for sensitive tokens in DataStore.
- **Network**: Retrofit with OkHttp (SSL pinning enabled for production endpoints).
