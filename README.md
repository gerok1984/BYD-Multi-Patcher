# BYD Multi Patcher 2.2 — edición experimental en castellano

**Spotify, Waze y ABRP en la pantalla de tu BYD.** Fork comunitario del proyecto de [AR-D-R](https://github.com/AR-D-R/BYD-Multi-Patcher), con las ampliaciones de [Kiroha](https://github.com/Kiroha/BYD-Multi-Patcher) y una compilación Android lista para instalar.

[Descargar el parcheador (Releases)](https://github.com/gerok1984/BYD-Multi-Patcher/releases) · [Documentación original en inglés](README.en.md) · [Licencia MIT](LICENSE)

> **Versión experimental:** ABRP 8.0.4 se ha instalado y ejecutado en un BYD Dolphin, pero el motor de voz BYD Cerence no aparece en los ajustes de voz de esa versión en la prueba realizada. Pendiente de diagnóstico. No se garantiza el funcionamiento de todas las funciones en todos los firmwares.

![Interfaz del parcheador](docs/images/app.png)

## Novedades 2.2

- Perfil ABRP 8.0.5 adaptado de [dpatrongomez #17](https://github.com/AR-D-R/BYD-Multi-Patcher/pull/17), conservando los cuatro perfiles anteriores.
- Español de España por defecto para nuevas configuraciones y compatibilidad con variantes de la API de voz Cerence.
- Registro técnico de estado TTS, GPS y SOC sin datos de ruta ni porcentaje de batería.
- Textos principales y controles Android traducidos al castellano.
- [Notas técnicas, pruebas y limitaciones](docs/GEROK-2.2.md).

**Advertencia:** nueva firma de depuración; no desinstales la edición anterior sin guardar sus datos y clave de firma. La prueba en el coche y el arranque offline completo siguen pendientes.

## ¿Qué hace?

Adapta aplicaciones Android compatibles a los sistemas multimedia DiLink de BYD a partir de los paquetes APKM originales que aporta el usuario. No incluye aplicaciones originales ni suscripciones, ni modifica el firmware del coche.

- Ajustes para aprovechar la pantalla panorámica.
- Integración de ABRP con la batería de tracción (SOC), GPS nativo y voz Cerence, cuando son compatibles.
- Visualización de la pista de Spotify en el cuadro de instrumentos y reanudación de reproducción.
- Opción de guardar el resultado como APKM para reinstalarlo posteriormente.
- Diagnóstico opcional para ABRP y Waze, con registro local de inicio de unos cinco minutos.

## Versiones compatibles

| Aplicación | Versiones admitidas |
| --- | --- |
| Spotify | 8.9.76.538 y 9.1.82.2161 |
| Waze | 5.9 (perfil legado), 5.24.0.1 y 5.25.5.0 |
| ABRP | 7.1.7 (5980), 7.1.8 (6013), 7.1.12 (6050) 8.0.4 (6166) y 8.0.5 (6179) |

La detección es estricta: no sirve cualquier versión ni cualquier variante del paquete. Comprueba el perfil y el archivo original antes de parchear.

### ABRP: qué APKM descargar

| Versión | Variante original |
| --- | --- |
| 7.1.7 / 7.1.8 | Paquete universal de 36 APK (7 densidades y 24 idiomas) |
| 7.1.12 | ARM (arm64-v8a + armeabi-v7a), 34 APK |
| **8.0.4** | **arm64-v8a, 480–640 dpi, Android 10+, compilación 6166**, 28 APK |
| **8.0.5 (experimental)** | **arm64-v8a, 480–640 dpi, Android 10+, compilación 6179**, 28 APK |

[ABRP 7.1.7](https://www.apkmirror.com/apk/rivian-llc-2/a-better-routeplanner-abrp/a-better-routeplanner-abrp-7-1-7-release/a-better-routeplanner-abrp-7-1-7-android-apk-download/) · [ABRP 7.1.12](https://www.apkmirror.com/apk/rivian-llc/a-better-routeplanner-abrp/a-better-routeplanner-abrp-7-1-12-release/a-better-routeplanner-abrp-7-1-12-android-apk-download/) · [ABRP 8.0.4](https://www.apkmirror.com/apk/rivian-llc/a-better-routeplanner-abrp/a-better-routeplanner-abrp-8-0-4-release/a-better-routeplanner-abrp-8-0-4-android-apk-download/) · [ABRP 8.0.5](https://www.apkmirror.com/apk/rivian-llc/a-better-routeplanner-abrp/a-better-routeplanner-abrp-8-0-5-release/a-better-routeplanner-abrp-8-0-5-android-apk-download/)

## Instalación paso a paso

1. Comprueba que tu BYD permite instalar aplicaciones Android de terceros. El parcheador requiere Android 9 o superior; ABRP 8.0.4 necesita Android 10 y arquitectura ARM de 64 bits.
2. Descarga el APK del parcheador desde [Releases](https://github.com/gerok1984/BYD-Multi-Patcher/releases). Puedes copiarlo a una memoria USB o descargarlo en el vehículo con un navegador compatible.
3. Instala el parcheador y ábrelo con el coche estacionado. Si Android impide actualizar el parcheador anterior por una firma diferente, conserva antes los archivos y datos que necesites. Desinstalar elimina sus datos locales y puede afectar a la clave usada para firmar aplicaciones parcheadas.
4. Escoge el perfil de Spotify, Waze o ABRP y descarga **el APKM original exacto** desde el enlace del perfil. No descargues una variante distinta ni un APK base aislado.
5. Pulsa **Open APKM**, selecciona el archivo y espera a que se valide.
6. Selecciona las opciones deseadas. Para ABRP, activa la lectura directa de batería y, si quieres probarla, la voz nativa BYD; selecciona **Spanish (Spain)** para castellano.
7. Pulsa **Install selected APK**. Android puede solicitar permiso para instalar aplicaciones desde el parcheador; concédelo únicamente a esa aplicación si decides continuar. Vuelve a pulsar la opción de instalación y confirma.
8. Alternativamente, pulsa **Patch & Save APKM**. El resultado se guarda en `Downloads/BYD-Multi-Patcher/` con fecha y hora. Instálalo como paquete completo (base y splits), no como APK base aislado.
9. Comprueba navegación, localización, lectura de batería y sonido con el coche estacionado antes de confiar en ellos durante un trayecto.

Si hay incompatibilidad de firma al actualizar una aplicación parcheada, no desinstales sin guardar antes los datos necesarios. Utiliza siempre paquetes originales para volver a parchear.

## ABRP: opciones y estado

- **Lectura directa de SOC:** permite obtener el porcentaje de batería del vehículo sin OBD ni aplicación puente, si es compatible con el sistema BYD.
- **GPS de Android:** evita depender de la ubicación de Google Play Services.
- **Diseño:** adapta los paneles de navegación y mapa a la pantalla panorámica.
- **Día/noche:** modo automático por defecto en instalaciones nuevas.
- **Google Play Services / Firebase Analytics:** en 7.1.12 y 8.0.4 hay interruptores independientes y opcionales. Desactivan integraciones concretas (notificaciones FCM, acceso nativo de Google, compras Google Play, escáner y/o Analytics), no todas las conexiones Google. Por defecto están desactivados.
- **Mapa ligero:** solo el perfil 7.1.12 permite eliminar los edificios 3D decorativos de los mapas estándar incluidos. ABRP 8.0.4 dispone de su propio ajuste de detalle reducido.

![ABRP en la pantalla BYD](docs/images/abrp-home.png)

![Navegación ABRP](docs/images/abrp-navigation.png)

### Incidencia conocida: Cerence TTS en 8.0.4

En un BYD Dolphin se ha comprobado que ABRP 8.0.4 se instala y funciona, pero **BYD Cerence no aparece en el selector de voz**. En una instalación anterior de ABRP 7.1.7 sí funcionaba la síntesis, aunque con voz inglesa. No se ha identificado todavía la causa; no debe interpretarse como una corrección ya resuelta.

El código de Kiroha implementa un puente a las voces del navegador nativo. Su disponibilidad depende de los idiomas instalados en el firmware. El motor y el identificador de voz inicial modificados pueden verse afectados por ajustes anteriores de ABRP.

Si falla el sonido:

1. Comprueba que activaste **BYD native Cerence TTS** antes de parchear, el idioma seleccionado y el permiso de almacenamiento de ABRP.
2. Prueba **English (US)** para distinguir un posible problema con la selección de idioma.
3. Prueba con una configuración limpia solo si puedes preservar los datos necesarios.
4. Si el problema continúa, indica modelo de BYD, versión de DiLink/Android y ABRP, variante del APKM original, opciones del parche, si aparece BYD Cerence y qué ocurre al previsualizar una voz. Activa el modo de diagnóstico al volver a parchear si resulta útil. El registro de inicio se guarda en `Downloads/BYD-Multi-Patcher/`; revisa cualquier archivo antes de compartirlo.
5. Si tienes ADB autorizado, busca errores de inicialización con `adb logcat -s BYD-ABRP-TTS` con el vehículo estacionado. No publiques registros que contengan información personal.

[Documentación técnica del perfil 8.0.4](tests/abrp/HERMES804.md) · [Cerence multilingüe](docs/ABRP_CERENCE_MULTILINGUAL.md)

## Spotify

- **9.1:** diseño panorámico, escala del 100–150% (115% por defecto), reproductor a izquierda o derecha, perfil de rendimiento opcional.
- **8.9:** recomendada para hardware más lento; tamaño de letra ajustable, panel lateral a izquierda o derecha y adaptación horizontal.
- Ambas versiones: nombre y aspecto del icono personalizables, distintivo + opcional, recuperación de reproducción y pista en el cuadro de instrumentos cuando es compatible.

![Spotify 9.1](docs/images/spotify-9.1.png)

## Waze

Ajustes de mapa, velocímetro, panel de instrucciones, posición de controles y tamaño del cajón inferior. Incluye ajustes para vehículos eléctricos (CCS2) y retirada opcional de controles de audio o micrófono. La versión 5.25.5.0 emplea GPS de Android y admite una opción de compatibilidad sin determinadas integraciones de Google Play Services; consulta [GPS nativo](docs/WAZE_NATIVE_LOCATION.md) y [compatibilidad Google](docs/WAZE_GOOGLE_COMPATIBILITY.md).

![Waze en BYD](docs/images/waze-map.png)

## Compilación y versiones

La edición publicada aquí es una compilación **debug** de BYD Multi Patcher 2.1, firmada localmente, del commit de Kiroha [0ff8060](https://github.com/Kiroha/BYD-Multi-Patcher/commit/0ff80605ffe898f3ad78cd155fa6f8bbbe6c7a1d). Se ha verificado su integridad, firma APK v2 y presencia del componente de ABRP 8.0.4. No es una release oficial de AR-D-R, Kiroha ni BYD. Para compilaciones posteriores se necesita mantener la misma clave para actualizar sin desinstalar.

Compilar Android: JDK 17 y SDK Android plataforma 35 / build-tools. Configura `ANDROID_HOME` o `local.properties`. El repositorio incluye una configuración de JVM de Gradle que solicita JDK 25; con JDK 17 disponible, puede ajustarse la selección de JVM localmente.

```bash
bash gradlew :app:assembleDebug
```

Salida: `app/build/outputs/apk/debug/app-debug.apk`.

Para una release firmada, utiliza `keystore.properties` con `storeFile`, `storePassword`, `keyAlias` y `keyPassword`, y ejecuta `bash gradlew :app:assembleRelease :app:lintRelease`. No subas claves ni contraseñas al repositorio.

### Edición Windows (código fuente)

Kiroha incorpora también una edición para parchear APKM en Windows x64 sin conectar el coche. Se construye con JDK 17+, SDK Android 35, .NET SDK 8 y Python 3 mediante `gradlew.bat buildPatcherWindows`. Genera el paquete en `desktop/build/distributions/`. No se ha compilado ni publicado esa edición en esta release. La clave de firma de escritorio es independiente de la de Android.

## Autoría y licencia

- Proyecto original: [AR-D-R/BYD-Multi-Patcher](https://github.com/AR-D-R/BYD-Multi-Patcher).
- Ampliaciones de perfiles y edición de escritorio: [Kiroha/BYD-Multi-Patcher](https://github.com/Kiroha/BYD-Multi-Patcher).
- Esta edición: compilación Android, documentación en español y pruebas comunitarias.
- Licencia del parcheador: [MIT](LICENSE). Se conservan el código, el historial y los [avisos de terceros](THIRD_PARTY_NOTICES.md).

No es un producto oficial de BYD, Spotify, Waze, Rivian o ABRP. Las aplicaciones y marcas pertenecen a sus titulares. No se distribuyen los APKM originales ni las aplicaciones parcheadas; el usuario debe aportar los paquetes compatibles. Usa bajo tu responsabilidad, respeta las condiciones de cada aplicación y realiza las pruebas con el vehículo estacionado.
