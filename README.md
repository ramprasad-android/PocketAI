# PocketAI 🤖📱

PocketAI is a modern, feature-rich, modular Android application built with **Jetpack Compose**, **Kotlin Coroutines**, **Hilt (Dependency Injection)**, **Room**, **DataStore**, and **Clean Architecture**. It provides local AI interactions, chat history, customizable settings, user authentication, and utility tools packaged in a highly scalable multi-module project structure.

---

## 🏗️ Architecture Overview

PocketAI follows **Clean Architecture** principles combined with **Modularization** (separation of concerns by feature, data, and core layers) and the **MVVM (Model-View-ViewModel)** pattern for UI layers.

```
┌────────────────────────────────────────────────────────┐
│                        :app                            │
│           (App Entry, Navigation Host, DI)             │
└───────────┬──────────────────────┬─────────────────────┘
            │                      │
            ▼                      ▼
┌───────────────────────┐  ┌─────────────────────────────┐
│    :feature:*         │  │         :data:*             │
│ (Chat, Login, Settings│  │  (Chat Repository & APIs)   │
│    History, Tools)    │  └─────────────┬───────────────┘
└───────────┬───────────┘                │
            │                            │
            └──────────────┬─────────────┘
                           │
                           ▼
┌────────────────────────────────────────────────────────┐
│                        :core:*                         │
│     (Model, Domain, Database, Network, Security, etc.) │
└────────────────────────────────────────────────────────┘
```

### Key Architectural Pillars:
1. **Unidirectional Data Flow (UDF):** State flows down from ViewModels (`StateFlow`) to Composables, and user events flow up via callbacks/lambdas.
2. **Modularization:** Features and data layers are isolated into independent Gradle modules, enforcing strict dependency boundaries.
3. **Dependency Injection:** Powered by **Google Hilt**, enabling testable and decoupled components.
4. **Modern Android UI:** Built entirely with **Jetpack Compose** and **Material 3 (M3)** design system.

---

## 📦 Module Breakdown & Usage

| Module Path | Type | Description |
| :--- | :--- | :--- |
| `:app` | Application | Main entry point (`PocketAIApplication`), Hilt component container, App navigation host (`AppNavHost`), and theme definitions. |
| `:core:model` | Android Library | Core domain models, data classes (`ChatMessage`, `MessageSender`, user profile entities, etc.). |
| `:core:domain` | Android Library | Use cases, repository interfaces, and business logic independent of UI or data implementation details. |
| `:core:database` | Android Library | Room database setup, entities, DAOs (`ChatDao`, etc.), and database migrations. |
| `:core:datastore` | Android Library | Jetpack DataStore for persistent key-value storage (user preferences, theme settings, auth tokens). |
| `:core:network` | Android Library | Network clients, HTTP interceptors, API service definitions (Retrofit/Ktor setup). |
| `:core:security` | Android Library | Security utilities, encryption, secure storage (EncryptedSharedPreferences / Tink). |
| `:core:common` | Android Library | Common extensions, dispatchers, error handling utils, and shared UI helpers. |
| `:core:designsystem` | Android Library | Design system tokens, custom atomic UI components, theme typography, colors, and preview wrappers. |
| `:data:chat` | Android Library | Concrete repository implementations for chat, local DB integration, and AI engine communication. |
| `:feature:chat` | Android Library | Chat feature screen (`ChatScreen`), `ChatViewModel`, typing indicators, message bubbles, and suggestion chips. |
| `:feature:history` | Android Library | Chat history and session management screen and ViewModel. |
| `:feature:login` | Android Library | Authentication and login/signup flows (`AuthScreen`), biometric/credential manager integration. |
| `:feature:settings` | Android Library | App settings screen (`SettingsScreen`), preferences toggles (theme, AI model, server endpoints). |
| `:feature:tools` | Android Library | AI utility tools and auxiliary feature modules. |
| `:build-logic` | Android Library | Convention plugins and shared Gradle build scripts. |
| `:benchmark` | Android Test | Macrobenchmark and performance profiling tests. |
| `:microbenchmark` | Android Library | Microbenchmark performance tests. |

---

## 🔬 Low-Level Design (LLD)

### 1. Data Flow & State Management
- **UI State (`StateFlow`):** ViewModels expose immutable `StateFlow<UiState>` collected in Composables via `collectAsStateWithLifecycle()`.
- **Events:** UI actions invoke ViewModel functions (e.g., `viewModel.sendMessage(text)`), which trigger coroutines on `viewModelScope`.
- **Repository Pattern:** Repositories abstract data sources (Room Database, DataStore, Remote AI endpoints) and emit reactive streams (`Flow`).

### 2. Database & Persistence Layer (`:core:database`)
- **Room DB:** SQLite abstraction layer with `@Entity` classes and `@Dao` interfaces.
- **Transactions:** Coroutine-backed suspend functions and `Flow` observation for real-time reactive updates (e.g., chat messages syncing instantly across UI).

### 3. Dependency Injection (DI Graph)
- **Hilt Modules:** Scoped singletons for Database (`@Singleton DatabaseModule`), Dispatchers, Repositories, and Network clients.
- **ViewModel Injection:** `@HiltViewModel` annotations with constructor injection for repositories and use cases.

### 4. Navigation (`:app` & Navigation Compose)
- **Top-level Navigation:** Managed via `AppNavHost` connecting authentication (`AuthScreen`), main dashboard (`MainScreen`), chat (`ChatScreen`), history, settings, and tools.
- **State Preservation:** Navigation backstack and view state preserved across configuration changes.

---

## 🚀 Getting Started

### Prerequisites
- **Android Studio:** Ladybug / Meerkat or newer (with Kotlin 2.0+ support).
- **JDK:** Java 11 or 17.
- **Android SDK:** Compile SDK 37, Min SDK 24.

### Building & Running
1. Clone the repository.
2. Open the project in Android Studio.
3. Sync project with Gradle files (`File > Sync Project with Gradle Files`).
4. Run the `:app` configuration on an emulator or physical device.
