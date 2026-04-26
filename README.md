# Aplicación de Autenticación con Geolocalización

## Descripción General

Esta es una aplicación móvil Android desarrollada en Kotlin que permite a los usuarios autenticarse utilizando correo electrónico y contraseña a través de Firebase Authentication. Una vez autenticados, la aplicación captura la ubicación GPS del dispositivo y almacena las coordenadas (latitud y longitud) del usuario en Firebase Realtime Database en tiempo real.

La aplicación fue desarrollada como proyecto académico para la asignatura "Taller de Aplicaciones Móviles".

## Tecnologías Utilizadas

- **Lenguaje:** Kotlin
- **Plataforma:** Android (API 21+)
- **IDE:** Android Studio
- **Backend:**
  - Firebase Authentication (autenticación con correo y contraseña)
  - Firebase Realtime Database (almacenamiento de datos en tiempo real)
- **Servicios de Ubicación:** FusedLocationProviderClient (Google Play Services)
- **Build Tool:** Gradle

## Funcionalidades Principales

- **Autenticación de Usuarios:** Registro e inicio de sesión utilizando correo electrónico y contraseña
- **Captura de Ubicación:** Obtención de las coordenadas GPS (latitud y longitud) del dispositivo
- **Almacenamiento en Tiempo Real:** Guardado automático de la ubicación del usuario en Firebase Realtime Database tras autenticarse correctamente
- **Gestión de Sesiones:** Mantención segura de la sesión del usuario autenticado

## Requisitos Previos

Antes de instalar y ejecutar la aplicación, asegúrate de tener:

- **Android Studio** versión 4.0 o superior instalado
- **Java Development Kit (JDK)** versión 11 o superior
- **Gradle** (incluido en Android Studio)
- Cuenta en **Firebase** para configurar el proyecto
- Dispositivo Android o emulador con API 21 o superior
- Conexión a Internet (requerida para Firebase)

## Instalación

### Pasos para ejecutar el proyecto en Android Studio:

1. **Clonar el repositorio**
   ```bash
   git clone <URL_DEL_REPOSITORIO>
   cd Semana_6
   ```

2. **Abrir el proyecto en Android Studio**
   - Abre Android Studio
   - Selecciona "Open an Existing Project"
   - Navega a la carpeta del proyecto y selecciona la carpeta raíz

3. **Configurar Firebase**
   - Descarga el archivo `google-services.json` desde la consola de Firebase
   - Coloca el archivo en la carpeta `app/`
   - Asegúrate de que tu proyecto Firebase está configurado con autenticación por correo/contraseña
   - Configura la Realtime Database en modo de prueba o con reglas de seguridad según sea necesario

4. **Sincronizar Gradle**
   - Android Studio sincronizará automáticamente las dependencias
   - Si no ocurre automáticamente, ve a `File > Sync Now`

5. **Ejecutar la aplicación**
   - Conecta un dispositivo Android o inicia un emulador
   - Haz clic en el botón "Run" (▶) en la barra de herramientas
   - Selecciona el dispositivo o emulador destino

## Uso de la Aplicación

1. **Pantalla de Inicio/Autenticación**
   - Ingresa tu correo electrónico y contraseña
   - Si es la primera vez, selecciona la opción de registro

2. **Registro de Nuevo Usuario**
   - Proporciona un correo electrónico válido
   - Crea una contraseña segura
   - Confirma los datos y completa el registro

3. **Captura de Ubicación**
   - Tras iniciar sesión exitosamente, la aplicación solicita permisos de ubicación
   - Otorga los permisos solicitados para que la aplicación capture tu ubicación GPS

4. **Almacenamiento de Datos**
   - Una vez autenticado y con los permisos otorgados, la aplicación automáticamente:
     - Captura tu posición actual (latitud y longitud)
     - Almacena estos datos en Firebase Realtime Database

## Estructura General del Proyecto

```
Semana_6/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/                 # Código fuente en Kotlin
│   │   │   ├── res/                  # Recursos (layouts, strings, etc.)
│   │   │   └── AndroidManifest.xml   # Configuración de la aplicación
│   │   ├── test/                     # Pruebas unitarias
│   │   └── androidTest/              # Pruebas instrumentadas
│   ├── build.gradle.kts              # Configuración de Gradle para la app
│   └── google-services.json          # Configuración de Firebase
├── gradle/                           # Configuración de Gradle
├── build.gradle.kts                  # Configuración de Gradle del proyecto
├── settings.gradle.kts               # Configuración de módulos
└── README.md                         # Este archivo
```

## Equipo de Trabajo

| Desarrolladores | Katerine Rivera y Javier Díaz |
| Profesor | Marcelo Zepeda |

## Notas Adicionales

- **Permisos Requeridos:** La aplicación requiere permisos de acceso a ubicación (GPS). En Android 6.0 (API 23) o superior, estos permisos deben solicitarse en tiempo de ejecución.

- **Configuración Firebase:** Asegúrate de que tu base de datos Realtime Database está configurada correctamente y que las reglas de seguridad permiten que usuarios autenticados escriban sus datos de ubicación.

- **Pruebas:** Se recomienda probar la aplicación en un dispositivo físico para garantizar que la captura de GPS funcione correctamente, ya que los emuladores pueden tener limitaciones con la geolocalización.

- **Consideraciones de Privacidad:** Esta aplicación almacena datos de ubicación. En producción, considera implementar políticas de privacidad y obtener consentimiento explícito del usuario para recopilar y almacenar estos datos.

---

*Última actualización: 26 de abril de 2026*
