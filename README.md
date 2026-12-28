# GastroVote

Android app to explore and rate the tapas of the Murcia *Ruta de la tapa*: browse the 8 bars on the route, open each bar's detail, publish and edit reviews, check average ratings, save favourites, unlock achievements and receive a daily reminder to finish the route. All the data is stored in a local Room database, so reviews, favourites, progress and achievements survive after closing the app.

- ignore [ENTREGA3.md](ENTREGA3.md) (just for academic purposes).

## 📦 Technologies

* Kotlin
* Jetpack Compose (Material 3)
* Room + KSP
* Kotlin Coroutines + Flow / StateFlow
* Lifecycle ViewModel
* WorkManager
* Gradle (Kotlin DSL)
* JUnit 4

## 🦄 Features

Here's what you can do with GastroVote:

* **Browse the route**: the 8 bars are shown in a `LazyColumn` with name, tapa, price, average rating shown as stars (empty stars when unrated), ✓ if reviewed and ♥ if favourite.

* **Open a bar**: each card opens its detail screen with the tapa, description, price, average rating, favourite button, address, phone and all the reviews for that bar.

* **Write and edit reviews**: fill in size, rating, quality-price, tags and comment, and see the final price calculated live. The same screen creates a new review or edits an existing one when it receives its id.

* **Manage your reviews**: see all your reviews from newest to oldest in a `LazyColumn`, filter them by bar with an `ExposedDropdownMenuBox`, and edit or delete them from each card's menu. Deleting asks for confirmation.

* **Save favourites**: mark bars with ♥ from the bar detail and check them later on the Favourites screen, which reuses the route card.

* **Unlock achievements**: four achievements are checked after publishing/deleting reviews and marking favourites, and displayed in a 2-column `LazyVerticalGrid` with their unlock date.

* **Get a daily reminder**: WorkManager schedules a daily periodic job with `KEEP` policy and `setRequiresBatteryNotLow(true)` that notifies how many bars are left. A button in Settings runs it once for testing.

* **Configure your profile**: set your username and enable/disable notifications in Settings. SharedPreferences is used only for these two settings.

Under the hood:

* **Room persistence**: `Bar`, `Review` and `Achievement` tables, a Singleton `GastroDatabase`, and the `BarWithReviews` relation with `@Embedded`, `@Relation` and `@Transaction`. No `allowMainThreadQueries()`.

* **Layered architecture**: Compose screens observe `StateFlow` from their `ViewModel`; ViewModels call repositories; repositories are the only layer that knows the DAOs. Suspend functions handle writes and `Flow` handles reactive queries.

* **Queries**: average rating with `AVG`, reviewed bars count with `COUNT(DISTINCT barId)`, and an initial load of 8 bars from `assets/bars.json` plus 4 pending achievements when the database is empty.

* **Navigation and intents**: explicit intents with extras and `ActivityResultLauncher`, plus implicit intents for call, web, maps and share, each guarded with `resolveActivity()` and `<queries>`.

* **Connectivity and notifications**: `ConnectivityManager` shows Wi-Fi/mobile/no connection and disables the Web button offline. Notifications use the `gastrovote_reviews` channel and request `POST_NOTIFICATIONS` on Android 13+.

## 🚦 Running the Project

1. Clone the repository.

2. Open the project in **Android Studio** (it uses the Gradle wrapper).

3. Build the debug app:

   ```bash
   ./gradlew assembleDebug
   ```

4. Run on an emulator or device with Android 7.0 / API 24 or higher.

5. Run the unit tests:

   ```bash
   ./gradlew testDebugUnitTest
   ```

## 🍿 Screenshots

### Home

<img src="docs/screens/home.png" width="280" alt="Home">

### Route

<img src="docs/screens/ruta.png" width="280" alt="Route">

### Bar detail

<img src="docs/screens/bar.png" width="280" alt="Bar detail">

### New / edit review

<img src="docs/screens/review.png" width="280" alt="Review">

### My reviews

<img src="docs/screens/my_reviews.png" width="280" alt="My reviews">

### Favourites

<img src="docs/screens/favourites.png" width="280" alt="Favourites">

### Achievements

<img src="docs/screens/achievements.png" width="280" alt="Achievements">

### Settings

<img src="docs/screens/settings.png" width="280" alt="Settings">

### About

<img src="docs/screens/about.png" width="280" alt="About">
