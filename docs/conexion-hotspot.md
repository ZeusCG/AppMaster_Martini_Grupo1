# Conectar la app al backend por hotspot (sin el Wi-Fi del instituto)

Guía para presentar en el instituto. El **backend** corre en el **notebook** y la **app** en el **celular**.
Como no se puede usar el Wi-Fi del instituto, se crea una **red propia con un hotspot** y la app apunta a la
IP del notebook dentro de esa red.

> **Regla de oro:** para que la app llegue al backend tienen que estar en la **misma red** (tu hotspot) y la
> app debe estar compilada con la **IP del notebook** en esa red. Cambiar de red = actualizar **2 archivos**
> y volver a compilar (`BackendClient.kt` y `network_security_config.xml`).

---

## Opción A (recomendada): el celular comparte su conexión

El celular actúa como "router": reparte su internet (datos móviles) y el notebook se conecta a él.
Así **el celular conserva internet** (clima y contacto funcionan) y también alcanza el backend.

### 1. Activar el hotspot en el celular
Ajustes > Conexiones > **Zona Wi-Fi / Mobile Hotspot** (Samsung: *Mobile Hotspot and Tethering* > *Mobile Hotspot*).
Actívalo y anota el **nombre de la red** y la **contraseña**.

### 2. Conectar el notebook a ese hotspot
Desconecta el notebook del Wi-Fi del instituto y conéctalo a la red del celular.

### 3. Averiguar la IP del notebook en esa red
En el notebook, abre PowerShell y corre:

```powershell
ipconfig
```

Busca el adaptador de **Wi-Fi** y su **Dirección IPv4** (por ejemplo `192.168.43.100`).
**Esa es la IP** que usará la app.

> Tip: para que no cambie entre pruebas, puedes fijarla (Configuración > Red e Internet > Wi-Fi > IP estática),
> pero normalmente con leerla alcanza.

### 4. Permitir el puerto 8080 en el firewall (una sola vez)
Abre PowerShell **como administrador** y corre:

```powershell
New-NetFirewallRule -DisplayName "AppMaster backend 8080" -Direction Inbound -Protocol TCP -LocalPort 8080 -Action Allow
```

Si ya la creaste antes, este paso se salta.

### 5. Levantar el backend
En una terminal:

```powershell
cd "C:\Users\zerze\OneDrive\Desktop\Nueva carpeta (2)\AppMaster_Martini_Grupo1\backend"
.\mvnw.cmd spring-boot:run
```

Debe decir que quedó escuchando en el puerto **8080**. Déjala abierta.

### 6. Apuntar la app a esa IP (los 2 archivos)

**a)** `app/src/main/java/com/example/appmaster_martini_grupo1/data/remote/BackendClient.kt`

```kotlin
const val BASE_URL = "http://192.168.43.100:8080/"   // <- la IP del paso 3
```

**b)** `app/src/main/res/xml/network_security_config.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<network-security-config>
    <domain-config cleartextTrafficPermitted="true">
        <domain includeSubdomains="false">10.0.2.2</domain>
        <domain includeSubdomains="false">192.168.43.100</domain>   <!-- <- la misma IP -->
    </domain-config>
</network-security-config>
```

### 7. Recompilar e instalar en el celular
Con el celular conectado por USB (depuración USB activada):

```powershell
cd "C:\Users\zerze\OneDrive\Desktop\Nueva carpeta (2)\AppMaster_Martini_Grupo1"
$env:ANDROID_HOME = "C:\Users\zerze\AppData\Local\Android\Sdk"
.\gradlew.bat installDebug
```

### 8. Probar
1. En el navegador del **celular**, abre: `http://192.168.43.100:8080/api/contents`
   Debe aparecer el JSON del contenido. Si sale, la red quedó bien.
2. Abre la app → cuando pida el permiso de **red local**, dale **Permitir** (obligatorio en Android 16/17).
3. Entra a **"Gestionar contenido"** y verifica que carga.

---

## Opción B: el notebook comparte su conexión (Windows Mobile Hotspot)

El notebook se vuelve el punto de acceso y el celular se conecta. La ventaja es que la IP del notebook es
**fija**: `192.168.137.1`.

> ⚠️ Ojo: para que el **celular** tenga internet (clima y contacto), el notebook tiene que estar compartiendo
> una conexión **con** internet. Si no, el backend local sí funciona, pero el clima/contacto no cargarán.

### Pasos
1. En Windows: Configuración > Red e Internet > **Zona con cobertura móvil** > activar
   ("Compartir mi conexión de Internet desde" → elige la que tenga internet).
2. En el **celular**, conéctate a la red que creó el notebook.
3. La IP del backend es **`192.168.137.1`**. Usa esa en los 2 archivos del paso 6:
   ```kotlin
   const val BASE_URL = "http://192.168.137.1:8080/"
   ```
   ```xml
   <domain includeSubdomains="false">192.168.137.1</domain>
   ```
4. Repite los pasos 4 (firewall), 5 (backend), 7 (compilar/instalar) y 8 (probar).

---

## Tabla resumen: qué IP va en cada caso

| Cómo se conectan | IP que va en `BASE_URL` | ¿Estable? | ¿El celular tiene internet? |
|---|---|---|---|
| **Hotspot del celular** (Opción A) | La que salga en `ipconfig` (ej. `192.168.43.100`) | Cambia si te reconectas | Sí (datos móviles) |
| **Hotspot del notebook** (Opción B) | `192.168.137.1` | Fija | Solo si el notebook comparte internet |
| Emulador | `10.0.2.2` | Fija | Sí |
| Wi-Fi de casa | La del PC (ej. `192.168.1.12`) | Cambia | Sí |

---

## Atajo: no editar la IP en el XML cada vez

Si quieres evitar tocar el `network_security_config.xml` en cada cambio de red (solo para la demo),
déjalo así y permite **todo** el tráfico `http`:

```xml
<?xml version="1.0" encoding="utf-8"?>
<network-security-config>
    <base-config cleartextTrafficPermitted="true" />
</network-security-config>
```

Igual vas a necesitar la IP correcta en `BackendClient.BASE_URL`.

---

## Permitir la conexión sin estar en la misma red (alternativa)

Si un día el celular está en **datos móviles** y el notebook en otra red, el hotspot no basta. Para eso:

- **Tailscale** en el notebook y en el celular (misma cuenta). Usa la IP `100.x.y.z` del notebook:
  ```kotlin
  const val BASE_URL = "http://100.x.y.z:8080/"
  ```
  y agrégala al `network_security_config.xml`. Funciona en cualquier red (incluso datos móviles).

---

## Problemas comunes

| Síntoma | Causa probable | Solución |
|---|---|---|
| La app dice "Sin conexión con el servidor" | IP mal en `BackendClient.kt`, o no recompilaste | Revisa la IP, recompila (`installDebug`) |
| No conecta y probaste todo | Falta el permiso de **red local** | Acepta el permiso la primera vez (Android 16/17) |
| `http://IP:8080/api/contents` no abre en el navegador | Backend apagado o firewall | Levanta el backend y crea la regla del puerto 8080 |
| El clima no carga | El celular no tiene internet | Usa Opción A (datos móviles) o que el notebook comparta internet |
| Funcionaba y dejó de conectar | El router/hotspot te cambió la IP | Vuelve a leer `ipconfig` y actualiza la IP |

---

## Checklist para el día de la presentación

- [ ] Hotspot encendido y notebook conectado a él
- [ ] IP del notebook anotada (`ipconfig`)
- [ ] Regla de firewall del puerto 8080 creada (una vez)
- [ ] Backend corriendo (`.\mvnw.cmd spring-boot:run`)
- [ ] `BackendClient.kt` y `network_security_config.xml` con esa IP
- [ ] App recompilada e instalada (`.\gradlew.bat installDebug`)
- [ ] Probado `http://IP:8080/api/contents` en el navegador del celular
- [ ] Permiso de **red local** aceptado en el celular

> Última verificación rápida antes de presentar: abre el navegador del celular y entra a
> `http://IP:8080/api/contents`. Si ves el JSON, todo va a funcionar.
