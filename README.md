# GastroVote

Android app to rate the tapas of the *"Ruta de la tapa"*: browse the route bar by bar, open each bar's detail, write and return a review, and open other apps (phone, browser, maps, share). It also offers a top-bar menu, sends notifications and remembers your name, progress and favourites even after the app is closed.

## 📦 Technologies

* Kotlin
* Jetpack Compose (Material 3)
* Gradle (Kotlin DSL)
* JUnit 4

## 🖥 Screens

| Activity | Content |
|---|---|
| `MainActivity` (Home) | Banner, greeting with the user's name, route progress, connection status and a **View the route** button. |
| `RutaActivity` (Route) | The 8 bars of the catalogue, each with its name, its tapa and a ✓ mark if already reviewed. |
| `BarActivity` (Bar detail) | Tapa, description, price, rating and ♥; address and phone; your last review; **Write a review** and the four implicit-intent buttons. |
| `ReviewActivity` (Review) | The "Your review" form with its price calculation; publishing returns the review to the detail. |
| `SettingsActivity` (Settings) | The user's name and a Switch to enable/disable notifications. |

## 🦄 Features

* **Navigation and data passing**: explicit intents with extras, review returned with `ActivityResultLauncher` + `setResult()`, discard confirmation on back.
* **Implicit intents**: call (`ACTION_DIAL`), web (`ACTION_VIEW`), map (`ACTION_VIEW` with `geo:`), share (`ACTION_SEND`), each guarded with `resolveActivity()` and `<queries>`.
* **Top bar and menu** on every screen; home menu with Settings, About and Share.
* **State and preferences**: form survives rotation; `SharedPreferences` store name, notifications, reviewed bars and favourites.
* **Notifications**: own channel, `POST_NOTIFICATIONS` runtime permission (Android 13+), review-progress and route-completed notifications.
* **Connectivity**: `ConnectivityManager` detects Wi-Fi / mobile data / no connection and disables the Web button offline.

## 🚦 Running the Project

1. Clone the repository.

2. Open the project in **Android Studio** (it uses the Gradle wrapper).

3. Build:

   ```bash
   ./gradlew assembleDebug
   ```

4. Run on an emulator or device (Android 7.0 / API 24 or higher).

## 🍿 Screenshots

| Home | Route | Bar detail | Review |
|---|---|---|---|
| ![Home](docs/screens/home.png) | ![Route](docs/screens/ruta.png) | ![Bar detail](docs/screens/bar.png) | ![Review](docs/screens/review.png) |
