# Kotlin Movie Application 🎬

A modern Android application for discovering and searching movies, built to demonstrate **Clean Architecture**, **Jetpack Compose**, and modern Android development practices using the [OMDb API](http://www.omdbapi.com/).

## ✨ Features

- **Discover Movies**: Browse movies by popular categories (Action, Comedy, Drama, Thriller).
- **Search capabilities**: Debounced, real-time movie search.
- **Detailed Information**: View comprehensive movie details including cast, plot, ratings, and runtime.
- **Modern UI/UX**: Fully built with **Jetpack Compose** using Material 3 design principles.
- **Infinite Scrolling**: Seamlessly load more movies using **Paging 3**.
- **Dark/Light Mode**: Adapts to the system's theme gracefully.

## 🛠️ Tech Stack & Architecture

This project is built following **Clean Architecture** principles, strictly separating concerns into three layers: `presentation`, `domain`, and `data`.

- **UI**: [Jetpack Compose](https://developer.android.com/jetpack/compose) for building native UI declaratively.
- **Architecture**: Clean Architecture + MVVM (Model-View-ViewModel).
- **Dependency Injection**: [Hilt](https://dagger.dev/hilt/) for robust, Android-optimized DI.
- **Network**: [Retrofit](https://square.github.io/retrofit/) & [OkHttp](https://square.github.io/okhttp/) for REST API communication.
- **JSON Parsing**: [Kotlinx Serialization](https://github.com/Kotlin/kotlinx.serialization) for type-safe JSON decoding.
- **Image Loading**: [Coil](https://coil-kt.github.io/coil/) for fast, asynchronous image loading.
- **Pagination**: [Paging 3](https://developer.android.com/topic/libraries/architecture/paging/v3-overview) for handling large datasets cleanly.
- **Navigation**: [Navigation Compose](https://developer.android.com/jetpack/compose/navigation) for type-safe routing.

## 🚀 Getting Started

Follow these instructions to get a copy of the project up and running on your local machine for development and testing purposes.

### Prerequisites

- Android Studio
- JDK 17
- An API key from [OMDb API](http://www.omdbapi.com/apikey.aspx)

### Installation

1. **Clone the repository:**

   ```bash
   git clone https://github.com/Miftah-Fentaw/Kotlin-Movie-Application.git
   ```

2. **Add your OMDb API Key:**
   To securely use the OMDb API without committing your key to version control, add it to your `local.properties` file.

   Create or open `local.properties` in the root of the project and add the following line:

   ```properties
   OMDB_API_KEY=your_api_key_here
   ```

3. **Build and Run:**
   Open the project in Android Studio, sync the Gradle project, and run the `app` module on an emulator or a physical device.

## 📂 Project Structure

```text
com.miftah.movie
├── util/              # Common utilities, constants, and Resource wrappers
├── domain/            # Core business logic (Use Cases, Models, Repository Interfaces)
├── data/              # Data layer (API implementations, DTOs, Mappers, PagingSources)
├── di/                # Dependency Injection modules (Hilt)
└── presentation/      # UI Layer (Compose Screens, ViewModels, Navigation)
```
