# GastroVote — Entrega 3 (UT4): los datos se quedan

* **Unidad:** UT4. Persistencia
* **Criterios evaluados:** RA2.f, RA2.g, RA2.i
* **Autor:** Francisco Javier Pérez Pastor
* **Etiqueta de entrega:** `entrega3`
* **Release:** Entrega 3 – UT4

## 1. Arquitectura y acceso a datos

```text
Composable ──▶ ViewModel ──▶ Repositorio ──▶ DAO ──▶ Room (SQLite)
     ▲                │
     └── StateFlow ───┘
```

* **Base de datos:** `GastroDatabase`, Singleton mediante `getInstance()`, sin `allowMainThreadQueries()`.
* **Entidades:** `Bar`, `Review` y `Achievement`.
* **Relación:** `BarWithReviews` con `@Embedded` para el bar y `@Relation(parentColumn = "id", entityColumn = "barId")` para sus reseñas. Se consulta con `@Transaction`.
* **DAO:** funciones `suspend` para operaciones puntuales y `Flow` para las consultas que se muestran en pantalla.
* **Repositorios:** `BarRepository`, `ReviewRepository` y `AchievementRepository`; son la única capa que conoce los DAO.
* **ViewModel:** `HomeViewModel`, `RutaViewModel`, `BarViewModel`, `ReviewViewModel`, `MyReviewViewModel`, `FavouriteViewModel` y `AchievementViewModel` convierten los `Flow` en `StateFlow` con `stateIn()` o `collect {}` y lanzan las escrituras con `viewModelScope`.
* **Trabajo en segundo plano:** las operaciones de Room se ejecutan fuera del hilo principal mediante coroutines y los ejecutores de Room; el repositorio expone funciones `suspend` y `Flow`.

## 2. Base de datos

Base de datos: `gastroDatabase` · Versión actual: `5` · Clase: `GastroDatabase`

### 2.1. Tabla `Bar`

| Campo | Tipo | Restricciones / notas |
|---|---|---|
| `id` | `INTEGER` | Clave primaria, autogenerada |
| `name` | `TEXT` | Nombre del bar |
| `phone` | `TEXT` | Teléfono |
| `address` | `TEXT` | Dirección |
| `web` | `TEXT` | Página web |
| `favourite` | `INTEGER` | Booleano: 1 si es favorito, 0 si no |
| `tapaId` | `INTEGER` | Id de la tapa (`Tapa` embebida con `@Embedded`) |
| `tapaName` | `TEXT` | Nombre de la tapa |
| `description` | `TEXT` | Descripción de la tapa |
| `price` | `REAL` | Precio de la tapa |
| `size` | `TEXT` | Tamaño por defecto (`TapaSize`) |

### 2.2. Tabla `Review`

| Campo | Tipo | Restricciones / notas |
|---|---|---|
| `id` | `INTEGER` | Clave primaria, autogenerada |
| `barId` | `INTEGER` | Clave ajena → `Bar.id` |
| `date` | `INTEGER` | Fecha en milisegundos (`System.currentTimeMillis()`) |
| `size` | `TEXT` | Tamaño de la ración (`TapaSize`) |
| `finalPrice` | `REAL` | Precio final calculado |
| `rating` | `INTEGER` | Puntuación de 1 a 5 |
| `qualityPrice` | `REAL` | Valoración calidad-precio |
| `vegetarian` | `INTEGER` | Etiqueta vegetariana (booleano) |
| `glutenFree` | `INTEGER` | Etiqueta sin gluten (booleano) |
| `spicy` | `INTEGER` | Etiqueta picante (booleano) |
| `comment` | `TEXT` | Comentario de la reseña |
| `liked` | `INTEGER` | Me gusta (booleano) |

### 2.3. Tabla `Achievement`

| Campo | Tipo | Restricciones / notas |
|---|---|---|
| `id` | `INTEGER` | Clave primaria |
| `name` | `TEXT` | Nombre del logro |
| `description` | `TEXT` | Descripción |
| `unlocked` | `INTEGER` | Booleano: conseguido o pendiente |
| `date` | `INTEGER` | Fecha de desbloqueo en milisegundos; 0 si está pendiente |

### 2.4. Relación entre `Bar` y `Review`

Un bar puede tener muchas reseñas y cada reseña pertenece a un solo bar:

```text
Bar (1) ──────── (N) Review
       id  ◀──  barId
```

La consulta conjunta se modela con la clase que no es tabla `BarWithReviews`:

```kotlin
data class BarWithReviews(
    @Embedded val bar: Bar,
    @Relation(parentColumn = "id", entityColumn = "barId")
    val reviews: List<Review>
)
```

El DAO la consulta con `@Transaction` en `getBarById(id)` y `getBarsWithReviews()`.

### 2.5. Operaciones del DAO

| Operación | Método |
|---|---|
| Consultar todos los bares | `BarDao.getBars()` |
| Consultar favoritos | `BarDao.getFavouriteBars()` |
| Consultar un bar con sus reseñas | `BarDao.getBarById(id)` |
| Marcar / desmarcar favorito | `BarDao.updateFavourite(id, isFavourite)` |
| Insertar, modificar y borrar reseñas | `ReviewDao.insertReview`, `updateReview`, `deleteReview` |
| Consultar todas las reseñas (más reciente primero) | `ReviewDao.getReviews()` |
| Consultar reseñas de un bar | `ReviewDao.getReviewsByBar(barId)` |
| Obtener puntuación media | `ReviewDao.getAverageRating(barId)` con `AVG(rating)`; devuelve `Double?` y `null` se muestra como «Sin valorar» |
| Contar bares distintos reseñados | `ReviewDao.countReviewedBars()` con `COUNT(DISTINCT barId)` |
| Contar favoritos | `BarDao.countFavouriteBars()` |
| Insertar bares | `BarDao.insertBars(bars)` |
| Gestionar logros | `AchievementDao.insertAchievement`, `getAchievements`, `countAchievements`, `unlockAchievement` |

### 2.6. Carga inicial

La primera vez que se abre la app, si la tabla `Bar` está vacía, `BarRepository.loadBars()` lee los 8 bares de `app/src/main/assets/bars.json` y los inserta en Room dentro de una transacción. `AchievementRepository.loadAchievements()` inserta los 4 logros con `unlocked = false`.

La lectura del JSON y la inserción se hacen a través de funciones `suspend` del repositorio y de `withTransaction`, fuera del hilo principal. Las `SharedPreferences` quedan limitadas a los ajustes: nombre del usuario y notificaciones.

## 3. Pantallas

| Pantalla | Qué hace |
|---|---|
| **Inicio** (`MainActivity`) | Muestra saludo, progreso de la ruta leído de Room con `COUNT(DISTINCT barId)`, estado de conexión y botón «Ver la ruta». El menú añade Mis reseñas, Favoritos y Mis logros. |
| **Ruta** (`RutaActivity`) | Lista los bares con `LazyColumn`. Cada tarjeta muestra nombre, tapa, precio, puntuación media representada con estrellas (vacías si no tiene reseñas), ✓ si está reseñado y ♥ si es favorito. Al pulsar se abre la ficha pasando el id del bar. |
| **Ficha del bar** (`BarActivity`) | Carga el bar con `BarWithReviews`, muestra la puntuación media con `AVG`, la lista de reseñas del bar y permite guardar el ♥ en la base de datos. Mantiene los botones de teléfono, web, mapas y compartir. |
| **Nueva reseña** (`ReviewActivity`) | Inserta la reseña en Room. Si recibe `REVIEW_ID`, carga y edita la reseña existente. |
| **Mis reseñas** (`MyReviewActivity`) | Muestra todas las reseñas de la más reciente a la más antigua en un `LazyColumn`, con desplegable para filtrar por bar y menú en cada tarjeta para editar o borrar. El borrado pide confirmación con un diálogo. |
| **Favoritos** (`FavouriteActivity`) | Muestra solo los bares con `favourite = 1`, reutilizando la tarjeta de la ruta. |
| **Mis logros** (`AchievementActivity`) | Cuadrícula de 2 columnas con `LazyVerticalGrid`: conseguidos con su fecha y pendientes en gris. |
| **Ajustes** (`SettingsActivity`) | Nombre del usuario, interruptor de notificaciones y botón «Probar recordatorio». |

## 4. Logros

Al publicar o borrar una reseña y al marcar un favorito, `AchievementRepository.checkAchievements()` consulta los recuentos de la base de datos y desbloquea los logros que correspondan. Si se desbloquea alguno, se guarda la fecha y se anuncia con un diálogo.

| Logro | Condición |
|---|---|
| Primer bocado | 1 reseña publicada |
| Crítico gastronómico | Reseñas en 3 bares distintos |
| Corazón tapero | 3 bares favoritos |
| Ruta completada | Reseñas en los 8 bares |

Los 4 logros se insertan en la carga inicial con `unlocked = false`.

## 5. Recordatorio diario con WorkManager

* `WorkerReminder` extiende `CoroutineWorker`; su `doWork()` llama al repositorio y al DAO.
* Se programa al abrir la app con `enqueueUniquePeriodicWork()` cada día y política `ExistingPeriodicWorkPolicy.KEEP`.
* Lleva la restricción `setRequiresBatteryNotLow(true)`.
* Al ejecutarse comprueba si las notificaciones están activas, calcula cuántos bares faltan con `COUNT(DISTINCT barId)` y, si quedan bares, muestra la notificación «Te quedan N bares de la ruta. ¡Ánimo!» en el canal `gastrovote_reviews`.
* En Ajustes, el botón **Probar recordatorio** lanza el mismo worker una sola vez con un `OneTimeWorkRequest`.

## 6. Capturas de pantalla

### Ruta actualizada

<img src="docs/screens/ruta.png" width="280" alt="Ruta">

### Ficha del bar con relación y media

<img src="docs/screens/bar.png" width="280" alt="Ficha del bar">

### Nueva / editar reseña

<img src="docs/screens/review.png" width="280" alt="Reseña">

### Mis reseñas

<img src="docs/screens/my_reviews.png" width="280" alt="Mis reseñas">

### Diálogo de confirmación al borrar

<img src="docs/screens/delete_review_dialog.png" width="280" alt="Confirmación de borrado">

### Favoritos

<img src="docs/screens/favourites.png" width="280" alt="Favoritos">

### Mis logros

<img src="docs/screens/achievements.png" width="280" alt="Mis logros">

### Ajustes y probar recordatorio

<img src="docs/screens/settings.png" width="280" alt="Ajustes">

### Notificación del recordatorio

<img src="docs/screens/reminder_notification.png" width="280" alt="Notificación diaria">

## 7. Tabla de pruebas

Pruebas realizadas sobre la compilación `debug` de la app.

| # | Situación / caso de prueba | Evidencia |
|---|---|---|
| 1 | Primera ejecución con la app recién instalada: se cargan los 8 bares y los 4 logros. | <img src="docs/tests/e3_t1_inicio.png" width="160" alt="Inicio con Ruta: 0 de 8 bares"><br>Inicio con «Ruta: 0 de 8 bares».<br><br><img src="docs/tests/e3_t1_ruta.png" width="160" alt="Ruta con los 8 bares"><br>Ruta con los 8 bares cargados desde Room, todos con las 5 estrellas vacías.<br><br><img src="docs/tests/e3_t1_logros.png" width="160" alt="Mis logros con los 4 logros pendientes"><br>Mis logros con los 4 logros pendientes en gris. |
| 2 | Publicar, editar y borrar reseñas y comprobar que se actualizan la puntuación media, el progreso y la lista de Mis reseñas. | <img src="docs/tests/e3_t2_publicar.png" width="160" alt="Reseña publicada"><br>Reseña publicada: aviso «Llevas 1 de 8 bares» y ficha con la media actualizada a 5,0.<br><br><img src="docs/tests/e3_t2_editar.png" width="160" alt="Reseña en edición"><br>Reseña editada en el formulario (Ración, 4★, 10,50 €).<br><br><img src="docs/tests/e3_t2_borrar.png" width="160" alt="Confirmación de borrado"><br>Diálogo de confirmación antes de borrar.<br><br><img src="docs/tests/e3_t2_mis_resenas.png" width="160" alt="Mis reseñas actualizadas"><br>Mis reseñas actualizadas tras borrar la reseña temporal (quedan 3). |
| 3 | Filtrar Mis reseñas por bar y volver a «Todos los bares». | <img src="docs/tests/e3_t3_filtro_bar.png" width="160" alt="Desplegable de filtro abierto"><br>Desplegable abierto con La Taberna del Puerto seleccionado.<br><br><img src="docs/tests/e3_t3_todos.png" width="160" alt="Lista sin filtro"><br>Lista de nuevo sin filtro, con «Todos los bares». |
| 4 | Cerrar la app por completo y volver a abrirla: se conservan reseñas, favoritos y logros. | <img src="docs/tests/e3_t4_reapertura.png" width="160" alt="Ruta tras reabrir la app"><br>Ruta tras reabrir la app: se conservan las 3 reseñas, los 3 favoritos y sus estrellas de puntuación.<br><br><img src="docs/tests/e3_t4_logros.png" width="160" alt="Mis logros tras reabrir"><br>Mis logros conservados tras reabrir. |
| 5 | Desbloquear cada uno de los logros. | <img src="docs/tests/e3_t5_primer_bocado.png" width="160" alt="Logro Primer bocado"><br>Diálogo del logro «Primer bocado».<br><br><img src="docs/tests/e3_t5_critico.png" width="160" alt="Logro Crítico gastronómico"><br>Diálogo de «Crítico gastronómico».<br><br><img src="docs/tests/e3_t5_corazon.png" width="160" alt="Logro Corazón tapero"><br>Diálogo de «Corazón tapero».<br><br><img src="docs/tests/e3_t5_ruta.png" width="160" alt="Logro Ruta completada"><br>Diálogo de «Ruta completada».<br><br><img src="docs/tests/e3_t5_logros.png" width="160" alt="Mis logros con los 4 logros conseguidos"><br>Mis logros con los 4 conseguidos y su fecha. |
| 6 | Abrir el Database Inspector (View → Tool Windows → App Inspection) y revisar el contenido de las tablas. | <img src="docs/tests/e3_t6_database_inspector.png" width="320" alt="Database Inspector con las tablas Bar, Review y Achievement"><br>Database Inspector con las tablas `Bar`, `Review` y `Achievement` y sus datos. |
| 7 | Lanzar el recordatorio con el botón de prueba, con las notificaciones activadas y desactivadas. | <img src="docs/tests/e3_t7_probar.png" width="160" alt="Ajustes con notificaciones activadas"><br>Ajustes con «Probar recordatorio» y notificaciones activadas.<br><br><img src="docs/tests/e3_t7_notificacion.png" width="160" alt="Notificación del recordatorio"><br>Notificación «Te quedan 5 bares de la ruta. ¡Ánimo!».<br><br><img src="docs/tests/e3_t7_desactivadas.png" width="160" alt="Ajustes con notificaciones desactivadas"><br>Misma acción con notificaciones desactivadas y sin notificación. |
