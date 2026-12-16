<div align="center">

# 🗺️ ASTU Campus Map

### The official offline-first campus navigator for **Adama Science and Technology University**

*Find any building, room, lab, or cafeteria on campus — then get turn-by-turn walking directions, voice guidance, and answers from an AI campus guide.*

[![Kotlin](https://img.shields.io/badge/Kotlin-2.0-7F52FF?logo=kotlin&logoColor=white)](https://kotlinlang.org)
[![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4?logo=android&logoColor=white)](https://developer.android.com/jetpack/compose)
[![OSMDroid](https://img.shields.io/badge/Map-OSMDroid-3DDC84?logo=openstreetmap&logoColor=white)](https://osmdroid.github.io/)
[![Min SDK](https://img.shields.io/badge/Min%20SDK-26%20(Android%208.0)-3DDC84?logo=android&logoColor=white)]()
[![API](https://img.shields.io/badge/REST%20API-Vercel%20Edge-000000?logo=vercel&logoColor=white)](./API_DOCUMENTATION.md)
[![AI Guide](https://img.shields.io/badge/AI%20Guide-Groq%20LLaMA%203.3-FF5500?logo=meta&logoColor=white)](./API_DOCUMENTATION.md)
[![License](https://img.shields.io/badge/License-MIT-green.svg)](#-license)

</div>

---

## 📖 About

**ASTU Campus Map** is a native Android application built for the **Adama Science and Technology University (ASTU)** community — designed for **students, faculty & staff, and campus visitors** who need to find their way around one of Ethiopia's largest science campuses.

Whether you are a **freshman looking for your first lecture hall**, a **visitor trying to find the registrar's office**, or a **student hunting for an open study spot in the library**, ASTU Campus Map gives you a live, searchable, turn-by-turn guide to the entire campus — **even when you are offline**.

---

## ✨ Features

### 🔍 Smart Search & Discovery
| Feature | Description |
| :--- | :--- |
| **Instant search** | Ranked fuzzy search across building names, codes (`Block C3`), aliases, departments, and individual rooms |
| **Category chips** | One-tap filters for ☕ Cafes · 📚 Libraries · 🏛️ Admin · 🎓 Faculties · 🛏️ Dorms · 🏋️ Sports |
| **Rich place details** | Bottom sheet with building code, floor-by-floor room directory, capacity, equipment, and work descriptions |
| **Room-level search** | Filter rooms inside a building by floor, name, or equipment (e.g. "microscope", "lab") |
| **Live open/closed status** | `OperatingHoursEngine` computes real-time open / closing-soon / closed status for every facility |

### 🧭 Navigation & Routing
| Feature | Description |
| :--- | :--- |
| **Dijkstra pathfinder** | Shortest walking route computed on a real campus graph of **363 waypoints & 491 path edges** |
| **Turn-by-turn steps** | Human-readable instructions ("Turn left", "Head northeast") generated from bearing analysis |
| **Live navigation HUD** | Maneuver icons, distance-to-turn, total progress, next-step preview, and step scrubbing |
| **Voice guidance** | Text-to-speech read-aloud of every instruction, with a mute toggle |
| **Route simulation** | Preview a full route end-to-end without walking it — perfect for planning before you leave |
| **Alternative routes** | Swap between suggested paths with a single tap |
| **Wheelchair-accessible mode** | Accessibility-aware routing toggle for barrier-free paths |
| **From "My Location"** | Routes automatically re-anchor to your live GPS position as you walk |

### 📡 Location & Orientation
- 🛰️ **Live GPS tracking** with smooth camera recentering
- 🧭 **Magnetometer compass** with optional *compass-follow* mode (map rotates with you)
- 📍 One-tap **recenter** and quick **directions** floating action buttons

### 🤖 AI Campus Guide
- 💬 In-app chat assistant powered by **Groq LLaMA 3.3 70B** via the ASTU backend
- 🏢 Answers questions about faculties, labs, cafeterias, libraries, and admin services
- 📍 Returns **tappable suggested places** and **navigation actions** directly from chat — ask *"Where is the mechanical engineering lab?"* and jump straight to the route

### 📴 Offline-First Data
- 🗂️ Full campus dataset ships **bundled in the APK** (`assets/campus.json`) — search & routing work with zero connectivity
- 🔄 Background sync pulls the latest campus changes from the REST API whenever the server is reachable
- 💾 Local caching via `CampusRepository` so updates persist between sessions

---

## 📱 App Preview

<div align="center">

| 🗺️ Explore Map | 🔎 Search & Discover | 🧭 Turn-by-Turn Navigation |
| :---: | :---: | :---: |
| *Satellite / roadmap toggle, category chips, building polygons* | *Ranked results across buildings, rooms & aliases* | *Live HUD, voice guidance, step simulation* |

| 🏢 Place Details | 🤖 AI Campus Guide | ♿ Accessible Routing |
| :---: | :---: | :---: |
| *Floors, rooms, equipment, open/closed status* | *Groq LLaMA chat with tap-to-navigate places* | *Wheelchair-aware pathfinding* |

> 📸 **Screenshots coming soon** — drop device captures into `docs/screenshots/` and link them here.

</div>

---

## 📊 Campus Data at a Glance

| Metric | Value |
| :--- | :--- |
| 🏛️ Mapped buildings | **25** |
| 🚪 Indexed rooms | **133** |
| 📍 Navigation waypoints | **363** |
| 🛣️ Path edges | **491** |
| 🏷️ Categories | Academic · Administrative · Library · Dormitory · Sports · Dining · Other |
| 🎯 Campus center | `8.5638° N, 39.2905° E` (Adama, Ethiopia) |

---

## 🛠️ Tech Stack

| Layer | Technology |
| :--- | :--- |
| **Language** | Kotlin 2.0 · Java 17 target |
| **UI** | Jetpack Compose · Material 3 · Compose BOM `2024.06.00` |
| **Architecture** | MVVM — single `MapViewModel` exposing an immutable `MapUiState` via `StateFlow` |
| **Map rendering** | OSMDroid 6.1.18 (Google Satellite & Roadmap tile sources) |
| **Networking** | OkHttp 4.12 + Kotlinx Serialization 1.6.3 |
| **Location** | Google Play Services Location 21.3 · Magnetometer compass sensor |
| **Speech** | Android `TextToSpeech` for voice guidance |
| **Backend** | Edge-optimized REST API on Vercel (sub-30 ms responses) — see [`API_DOCUMENTATION.md`](./API_DOCUMENTATION.md) |
| **AI** | Groq LLaMA 3.3 70B with structured `actions` & `suggestedPlaces` payloads |

---

## 🏗️ Architecture

```
┌─────────────────────────── UI (Jetpack Compose) ───────────────────────────┐
│  MainActivity ─ TopSearchBar ─ MapViewContainer ─ PlaceDetailBottomSheet   │
│               ─ DirectionsPanel ─ NavigationHUD ─ AiChatDialog            │
└──────────────────────────────────┬────────────────────────────────────────┘
                                   │  StateFlow<MapUiState>
                          ┌────────▼────────┐
                          │  MapViewModel   │  ← single source of truth
                          └───┬─────────┬───┘
             ┌────────────────┘         └───────────────┐
      ┌──────▼──────┐  ┌──────────────┐  ┌──────────────▼──────┐
      │  domain/    │  │   data/      │  │    location/        │
      │ Dijkstra    │  │ CampusRepo   │  │ LocationTracker     │
      │ SearchEngine│  │ AstuApiClient│  │ CompassSensor       │
      │ Operating   │  │ (offline +   │  │ TtsManager          │
      │ HoursEngine │  │  API sync)   │  │                     │
      └─────────────┘  └──────┬───────┘  └─────────────────────┘
                              │
                    ┌─────────▼──────────┐
                    │  Vercel REST API   │  + bundled assets/campus.json
                    └────────────────────┘
```

### 📂 Project Structure

```
app/src/main/java/com/astu/map/
├── MainActivity.kt              # Entry point, permission flow, UI layering
├── model/
│   └── CampusModels.kt          # Buildings, rooms, graph, routes, chat models
├── data/
│   ├── CampusRepository.kt      # Offline cache + asset loading
│   └── AstuApiClient.kt         # REST sync, health check, AI chat
├── domain/
│   ├── DijkstraRouter.kt        # Shortest path, bearings, step generation
│   ├── SearchEngine.kt          # Ranked multi-field search
│   └── OperatingHoursEngine.kt  # Live open/closed status
├── location/
│   ├── LocationTracker.kt       # GPS location updates
│   ├── CompassSensor.kt         # Magnetometer heading
│   └── TtsManager.kt            # Voice guidance
└── ui/
    ├── MapViewModel.kt          # All app logic & state transitions
    ├── MapUiState.kt            # Immutable UI state
    ├── MapViewContainer.kt      # OSMDroid map, polygons, markers, routes
    ├── TopSearchBar.kt          # Search + category chips + AI entry
    ├── PlaceDetailBottomSheet.kt# Building/room explorer
    ├── DirectionsPanel.kt       # Origin/destination + accessibility
    ├── NavigationHUD.kt         # Live turn-by-turn guidance
    ├── AiChatDialog.kt          # AI campus guide chat
    └── MarkerUtils.kt           # Category-colored map markers
```

---

## 🚀 Getting Started

### Prerequisites
- **Android Studio** (Koala or newer)
- **JDK 17**
- Android device or emulator running **Android 8.0 (API 26)+**

### 1️⃣ Clone the repository

```bash
git clone https://github.com/abukiw86-oss/AstuMap-mobile.git
cd AstuMap-mobile
```

### 2️⃣ Configure secrets

Create (or edit) a `local.properties` file in the project root — it is git-ignored and already used by the build:

```properties
sdk.dir=/path/to/your/Android/sdk

# CARTO / tile API key used for satellite & roadmap tiles
CARTO_API_KEY=your_carto_api_key_here

# Backend base URL (defaults to the production deployment)
API_BASE_URL=https://astu-map.vercel.app
```

> ⚠️ `CARTO_API_KEY` and `API_BASE_URL` are read from `local.properties` or environment variables and injected via `BuildConfig`. Never commit real keys.

### 3️⃣ Build & run

```bash
# Debug build
./gradlew assembleDebug

# Or just run from Android Studio ▶
```

The installable APK lands at `app/build/outputs/apk/debug/app-debug.apk`.

---

## 📡 Backend API

The mobile app is powered by the **ASTU Campus Navigator REST API** — a public, CORS-enabled, edge-optimized service.

| Method | Endpoint | Purpose |
| :--- | :--- | :--- |
| `GET` | `/api` | Health check & endpoint directory |
| `GET` | `/api/campus` | Full dataset for offline sync |
| `GET` | `/api/buildings` · `/api/buildings/:id` | Building directory & details |
| `GET` | `/api/search` | Ranked campus search |
| `GET` | `/api/places/nearby` | Amenities sorted by walking distance |
| `GET/POST` | `/api/route` | Dijkstra turn-by-turn routes |
| `POST` | `/api/chat` | AI Campus Guide (Groq LLaMA 3.3 70B) |

📖 Full request/response schemas, parameters, and curl examples are documented in **[`API_DOCUMENTATION.md`](./API_DOCUMENTATION.md)**.

---

## 🗺️ Roadmap

- [ ] 📸 In-app campus tour & onboarding walkthrough
- [ ] 🔔 Class-schedule aware "next lecture" navigation
- [ ] 👥 Share live location with friends on campus
- [ ] 🌐 Amharic / Afaan Oromo localization
- [ ] 🧾 Indoor wayfinding for multi-floor buildings
- [ ] ⌚ Wear OS companion for glanceable directions

---

## 🤝 Contributing

Contributions are what make the campus better for everyone. To contribute:

1. **Fork** the repository
2. Create a feature branch — `git checkout -b feature/amazing-feature`
3. **Commit** your changes — `git commit -m "feat: add amazing feature"`
4. **Push** to the branch — `git push origin feature/amazing-feature`
5. Open a **Pull Request** 🎉

Please keep the offline-first principle intact: any new campus data should also land in `assets/campus.json`.

---

## 📜 License

This project is open-source under the **MIT License** — free to use, modify, and distribute with attribution.

---

<div align="center">

**Built with ❤️ for the ASTU community**

*Adama Science and Technology University · Adama, Ethiopia*

[Issues](https://github.com/abukiw86-oss/AstuMap-mobile/issues) · [API Docs](./API_DOCUMENTATION.md)

</div>
