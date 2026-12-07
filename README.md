<p align="center">
  <img src="docs/play/icono-512.png" width="120" alt="Logo de ReportaCiudad">
</p>

<h1 align="center">ReportaCiudad</h1>

<p align="center">
  <strong>Santa Cruz, mirada por todos.</strong><br>
  App Android para que los vecinos de Santa Cruz de la Sierra reporten los problemas de su ciudad<br>
  —baches, basura, alumbrado, fugas de agua, incendios— con foto y ubicación, en menos de un minuto.
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Android-7.0%2B-3DDC84?logo=android&logoColor=white" alt="Android 7.0+">
  <img src="https://img.shields.io/badge/Kotlin-2.2-7F52FF?logo=kotlin&logoColor=white" alt="Kotlin 2.2">
  <img src="https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4?logo=jetpackcompose&logoColor=white" alt="Jetpack Compose">
  <img src="https://img.shields.io/badge/CameraX-1.6-138A48" alt="CameraX 1.6">
  <img src="https://img.shields.io/badge/mapas-OpenStreetMap-7EBC6F?logo=openstreetmap&logoColor=white" alt="OpenStreetMap">
  <img src="https://img.shields.io/badge/Room-2.8-138A48" alt="Room 2.8">
  <img src="https://img.shields.io/badge/etapa%203-usuarios%20y%20admin-B8801F" alt="Etapa 3: usuarios y administrador">
</p>

<p align="center">
  <a href="#-capturas">Capturas</a> ·
  <a href="#-funcionalidades">Funcionalidades</a> ·
  <a href="#-cómo-funciona">Cómo funciona</a> ·
  <a href="#-cómo-ejecutarla">Cómo ejecutarla</a> ·
  <a href="#-hoja-de-ruta">Hoja de ruta</a>
</p>

---

## 📸 Capturas

<table>
  <tr>
    <td align="center"><img src="docs/capturas/01-bienvenida.png" width="200" alt="Pantalla de bienvenida"><br><sub><b>Bienvenida</b></sub></td>
    <td align="center"><img src="docs/capturas/02-login.png" width="200" alt="Inicio de sesión"><br><sub><b>Login</b></sub></td>
    <td align="center"><img src="docs/capturas/03-mis-reportes.png" width="200" alt="Lista de mis reportes"><br><sub><b>Mis reportes</b></sub></td>
    <td align="center"><img src="docs/capturas/06-detalle.png" width="200" alt="Detalle de un reporte resuelto, con fotos de antes y después"><br><sub><b>Detalle del reporte</b></sub></td>
  </tr>
</table>

### Filtros

<table>
  <tr>
    <td align="center"><img src="docs/capturas/04-filtro.png" width="200" alt="Hoja para filtrar por estado y tipo"><br><sub><b>Filtrar por estado y tipo</b></sub></td>
    <td align="center"><img src="docs/capturas/05-mis-reportes-filtrados.png" width="200" alt="Mis reportes con filtros activos"><br><sub><b>Filtros activos</b></sub></td>
    <td align="center"><img src="docs/capturas/13-admin-filtro.png" width="200" alt="Hoja para filtrar por tipo en el panel del administrador"><br><sub><b>Filtro del administrador</b></sub></td>
    <td align="center"><img src="docs/capturas/14-admin-filtrado.png" width="200" alt="Bandeja de cerrados filtrada por tipo"><br><sub><b>Bandeja filtrada</b></sub></td>
  </tr>
</table>

### Reportar un problema, en 5 pasos

<table>
  <tr>
    <td align="center"><img src="docs/capturas/07-reportar-tipo.png" width="160" alt="Paso 1: tipo de reporte"><br><sub><b>1 · ¿Qué está pasando?</b></sub></td>
    <td align="center"><img src="docs/capturas/08-reportar-problema.png" width="160" alt="Paso 2: tipo de problema"><br><sub><b>2 · Tipo de problema</b></sub></td>
    <td align="center"><img src="docs/capturas/09-reportar-fotografia.png" width="160" alt="Paso 3: fotografía"><br><sub><b>3 · Fotografía</b></sub></td>
    <td align="center"><img src="docs/capturas/10-reportar-localizacion.png" width="160" alt="Paso 4: localización"><br><sub><b>4 · Localización</b></sub></td>
    <td align="center"><img src="docs/capturas/11-reportar-resumen.png" width="160" alt="Paso 5: resumen"><br><sub><b>5 · Resumen</b></sub></td>
  </tr>
</table>

### Administrador

<table>
  <tr>
    <td align="center"><img src="docs/capturas/12-admin-panel.png" width="200" alt="Panel del administrador"><br><sub><b>Panel de reportes</b></sub></td>
    <td align="center"><img src="docs/capturas/15-admin-detalle.png" width="200" alt="Detalle del reporte para el administrador"><br><sub><b>Gestionar un reporte</b></sub></td>
    <td align="center"><img src="docs/capturas/16-admin-foto-arreglo.png" width="200" alt="Foto del arreglo"><br><sub><b>Foto del arreglo</b></sub></td>
  </tr>
</table>

---

## ✨ Funcionalidades

| | Pantalla | Qué hace |
|:---:|---|---|
| 🏛️ | **Bienvenida** | Presenta la app con su logo y el lema, y aclara que es una app independiente. |
| 🔑 | **Login** | Usuario y contraseña. Según el rol lleva a **Mis reportes** (vecino) o al **panel del administrador**. La sesión queda guardada. |
| 📋 | **Mis reportes** | Lista de reportes con categoría y antigüedad ("recién", "hace 3 h", "hace 17 días"), con un color por familia: 🟢 urbano, 🟠 ambiental, 🔴 emergencia. Carga de 10 en 10 al llegar al final. |
| 🔎 | **Filtros** | Hoja para filtrar por **tipo** (incendio, humo, bache, alumbrado, basura, fuga de agua) y, en Mis reportes, también por **estado**. Se pueden elegir varios; el botón dice cuántos reportes coinciden y los filtros activos quedan como chips que se quitan con un toque. |
| 🔍 | **Detalle** | Categoría, título, fecha y hora de envío, **estado** del reporte (con el motivo si se rechazó), foto (o **antes / después** si se resolvió) y un **minimapa** del lugar. Mientras está en *Recibido*, el vecino puede **cancelarlo**; si todavía no se envió, puede **eliminarlo**. |
| 🚨 | **Paso 1 · Tipo** | Elegir entre **emergencia en curso** o **reporte de rutina**. |
| 🗂️ | **Paso 2 · Categoría** | Emergencias: incendio o humo. Rutina: basura, bache, alumbrado o fuga de agua. |
| 📷 | **Paso 3 · Fotografía** | Cámara dentro de la app (CameraX): visor con guías, destello, *Repetir* o *Usar foto*. |
| 📍 | **Paso 4 · Localización** | Toma la ubicación **GPS** del teléfono y la muestra en un mapa de OpenStreetMap. |
| ✅ | **Paso 5 · Resumen** | Revisa categoría, foto y mapa antes de enviar; confirma con el modal **¡Reporte enviado!** |
| 🗃️ | **Panel del administrador** | Reportes de todos los vecinos en tres bandejas: **Pendientes**, **En curso** y **Cerrados**, con filtro por tipo y carga de 10 en 10. |
| 🛠️ | **Gestionar un reporte** | El administrador lo pasa a *En revisión* y a *Asignado*, o lo **rechaza** eligiendo un motivo. |
| 📸 | **Foto del arreglo** | Foto con la cámara o de la galería; al confirmarla, el reporte pasa a **Resuelto**. |

**Detalles que cuidamos**

- 🕐 **Hora de Bolivia automática**: cada reporte guarda el momento en que se creó y lo muestra en hora boliviana (`America/La_Paz`, UTC-4), aunque el teléfono esté en otra zona horaria.
- 🔐 **Permisos bien manejados**: la cámara y la ubicación se piden al llegar a su paso, con opción de reintentar o de ir a los ajustes si el usuario los bloqueó.
- 🧹 **Sin archivos huérfanos**: las fotos que no se usan (al repetir o al salir sin confirmar) se borran del teléfono.
- 📶 **Avisos útiles**: sin conexión, sin GPS o sin permiso, la pantalla lo explica en lugar de fallar.
- ♿ **Accesibilidad**: botones de al menos 48 dp, textos para lectores de pantalla y contraste revisado.
- ☀️ **Siempre en modo claro**, con la paleta propia de la marca (sin colores dinámicos del sistema).

---

## 🧭 Cómo funciona

### Navegación

```mermaid
flowchart LR
    A([Bienvenida]) -- sin sesión --> L[Login]
    A -- sesión de vecino --> B[Mis reportes]
    A -- sesión de admin --> AD[Panel admin]
    L -- vecino --> B
    L -- admin --> AD
    B -- Salir --> L
    AD -- Salir --> L
    B --> C[Detalle]
    AD --> AR[Gestionar reporte]
    AR -- Marcar resuelto --> AF[Foto del arreglo]
    B -- botón Reportar --> P1[1 · Tipo]
    P1 -- Emergencia --> P2E[2 · Incendio / Humo]
    P1 -- Rutina --> P2R[2 · Tipo de problema]
    P2E --> P3[3 · Fotografía]
    P2R --> P3
    P3 --> P4[4 · Localización]
    P4 --> P5[5 · Resumen]
    P5 -- Enviar --> M{{¡Reporte enviado!}}
    M -- Ver mis reportes --> B
```

Todas las rutas viven en un único `NavHost` (`navigation/ReportaCiudadNavHost.kt`), con **rutas de texto** (`navigation/Rutas.kt`, p. ej. `"detalle/{id}"`). Las pantallas no navegan solas: reciben datos y *callbacks* (`onVolver`, `onSeleccionar`, `onFotoSacada`…) y el `NavHost` decide a dónde ir.

### Arquitectura

```mermaid
flowchart TB
    UI["ui/screens<br/>(solo muestran y avisan)"] -- eventos --> VM["viewmodel<br/>(estado con StateFlow)"]
    VM -- estado --> UI
    NAV["navigation<br/>(NavHost + rutas)"] --- UI
    NAV --- VM
    VM --> REPO["repository<br/>ReporteRepository"]
    REPO --> LOCAL["data/local<br/>Room · fotos · GPS"]
    REPO --> REMOTE["data/remote<br/>Retrofit → MockAPI"]
```

| Capa | Paquete | Responsabilidad |
|---|---|---|
| Interfaz | `ui/screens` | Dibujar el estado que reciben y avisar lo que hace el usuario. No conocen ViewModels, repositorios ni navegación. |
| Navegación | `navigation` | Conecta cada pantalla con su ViewModel y decide a dónde ir. |
| Presentación | `viewmodel` | Estado de cada pantalla (`StateFlow`) y operaciones: elegir categoría, foto, ubicación, enviar. |
| Repositorio | `repository` | Único acceso a los datos. Decide qué va al teléfono y qué al servidor. |
| Datos locales | `data/local` | Room (`reportes`), fotos en `files/fotos/` y ubicación GPS. |
| Datos remotos | `data/remote` | API de MockAPI con Retrofit (`POST /reportes`). |

Las dependencias se arman una sola vez en `AppContainer` (inyección manual) y los ViewModels se crean con `AppViewModelProvider`.

### El borrador del reporte

Mientras el usuario avanza por los pasos, sus respuestas se juntan en un `ReporteFormulario` dentro de **`ReporteFormularioViewModel`**. Ese ViewModel pertenece al subgrafo de navegación del flujo: lo comparten los 5 pasos, sobrevive a la rotación y se descarta al salir del flujo. Si el usuario sale sin enviar, borra la foto.

```
Paso 2  →  vm.elegirProblema(BACHE)
Paso 3  →  vm.fotoSacada(".../files/fotos/reporte_1790....jpg")
Paso 4  →  vm.buscarUbicacion()  →  vm.confirmarUbicacion()
Paso 5  →  vm.enviar()  →  repository.enviar(borrador)
```

### Envío: primero el teléfono, después el servidor

```
1. Room        INSERT con estado PENDIENTE   → aparece en Mis reportes al instante
2. Cloudinary  POST /image/upload            → URL de la foto (se guarda en Room enseguida)
3. MockAPI     POST /reportes con fotoUrl    → devuelve el id del servidor
4. Room        estado ENVIADO (+ remoteId)   o   ERROR si falló la foto o el reporte
```

Room es la **fuente de verdad**: la UI siempre lee de la base local. Los reportes que no se pudieron enviar se marcan *"sin enviar"* en la lista y se reintentan al volver a abrir la app. Si la foto ya se había subido, el reintento no la vuelve a subir.

La cámara saca la foto a unos **1280×960** (no a la resolución completa del sensor), así pesa unos cientos de KB y se sube rápido con datos móviles.

**JSON del recurso `reportes`:**

```json
{
  "id": "1",
  "emergencia": null,
  "problema": "BACHE",
  "latitud": -17.7836,
  "longitud": -63.1812,
  "fechaHora": 1794500000000,
  "fotoUrl": "https://res.cloudinary.com/dsk6bswx6/image/upload/…/reporte_1794500000000.jpg",
  "estado": "EN_REVISION",
  "motivoRechazo": "",
  "fotoArregloUrl": ""
}
```

`fechaHora` va en milisegundos UTC. Un reporte sin `estado` cuenta como `RECIBIDO`.

### Estados del reporte

El administrador cambia `estado` desde su panel, con `PUT /reportes/{id}`. La app del vecino los trae con `GET /reportes/{id}` cada vez que se entra a **Mis reportes** o al **detalle**, y los guarda en Room. Sin conexión se ve el último estado conocido. Resuelto, rechazado y cancelado son finales: no se vuelven a consultar.

| `estado` | Barra | Qué ve el vecino |
|---|---|---|
| `RECIBIDO` | ▰▱▱▱ | Llegó al equipo de revisión, nadie lo revisó |
| `EN_REVISION` | ▰▰▱▱ | Lo están evaluando |
| `ASIGNADO` | ▰▰▰▱ | Lo tiene el equipo que lo va a arreglar |
| `RESUELTO` | ▰▰▰▰ | Arreglado; si hay `fotoArregloUrl`, fotos **antes / después** |
| `RECHAZADO` | ▰▰▰▰ (rojo) | No se va a atender; muestra `motivoRechazo` |
| `CANCELADO` | ▱▱▱▱ (gris) | El vecino lo retiró antes de que lo revisaran |

`motivoRechazo`: `DUPLICADO`, `NO_CORRESPONDE`, `NO_ENCONTRADO` u `OTRO`.

**Cancelar un reporte.** El vecino puede cancelarlo solo mientras está en `RECIBIDO`. La app vuelve a consultar el estado en el servidor justo antes de cancelar: si el administrador ya empezó a revisarlo, no lo cambia y avisa al vecino. El reporte no se borra del servidor, pasa a `CANCELADO` para que quede el historial. Si todavía no se había enviado, se borra del teléfono junto con su foto. Un reporte enviado no se puede editar: si hubo un error, se cancela y se reporta de nuevo.

### Inicio de sesión

La app busca al usuario en el recurso `usuarios` de MockAPI (`GET /usuarios?usuario=…`) y compara usuario y contraseña exactos. Si coinciden, guarda la sesión (sin la contraseña) con **DataStore**; la próxima vez que se abre la app entra directo a la pantalla de su rol.

**JSON del recurso `usuarios`:**

```json
{
  "id": "1",
  "usuario": "vecino1",
  "contrasena": "1234",
  "rol": "VECINO",
  "nombre": "Vecino de prueba"
}
```

`rol` es `VECINO` o `ADMIN`. ⚠️ Es un login **solo para la demo**: MockAPI es público y las contraseñas quedan en texto plano. No uses contraseñas reales.

### Filtros y paginación

MockAPI solo filtra un campo con un valor exacto, así que no puede responder "baches **o** basura en la bandeja de pendientes". Por eso los filtros y la paginación se hacen **en el teléfono**:

- `TipoReporte` une `TipoEmergencia` y `TipoProblema` en un solo tipo para filtrar.
- `FiltroReportes` guarda los tipos y estados elegidos y decide si un reporte coincide (`admite`).
- Los ViewModels (`ReportesViewModel`, `AdminPanelViewModel`) filtran la lista completa y muestran las primeras `páginas × 10`. `CargarMasAlFinal` pide la página siguiente cuando faltan 3 elementos para el final de la lista.
- Cambiar el filtro o la bandeja vuelve a la primera página y sube la lista al inicio.

---

## 🛠️ Tecnologías

| Área | Herramienta | Versión |
|---|---|---|
| Lenguaje | Kotlin | 2.2 |
| Interfaz | Jetpack Compose + Material 3 | BOM `2026.02.01` |
| Navegación | Navigation Compose (rutas de texto) | 2.8.0 |
| Base de datos | Room + KSP | 2.8.3 |
| Red | Retrofit + kotlinx.serialization + OkHttp | 3.0.0 |
| Estado | ViewModel + StateFlow (Lifecycle) | 2.11.0 |
| Servidor | [MockAPI](https://mockapi.io) (API REST de prueba) | — |
| Fotos | [Cloudinary](https://cloudinary.com) (subida sin firma) | — |
| Cámara | CameraX (`camera-camera2`, `camera-lifecycle`, `camera-view`) | 1.6.2 |
| Imágenes | Coil (+ `coil-network-okhttp` para URLs) | 3.4.0 |
| Mapas | osmdroid + tiles de OpenStreetMap | 6.1.20 |
| Ubicación | `LocationManager` de Android (sin Google Play Services) | — |
| Build | Gradle Kotlin DSL + catálogo de versiones, AGP | 9.3 |
| SDK | `minSdk 24` · `targetSdk 37` · `compileSdk 37` | — |

### Permisos

| Permiso | Para qué |
|---|---|
| `CAMERA` | Sacar la foto del problema (paso 3). |
| `ACCESS_FINE_LOCATION` / `ACCESS_COARSE_LOCATION` | Guardar dónde está el problema (paso 4). |
| `INTERNET` / `ACCESS_NETWORK_STATE` | Enviar los reportes, descargar el mapa y avisar cuando no hay conexión. |

---

## 🗂️ Estructura del proyecto

```
app/src/main/java/com/example/reportaciudad/
├── MainActivity.kt                    # Punto de entrada: tema y barras del sistema
├── ReportaCiudadApp.kt                # Application: crea el AppContainer
├── AppContainer.kt                    # Inyección de dependencias manual
├── data/
│   ├── model/                         # Reporte, EstadoReporte, ReporteFormulario, TipoProblema, TipoEmergencia, TipoReporte, FiltroReportes, Ubicacion, Sesion
│   ├── local/
│   │   ├── db/                        # Room: ReporteEntity, ReporteDao, ReportaCiudadDatabase
│   │   ├── ReporteMapper.kt           # ReporteEntity → Reporte
│   │   ├── AlmacenFotos.kt            # Fotos en files/fotos/
│   │   ├── SesionStore.kt             # Sesión guardada con DataStore
│   │   └── UbicacionActual.kt         # GPS / red
│   └── remote/
│       ├── ReporteApi.kt              # Endpoints de MockAPI (Retrofit)
│       ├── ReporteDto.kt              # JSON del recurso "reportes"
│       ├── UsuarioApi.kt              # GET /usuarios para el login
│       ├── UsuarioDto.kt              # JSON del recurso "usuarios"
│       ├── ClienteApi.kt              # Retrofit + OkHttp (uno para toda la app)
│       ├── LlamarApi.kt               # Errores de red → Result.failure
│       ├── ReporteRemoteDataSource.kt # Reportes en MockAPI
│       ├── UsuarioRemoteDataSource.kt # Usuarios en MockAPI
│       ├── CloudinaryApi.kt           # Subida de fotos (multipart)
│       └── FotoRemoteDataSource.kt    # Fotos en Cloudinary
├── repository/                        # ReporteRepository, AdminRepository y AuthRepository
├── viewmodel/                         # Un ViewModel por pantalla (vecino y administrador)
├── navigation/                        # Rutas de texto + ReportaCiudadNavHost
├── util/                              # FechaBolivia: fechas en hora de Bolivia
└── ui/
    ├── screens/
    │   ├── bienvenida/
    │   ├── login/
    │   ├── admin/                     # Panel, detalle y foto del arreglo del administrador
    │   ├── componentes/               # Iconos, botones, cámara, mapa, fotos, filtros y paginación compartidos
    │   ├── inicio/                    # Mis reportes
    │   ├── detalle/
    │   └── reportar/
    │       ├── componentes/           # PasoReporte, BarraProgreso, tarjetas y botones comunes
    │       ├── tipo/                  # Paso 1
    │       ├── emergencia/            # Paso 2 (emergencia)
    │       ├── problema/              # Paso 2 (rutina)
    │       ├── fotografia/            # Paso 3 + VisorCamara (CameraX)
    │       ├── localizacion/          # Paso 4 + mapa
    │       └── resumen/               # Paso 5 + modal de enviado
    └── theme/                         # Colores, tipografía y tema
```

El esquema de la base se exporta a `app/schemas/` para versionar las migraciones.

---

## 🎨 Sistema de diseño

Una paleta cálida, de tonos tierra, pensada para la ciudad.

| | Color | Hex | Uso |
|:---:|---|---|---|
| ![](https://img.shields.io/badge/-%20%20%20%20-138A48?style=flat-square) | **Urbano** | `#138A48` | Color principal, botones, familia urbana |
| ![](https://img.shields.io/badge/-%20%20%20%20-B8801F?style=flat-square) | **Ambiental** | `#B8801F` | Familia ambiental |
| ![](https://img.shields.io/badge/-%20%20%20%20-9B2C24?style=flat-square) | **Emergencia** | `#9B2C24` | Emergencias en curso |
| ![](https://img.shields.io/badge/-%20%20%20%20-F5EAD8?style=flat-square) | **Fondo** | `#F5EAD8` | Fondo de las pantallas |
| ![](https://img.shields.io/badge/-%20%20%20%20-EBDDC5?style=flat-square) | **Superficie** | `#EBDDC5` | Tarjetas y botones secundarios |
| ![](https://img.shields.io/badge/-%20%20%20%20-201E1D?style=flat-square) | **Texto** | `#201E1D` | Texto principal |

**Tipografía:** [Manrope](https://fonts.google.com/specimen/Manrope), con **800** para títulos y botones y **400** para el texto. Los íconos son vectores propios, dibujados con `ImageVector`.

---

## 🚀 Cómo ejecutarla

### Requisitos

- [Android Studio](https://developer.android.com/studio) reciente (compatible con AGP 9.3)
- JDK 11 o superior (sirve el que trae Android Studio)
- Celular o emulador con **Android 7.0 (API 24)** o superior

### Pasos

```bash
git clone https://github.com/nicosnz/reporta-ciudad.git
```

1. Abre la carpeta en Android Studio y espera a que termine la sincronización de Gradle.
2. Elige un dispositivo y presiona **Run ▶**.

Desde la terminal:

```bash
./gradlew assembleDebug    # genera app/build/outputs/apk/debug/app-debug.apk
./gradlew installDebug     # lo instala en el dispositivo conectado
```

La URL del servidor está en `app/build.gradle.kts` (`API_BASE_URL`).

### Versión firmada para Play Store

1. Crea la clave de subida **fuera del repositorio**: en Android Studio, *Build → Generate Signed App Bundle or APK → Android App Bundle → Create new…*. Guarda el `.jks` y sus contraseñas también en un lugar seguro: sin ellos no se pueden publicar actualizaciones.
2. Copia `keystore.properties.ejemplo` como `keystore.properties` en la raíz del proyecto y completa la ruta, el alias y las contraseñas. Git lo ignora.
3. Genera el bundle firmado:

```bash
./gradlew bundleRelease    # genera app/build/outputs/bundle/release/app-release.aab
```

Sin `keystore.properties`, la versión de release se genera sin firmar y la de debug funciona igual.

### Ficha de Play Store

| Qué | Dónde |
|---|---|
| Nombre y descripciones | [`docs/play/ficha.md`](docs/play/ficha.md) |
| Ícono 512 × 512 | `docs/play/icono-512.png` |
| Gráfico de funciones 1024 × 500 | `docs/play/grafico-1024x500.png` |
| Capturas (1080 × 2160) | `docs/capturas/` |
| Política de privacidad | [nicosnz.github.io/reporta-ciudad/privacidad.html](https://nicosnz.github.io/reporta-ciudad/privacidad.html) (`docs/privacidad.html`, publicada con GitHub Pages) |

Play rechaza capturas más alargadas que 2:1. Para sacarlas en el emulador: `adb shell wm size 1080x2160`, y al terminar `adb shell wm size reset`.

### Probar la cámara y el GPS en el emulador

- **Cámara**: en el *Device Manager*, configura la cámara trasera como **VirtualScene** o **Webcam**.
- **Ubicación**: envía una posición de Santa Cruz al emulador:
  ```bash
  adb emu geo fix -63.1812 -17.7836
  ```

---

## 📌 Estado actual

La app guarda los reportes en el teléfono con **Room** y los envía a un servidor de prueba en **MockAPI**. Por ahora:

- **Las fotos se suben a Cloudinary con un preset sin firma**: el *cloud name* y el preset van dentro de la app, así que cualquiera que los saque podría subir imágenes a la cuenta. Las fotos tienen URL pública. En producción, las subidas las debería firmar un backend.
- **MockAPI es público**: cualquiera con la URL puede leer los reportes (incluidas las coordenadas). Sirve para pruebas y demos, no para datos reales de vecinos.
- Los reportes sin enviar se reintentan **al abrir la app**, todavía no en segundo plano.
- **Mis reportes muestra los reportes de este teléfono**, no los del usuario: los reportes no guardan quién los envió. Si dos vecinos usan el mismo celular ven los mismos reportes, y en un celular nuevo la lista empieza vacía. Cerrar sesión no borra la lista (se perderían los que no se enviaron).
- El **rol de administrador lo controla solo la app**: MockAPI acepta cambios de cualquiera que conozca la URL.
- El **panel del administrador necesita conexión**: no guarda los reportes en el teléfono, y descarga todos los reportes cada vez para filtrarlos y paginarlos en el teléfono.
- La ubicación es la **posición actual del teléfono**; el lugar se guarda como coordenadas, todavía sin nombre de calle.
- Los mapas usan los servidores comunitarios de OpenStreetMap: adecuados para pruebas y demos, no para muchos usuarios.

---

## 🎯 Hoja de ruta

**Etapa 1 — prototipo** ✅

- [x] Bienvenida, Mis reportes y Detalle
- [x] Flujo de 5 pasos para reportar
- [x] Cámara dentro de la app
- [x] Ubicación por GPS con mapa
- [x] Resumen y confirmación de envío
- [x] Fecha y hora de Bolivia automáticas

**Etapa 2 — datos y arquitectura** ✅

- [x] Reportes guardados en el teléfono con Room
- [x] Envío a un servidor (MockAPI) con Retrofit, con reintento si no hay conexión
- [x] Arquitectura en capas: `ui` · `navigation` · `viewmodel` · `repository` · `data/local` · `data/remote`

**Etapa 3 — usuarios** 🚧

- [x] Login con usuario y contraseña (MockAPI) y sesión guardada con DataStore
- [x] Navegación por rol: vecino → Mis reportes, admin → panel
- [x] Fotos subidas a Cloudinary, sacadas a unos 1280×960
- [x] Estados del reporte (Recibido, En revisión, Asignado, Resuelto, Rechazado) en la lista y el detalle
- [x] Detalle con motivo de rechazo, fotos antes / después y minimapa
- [x] Panel del administrador: listar, revisar, asignar, resolver y rechazar reportes
- [x] El vecino puede cancelar un reporte mientras está en Recibido
- [x] Filtros por tipo y estado, y paginación de 10 en 10 (vecino y administrador)
- [x] Logo propio, versión firmada con R8 y política de privacidad para Play Store
- [ ] Guardar en cada reporte quién lo envió

**Próximas etapas**

- [ ] Reintentar los envíos en segundo plano (WorkManager)
- [ ] Avisar al vecino cuando cambia el estado de su reporte
- [ ] Nombre de la calle a partir de las coordenadas
- [ ] Mostrar la foto real en la lista de Mis reportes
- [ ] Alertas de incendio por niveles

---

## 🤝 Contribuir

1. Crea una rama desde `main`: `feat/…` para funcionalidades o `fix/…` para correcciones.
2. Escribe commits descriptivos en español: `feat: …`, `fix: …`, `chore: …`.
3. Abre un Pull Request hacia `main`.

## 👥 Equipo

Hecho en Santa Cruz de la Sierra por **Emanuel Oly** y **linuxenthusiastic**.

## 📄 Créditos

- Mapas: © [OpenStreetMap](https://www.openstreetmap.org/copyright) contributors.
- Tipografía: [Manrope](https://fonts.google.com/specimen/Manrope), bajo licencia SIL Open Font License.
