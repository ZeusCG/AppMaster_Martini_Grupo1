# AppMaster Martini – Grupo 1

App Android para Master Martini Chile SPA: entrega recetas, videos técnicos y cursos, y permite
registrar perfil, intereses, favoritos y solicitudes de contacto con un asesor.

- **Asignatura:** DSY1105 Desarrollo de Aplicaciones Móviles (Duoc UC)
- **Evaluaciones:** Parcial 4 (encargo en parejas) y Parcial 5 (defensa individual)

## Integrantes

| Integrante | Rol | Capa principal |
|---|---|---|
| Zeus Chavez | UI | `ui/`, `platform/`, `res/`, README y `docs/` |
| Jhoan Sebastian Fernandez | DATOS | `data/`, `domain/`, `viewmodel/`, pruebas, Gradle y APK firmado |

### Mapeo de commits
En el historial de Git aparecen más de un alias por persona (máquinas distintas). El mapeo es:

- `ZeusCG` = Zeus Chavez
- `Harko` y `SebastianFernandez-dev` = Jhoan "Sebastian" Fernandez

## Funcionalidades

- **Autenticación:** registro e inicio de sesión con contraseña hasheada (PBKDF2 + sal), correo único.
- **Recuperar contraseña:** formulario con correo y RUT, validación por campo y confirmación de la nueva contraseña.
- **Roles y permisos:** cuatro roles (Administrador, Instructor, Cliente, Invitado); la pantalla de inicio muestra u oculta "Gestionar contenido", "Contacto" y "Favoritos" según el rol.
- **Catálogo:** recetas, videos técnicos y cursos con búsqueda por texto y filtro por categoría.
- **Detalle:** información del contenido, favoritos y foto de referencia con la cámara.
- **Gestión de contenido (CRUD):** crear, editar y eliminar contenido; crear/editar lo permiten Administrador e Instructor, y eliminar solo el Administrador, con validación por campo y confirmación al borrar.
- **Favoritos:** marcar/desmarcar contenido; al eliminar un contenido se limpian sus favoritos.
- **Perfil e intereses:** datos del cliente y selección de intereses.
- **Clima del taller:** tarjeta con temperatura, humedad y un consejo; usa el último dato guardado si no hay internet.
- **Contacto (CRUD):** crear, editar y eliminar solicitudes a un asesor, con historial local, estado enviada/pendiente y aviso cuando el envío falla (por ejemplo, sin internet).

## Roles y permisos

Las reglas viven en el enum `Rol` (capa de datos) y las pantallas solo las consultan
(`rol.puedeEditarContenido`, `rol.puedeEliminarContenido`, `rol.tieneCuenta`).

| Rol | Gestionar contenido | Crear/editar contenido | Eliminar contenido | Contacto y Favoritos |
|---|---|---|---|---|
| Administrador | Sí | Sí | Sí | Sí |
| Instructor | Sí | Sí | No | Sí |
| Cliente | No | No | No | Sí |
| Invitado | No | No | No | No |

Cuentas de prueba (se siembran en la base local):

- **Administrador:** `admin@mastermartini.cl` / `Admin1234`
- **Instructor:** `instructor@mastermartini.cl` / `Instructor1234`
- Las cuentas nuevas quedan como **Cliente**; sin sesión se está como **Invitado**.

## Integraciones de red (Retrofit)

`RetrofitClient` es solo la fábrica común (OkHttp con timeouts y logs + convertidor Gson) y expone
`crear(baseUrl)`. Los clientes concretos están separados por responsabilidad.

### APIs públicas — `ApisExternas`

**GET – Clima del taller (Open-Meteo)**
`GET https://api.open-meteo.com/v1/forecast?latitude=-33.45&longitude=-70.66&current=temperature_2m,relative_humidity_2m`

Ejemplo:
```bash
curl "https://api.open-meteo.com/v1/forecast?latitude=-33.45&longitude=-70.66&current=temperature_2m,relative_humidity_2m"
```
Respuesta esperada: `{"current":{"time":"...","temperature_2m":18.0,"relative_humidity_2m":50}}`

> Crédito obligatorio mostrado en la app: **Weather data by Open-Meteo.com**

**Solicitudes de contacto (JSONPlaceholder)**

- `POST https://jsonplaceholder.typicode.com/posts`
- `PUT https://jsonplaceholder.typicode.com/posts/{id}`
- `DELETE https://jsonplaceholder.typicode.com/posts/{id}`

Ejemplo:
```bash
curl -X POST https://jsonplaceholder.typicode.com/posts \
  -H "Content-Type: application/json" \
  -d '{"title":"Consulta","body":"Hola","userId":1}'
```
Responde `201` con `{"id":101,...}`. La API solo simula el guardado; la solicitud real se respalda en
la base de datos local (Room) para conservar el historial, y editar/eliminar usan `PUT`/`DELETE`.

### Backend propio — `BackendClient`

Microservicio **Spring Boot** en la carpeta `backend/`, consumido con la base
`http://10.0.2.2:8080/` (`10.0.2.2` es el PC visto desde el emulador; para un celular físico se
cambia esa línea por la IP del PC). Expone el contenido del catálogo:

- `GET /api/contents` · `GET /api/contents/{id}`
- `POST /api/contents`
- `PUT /api/contents/{id}`
- `DELETE /api/contents/{id}`

Persistencia en H2 (`backend/data/appmaster`), con consola web en `/h2-console`.

## Cómo ejecutar

1. Requisitos: Android Studio (o Android SDK + JDK 21), minSdk 24.
2. Clonar el repositorio:
   ```bash
   git clone https://github.com/ZeusCG/AppMaster_Martini_Grupo1.git
   ```
3. Definir el SDK (`ANDROID_HOME` o `local.properties` con `sdk.dir`).
4. Levantar el backend (necesario para que el catálogo y la gestión de contenido funcionen):
   ```bash
   cd backend
   ./mvnw spring-boot:run
   ```
   Queda escuchando en `http://localhost:8080`; el emulador lo alcanza como `http://10.0.2.2:8080`.
5. Compilar/instalar la versión de depuración:
   ```bash
   ./gradlew assembleDebug
   ```
6. Ejecutar las pruebas y la cobertura:
   ```bash
   ./gradlew testDebugUnitTest jacocoTestReport
   ```
   Reporte en `app/build/reports/jacoco/jacocoTestReport/html/index.html`.

## APK firmado y llave

- Llave: `release/appmaster.jks` (alias `appmaster`).
- APK firmado: `release/app-release.apk`.
- Para generarlo:
  ```bash
  ./gradlew assembleRelease
  apksigner verify --print-certs app/build/outputs/apk/release/app-release.apk
  cp app/build/outputs/apk/release/app-release.apk release/
  ```
- Las credenciales de firma viven en `keystore.properties` (no se sube al repositorio).
- Captura del APK firmado y del `.jks`: ver `docs/capturas/`.

## Evidencia

- `docs/` – capturas del reporte de cobertura y del APK firmado + `.jks`.
- `docs/indicacion-docente.md` – registro de la indicación del docente.
- Repositorio: https://github.com/ZeusCG/AppMaster_Martini_Grupo1 (commits por integrante).
