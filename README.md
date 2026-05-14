# Entregable1Movil - Trabajo TP1

Aplicación Android básica desarrollada en Java. Muestra un botón que al presionarlo despliega un mensaje Toast de saludo.

## Requisitos previos

| Herramienta | Versión mínima | Descarga |
|-------------|---------------|----------|
| JDK (Java)  | 11 o 17       | [Adoptium](https://adoptium.net/) |
| Android SDK | API 34        | [Command Line Tools](https://developer.android.com/studio#command-line-tools-only) |
| Gradle      | 8.2+ (incluido via wrapper) | — |

### Variables de entorno (Windows)

Agregar al `PATH` del sistema:

```
C:\AndroidSDK\platform-tools
C:\AndroidSDK\tools\bin
```

Definir la variable `ANDROID_HOME`:

```
ANDROID_HOME=C:\AndroidSDK
```

## Estructura del proyecto

```
Entregable1Movil/
├── app/
│   ├── build.gradle
│   ├── proguard-rules.pro
│   └── src/
│       └── main/
│           ├── AndroidManifest.xml
│           ├── java/com/gabrielligabriel/trabajo_tp1/
│           │   └── MainActivity.java
│           └── res/
│               ├── layout/
│               │   └── activity_main.xml
│               └── values/
│                   ├── strings.xml
│                   └── themes.xml
├── build.gradle
├── settings.gradle
├── gradle.properties
└── README.md
```

## Compilación

### Desde la terminal (Windows)

```bash
# Compilar APK de debug
gradlew.bat assembleDebug
```

### Desde la terminal (Mac/Linux)

```bash
chmod +x gradlew
./gradlew assembleDebug
```

### Desde VSCode (extensión Gradle)

1. Abrir el panel lateral de Gradle (ícono de elefante)
2. Navegar a: `app → Tasks → build → assembleDebug`
3. Hacer doble clic para ejecutar

### Salida

El APK compilado se genera en:

```
app/build/outputs/apk/debug/app-debug.apk
```

## Ejecución en Emulador Android (Celular Virtual)

### 1. Listar emuladores disponibles

```bash
C:\Users\game\AppData\Local\Android\Sdk\emulator\emulator -list-avds
```

### 2. Iniciar el emulador

```bash
C:\Users\game\AppData\Local\Android\Sdk\emulator\emulator -avd Pixel_9a
```

(Reemplazar `Pixel_9a` por el nombre del AVD que quieras usar)

### 3. Verificar que el emulador está conectado

```bash
C:\Users\game\AppData\Local\Android\Sdk\platform-tools\adb devices
```

Debe aparecer algo como `emulator-5554   device`.

### 4. Compilar la app

```bash
.\gradlew.bat assembleDebug
```

### 5. Instalar manualmente el APK en el emulador

```bash
adb install -r app\build\outputs\apk\debug\app-debug.apk
```

### 6. Abrir la app

```bash
adb shell am start -n com.gabrielligabriel.trabajo_tp1/.LoginActivity
```

O buscá la app en el launcher del emulador.

### Solución si el emulador no responde

Si `adb devices` muestra `offline` o no aparece nada:

```bash
adb kill-server
adb start-server
adb devices
```

Esperá a ver la pantalla de inicio del emulador antes de instalar.

---

## Ejecución en dispositivo físico (USB)

### 1. Conectar dispositivo

- Habilitar **Opciones de desarrollador** en el celular
- Activar **Depuración USB**
- Conectar por cable USB

### 2. Verificar conexión

```bash
adb devices
```

Debe aparecer tu dispositivo en la lista.

### 3. Instalar el APK

```bash
.\gradlew.bat installDebug
```

### 4. Ejecutar la app

La app aparecerá en el launcher del celular.

## Comandos útiles

| Acción | Comando |
|--------|---------|
| Compilar debug | `gradlew.bat assembleDebug` |
| Compilar release | `gradlew.bat assembleRelease` |
| Limpiar build | `gradlew.bat clean` |
| Instalar en dispositivo | `adb install app/build/outputs/apk/debug/app-debug.apk` |
| Ver logs de la app | `adb logcat \| findstr "trabajo_tp1"` |
| Listar dispositivos | `adb devices` |
| Desinstalar app | `adb uninstall com.gabrielligabriel.trabajo_tp1` |

## Depuración con VSCode

Crear el archivo `.vscode/launch.json`:

```json
{
    "version": "0.2.0",
    "configurations": [
        {
            "type": "android-debug",
            "request": "launch",
            "name": "Debug App",
            "packageName": "com.gabrielligabriel.trabajo_tp1",
            "launchActivity": ".MainActivity",
            "apkPath": "${workspaceFolder}/app/build/outputs/apk/debug/app-debug.apk"
        }
    ]
}
```

Luego presionar **F5** para iniciar la depuración.

## Extensiones recomendadas para VSCode

- Extension Pack for Java (Microsoft)
- Gradle for Java (Microsoft)
- Debugger for Java (Microsoft)
- XML Tools (Red Hat)
- Language Support for Java (Red Hat)

## Datos del proyecto

- **Nombre:** Entregable1Movil
- **Package:** `com.gabrielligabriel.trabajo_tp1`
- **Min SDK:** 24 (Android 7.0)
- **Target SDK:** 34 (Android 14)
- **Lenguaje:** Java 11
- **Build System:** Gradle 8.2 + AGP 8.2.0

## Autor

Gabriel Gabrielli
"# elprofepizza" 
