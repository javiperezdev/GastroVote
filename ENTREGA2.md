# GastroVote — Entrega 2 (UT3): varias pantallas y comunicación con otras apps

Unidad: UT3 
Autor: Francisco Javier Pérez Pastor


## 2. Las pantallas

| Actividad | Contenido |
|---|---|
| ★ `MainActivity` (Inicio) | El banner, un saludo con el nombre del usuario («¡Hola, Lucía!»), el progreso de la ruta, el estado de la conexión y un botón «Ver la ruta». |
| ★ `RutaActivity` | Los 8 bares del catálogo, cada uno con su nombre, su tapa y una marca ✓ si ya lo has reseñado. Al pulsar un bar se abre su ficha. |
| ★ `BarActivity` (Ficha del bar) | La ficha del bar de la E1 (tapa, descripción, precio, puntuación y ♥), la dirección y el teléfono, tu última reseña de ese bar si la tienes, el botón «Escribir reseña» y los cuatro botones de intents implícitos. |
| ★ `ReviewActivity` (Reseña) | El bloque «Tu reseña» de la E1, con su cálculo de precio. Ya no lleva el selector de bares, porque el bar llega como extra desde la ficha. Al publicar, devuelve la reseña a la ficha. |
| `SettingsActivity` (Ajustes) | El nombre del usuario y un Switch para activar o desactivar las notificaciones. |
| Acerca de | Un diálogo con el nombre de la app, la versión y el autor. |

## 3. Comportamiento

### Navegación y paso de datos

* Al pulsar un bar en la ruta se abre su ficha con un intent explícito, pasando como extra la posición del bar en el catálogo.
* «Escribir reseña» abre `ReviewActivity` con un `ActivityResultLauncher`, pasando el bar. Al publicar, la reseña vuelve a la ficha con `setResult()`, que la muestra en «Tu reseña».
* Si el usuario pulsa atrás en `ReviewActivity` con el formulario a medio rellenar, un diálogo pregunta «¿Descartar la reseña?».

### Intents implícitos (ficha del bar)

| Botón | Acción |
|---|---|
| Llamar | `ACTION_DIAL` con el teléfono del bar. |
| Web | `ACTION_VIEW` con la web del catálogo. Se desactiva si no hay conexión. |
| Cómo llegar | `ACTION_VIEW` con una URI `geo:0,0?q=` seguida de la dirección del bar. |
| Compartir | `ACTION_SEND` con un selector y el texto «Estoy probando la [tapa] de [bar] en la ruta de la tapa con GastroVote». |

Antes de lanzar cada intent se comprueba con `resolveActivity()` que hay una app que lo atienda, y el
manifiesto declara los `<queries>` de teléfono, navegador, mapas y compartir.

### Menú y barra superior

* Todas las pantallas tienen barra superior con su título.
* En el inicio, el menú de opciones incluye «Ajustes», «Acerca de» y «Compartir GastroVote».

### Estado y preferencias

* El formulario de reseña no se pierde al girar la pantalla (`rememberSaveable`).
* Con `SharedPreferences` se guardan:
  * el nombre del usuario y la opción de notificaciones;
  * los bares reseñados, de modo que el progreso de la ruta se mantiene al cerrar y volver a abrir la app;
  * los favoritos.

### Notificaciones

* Al publicar una reseña, si las notificaciones están activadas en Ajustes, aparece una notificación «¡Reseña publicada! Llevas N de 8 bares».
* Al completar los 8 bares, otra notificación: «¡Ruta completada!».
* Se crea un canal propio y se pide el permiso `POST_NOTIFICATIONS` en tiempo de ejecución en Android 13 o superior.

### Conexión

* Al abrir el inicio y la ficha del bar se comprueba con `ConnectivityManager` si hay conexión y de qué tipo (Wi-Fi o datos móviles), y se muestra. Por ejemplo, «Sin conexión: la web del bar no estará disponible».

## 4. Equivalencias Java / Compose

| Necesidad | Java (vistas XML) | Kotlin + Compose |
|---|---|---|
| Cada pantalla | `AppCompatActivity` + layout XML | `ComponentActivity` + `setContent { }` |
| Barra superior y menú | `Toolbar` + `onCreateOptionsMenu()` | `TopAppBar` + `DropdownMenu` |
| Filas de la ruta generadas por código | `LayoutInflater` + `addView()` en un `LinearLayout` dentro de un `ScrollView` | `Column` + `forEach` con `verticalScroll` |
| Estado al girar | `onSaveInstanceState()` | `rememberSaveable` |
| Atrás con confirmación | `OnBackPressedDispatcher` | `BackHandler` |
| Pedir el permiso de notificaciones | `registerForActivityResult(new ActivityResultContracts.RequestPermission(), …)` | `rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { }` |
| Datos nuevos del catálogo (teléfono, dirección, web) | Nuevos `string-array` | Nuevos `string-array` |

## 5. Diagrama de navegación

```
Inicio ──▶ Ruta ──▶ Ficha del bar ──▶ Nueva reseña
  │                    │ (devuelve la reseña a la ficha)
  │                    └─▶ teléfono · navegador · mapas · compartir
  └─ menú ⋮ ─▶ Ajustes · Acerca de
```

## 6. Capturas de pantalla

Capturadas en un emulador Pixel 5 (vertical), API 30.

| Inicio | Ruta | Ficha del bar | Reseña | Ajustes | Acerca de |
|---|---|---|---|---|---|
| ![Inicio](docs/screens/home.png) | ![Ruta](docs/screens/ruta.png) | ![Ficha del bar](docs/screens/bar.png) | ![Reseña](docs/screens/review.png) | ![Ajustes](docs/screens/settings.png) | ![Acerca de](docs/screens/about.png) |

## 7. Tabla de pruebas

Pruebas realizadas sobre la compilación `debug` de la app, en un emulador Pixel 5 (API 30).
Interacción y verificación automatizadas con `adb` (`input`, `uiautomator dump`, `screencap`).

| # | Situación / caso límite | Resultado | Captura |
|---|---|---|---|
| 1 | Recorrido completo, desde el inicio hasta la reseña publicada y su vuelta a la ficha | ✅ OK | [Inicio](docs/tests/t1_1_home.png) · [Ruta](docs/tests/t1_2_ruta.png) · [Ficha](docs/tests/t1_3_ficha.png) · [Reseña vacía](docs/tests/t1_4_resena_vacia.png) · [Reseña rellena](docs/tests/t1_5_resena_rellena.png) · [Ficha con reseña](docs/tests/t1_6_ficha_con_resena.png) |
| 2 | Giro de pantalla con el formulario a medio rellenar | ✅ OK | [Vertical](docs/tests/t2_1_portrait.png) · [Horizontal](docs/tests/t2_2_landscape.png) |
| 3 | Cerrar la app por completo, volver a abrirla | ✅ OK | [Reapertura](docs/tests/t3_reopen.png) |
| 4 | Cada intent implícito | ✅ OK | [Llamar](docs/tests/t4_llamar.png) · [Web](docs/tests/t4_web.png) · [Cómo llegar](docs/tests/t4_ubicacion.png) · [Compartir](docs/tests/t4_compartir.png) |
| 5 | Modo avión | ✅ OK | [Modo avión](docs/tests/t5_modo_avion.png) |
| 6 | Notificaciones activadas y desactivadas | ✅ OK | [Notificación](docs/tests/t6_notificacion.png) |

> Las capturas de la prueba 1 se tomaron antes de condicionar el texto de conexión de la ficha
> (apartado 7.5): en ellas aparece «Sin conexión» aunque el emulador tenía Wi-Fi. El resto de
> capturas corresponde a la compilación final.

### 7.1 Recorrido completo (prueba 1)

Desde el inicio se pulsa «Ver la ruta», se abre un bar, se escribe la reseña (4 estrellas,
«Media ración» y un comentario) y al publicar se vuelve a la ficha, que muestra la reseña en
«Tu reseña»: `Tamaño: Media ración`, `Puntuación: 4 (¡Muy buena!)` y `Precio final: 7,00 €`
(3,50 € × 2, sin descuento).

### 7.2 Giro de pantalla (prueba 2)

Con el formulario a medio rellenar (4 estrellas y el comentario «Prueba girar pantalla») se rota
a horizontal y de vuelta a vertical: se conservan la puntuación y el comentario (`rememberSaveable`).

### 7.3 Cerrar y volver a abrir (prueba 3)

Tras forzar el cierre de la app y reabrirla, se conservan el nombre («¡Hola, Lucía!»), el progreso
(«Ruta: 3 de 8 bares») y los favoritos (`SharedPreferences`).

### 7.4 Intents implícitos (prueba 4)

| Botón | Resultado |
|---|---|
| Llamar | ✅ Abre el marcador con el teléfono del bar (`com.android.dialer`). |
| Web | ✅ Abre el navegador con `https://puertademurciarestaurante.es/`. |
| Compartir | ✅ Abre el selector con el texto «Estoy probando la tapa … con GastroVote». |
| Cómo llegar | ✅ No abre nada (el emulador AOSP no trae Maps): `resolveActivity()` evita el cierre con `ActivityNotFoundException`. |

### 7.5 Modo avión (prueba 5)

Con el modo avión activado, la ficha muestra el aviso «Sin conexión: la web del bar no estará
disponible» y el botón **Web** queda desactivado (no abre el navegador al pulsarlo).

> El texto de conexión ahora es condicional: muestra «Conectado a wifi», «Conectado a datos
> móviles» o «Sin conexión: la web del bar no estará disponible» según `ConnectivityManager`.

### 7.6 Notificaciones (prueba 6)

Al publicar la reseña de un bar nuevo, con las notificaciones activadas en Ajustes, aparece la
notificación «¡Reseña publicada! Llevas 4 de 8 bares» en el canal propio `gastrovote_reviews`.
Con las notificaciones desactivadas en Ajustes no aparece. El permiso `POST_NOTIFICATIONS` se
solicita en tiempo de ejecución en Android 13 o superior (en el emulador API 30 usado no aplica).
