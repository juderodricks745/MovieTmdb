# Personal IMDB (MovieTmdb)

A modern Android application built with **Jetpack Compose** and **Clean Architecture**, showcasing a **Neobrutalist UI design system**, multi-language support, robust paging, debounce-based movie search, and reactive dark/light themes.

---

## ✨ Features

- **Neobrutalist UI Design System**:
  - Bold 2px-3px outlines, crisp hard offset shadows, and solid tactile surfaces.
  - Distinct Light (`#F7F4EB`) and Dark (`#17171C`) theme color schemes.
- **Multi-Language Support**:
  - Built-in support for **8 languages**: English, Hindi (हिंदी), Marathi (मराठी), Urdu (اردو), Tamil (தமிழ்), German (Deutsch), Korean (한국어), and Arabic (العربية).
  - Custom Neobrutalist language selection dialog using Android's modern app locales API (`AppCompatDelegate.setApplicationLocales`).
- **Reactive Dark & Light Theme Toggle**:
  - Seamless, non-glitchy reactive theme switching via Jetpack DataStore preferences and Compose state collection.
- **Debounced Movie Search**:
  - Fast, non-paginated search with coroutines `.debounce(300L)` and `.distinctUntilChanged()`.
  - Empty states, error handling with retry functionality, and query highlighting.
- **Jetpack Navigation & Animations**:
  - Smooth horizontal slide and fade transition animations across screens.
- **Paging 3 & Hilt Dependency Injection**:
  - Efficient paginated loading for popular movies with `Paging3` and full Hilt integration.
- **Comprehensive Testing**:
  - JUnit 4 & Compose UI test suite (`AndroidJUnit4`, `createComposeRule`) covering screen states, components, and interactions.

---

## 🛠️ Tech Stack & Architecture

- **UI Framework**: Jetpack Compose, Material 3
- **Architecture**: MVVM (Model-View-ViewModel) + Clean Architecture
- **Dependency Injection**: Dagger Hilt
- **Asynchronous**: Kotlin Coroutines & Flows
- **Networking**: Ktor Client (`search/movie`, `movie/popular`)
- **Pagination**: Paging 3 (`LazyVerticalGrid`, `LazyPagingItems`)
- **Persistence**: Jetpack DataStore Preferences
- **Testing**: JUnit 4, Turbine, Coroutines Test, Compose UI Testing (`ui-test-junit4`)

---

## 🚀 Getting Started

1. **Clone the repository**:
   ```bash
   git clone https://github.com/juderodricks745/MovieTmdb.git
   ```
2. **Configure API Key**:
   - Create a `movie.properties` file in the root directory.
   - Add your TMDB API key:
     ```properties
     MOVIE_API_KEY=your_tmdb_api_key_here
     ```
3. **Build & Run**:
   - Open the project in Android Studio (Jellyfish / Koala or newer).
   - Sync Gradle and run the app on an emulator or physical device.
