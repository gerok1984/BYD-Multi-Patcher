# BYD Multi Patcher — edición Gerok en castellano

**Spotify, Waze y ABRP en la pantalla de tu BYD.** Fork comunitario del proyecto de [AR-D-R](https://github.com/AR-D-R/BYD-Multi-Patcher), con las ampliaciones de [Kiroha](https://github.com/Kiroha/BYD-Multi-Patcher) y una compilación Android lista para instalar.

[Descargar 2.2-gerok.2 (APK)](https://github.com/gerok1984/BYD-Multi-Patcher/releases/download/v2.2-gerok.2/BYD-Multi-Patcher-2.2-gerok.2-experimental.apk) · [Releases](https://github.com/gerok1984/BYD-Multi-Patcher/releases) · [Documentación original en inglés](README.en.md) · [Licencia MIT](LICENSE)

> **ABRP 8.0.4: voces en español comprobadas en BYD Dolphin (29/12/2026).** Tanto Cerence como Google TTS funcionan con la configuración de esta guía. La versión 2.2-gerok.2 conserva la etiqueta experimental porque ABRP 8.0.5 y otros vehículos/firmwares no están validados.

> Este README documenta la última release de Gerok. El código de 2.2-gerok.2 está en la [rama de desarrollo 2.2](https://github.com/gerok1984/BYD-Multi-Patcher/tree/gerok/v2.2-experimental); `main` conserva la base anterior.

![Interfaz del parcheador](docs/images/app.png)

## Novedades 2.2

- Perfil ABRP 8.0.5 adaptado de [dpatrongomez #17](https://github.com/AR-D-R/BYD-Multi-Patcher/pull/17), conservando los cuatro perfiles anteriores.
- Español de España por defecto para nuevas configuraciones y compatibilidad con variantes de la API de voz Cerence.
- Registro técnico de estado TTS, GPS y SOC sin datos de ruta ni porcentaje de batería.
- Textos principales y controles Android traducidos al castellano.
- [Notas técnicas, pruebas y limitaciones](https://github.com/gerok1984/BYD-Multi-Patcher/blob/gerok/v2.2-experimental/docs/GEROK-2.2.md).

**Firma:** 2.2-gerok.2 utiliza una nueva clave Gerok persistente, diferente de las ediciones anteriores. Android no permite actualizar directamente desde ellas. Desinstalar el parcheador elimina su clave local para las aplicaciones parcheadas; conserva los datos y paquetes que necesites antes de sustituirlo. El arranque offline completo sigue pendiente.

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
| ABRP | 7.1.7 (5980), 7.1.8 (6013), 7.1.12 (6050), 8.0.4 (6166) y 8.0.5 (6179) |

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
6. Selecciona las opciones deseadas. Para ABRP, activa la lectura directa de batería y elige uno de los dos métodos de voz descritos más abajo.
7. Pulsa **Install selected APK**. Android puede solicitar permiso para instalar aplicaciones desde el parcheador; concédelo únicamente a esa aplicación si decides continuar. Vuelve a pulsar la opción de instalación y confirma.
8. Alternativamente, pulsa **Patch & Save APKM**. El resultado se guarda en `Downloads/BYD-Multi-Patcher/` con fecha y hora. Instálalo como paquete completo (base y splits), no como APK base aislado.
9. Comprueba navegación, localización, lectura de batería y sonido con el coche estacionado antes de confiar en ellos durante un trayecto.

Si hay incompatibilidad de firma al actualizar una aplicación parcheada, no desinstales sin guardar antes los datos necesarios. Utiliza siempre paquetes originales para volver a parchear.

## ABRP: opciones y estado

- **Lectura directa de SOC:** permite obtener el porcentaje de batería del vehículo sin OBD ni aplicación puente, si es compatible con el sistema BYD.
- **GPS de Android:** evita depender de la ubicación de Google Play Services.
- **Diseño:** adapta los paneles de navegación y mapa a la pantalla panorámica.
- **Día/noche:** modo automático por defecto en instalaciones nuevas.
- **Google Play Services / Firebase Analytics:** en 7.1.12 y 8.0.4 hay interruptores independientes y opcionales. Desactivan integraciones concretas (notificaciones FCM, acceso nativo de Google, compras Google Play, escáner y/o Analytics), no todas las conexiones Google. Por defecto los interruptores para desactivar estas integraciones no están marcados.
- **Mapa ligero:** solo el perfil 7.1.12 permite eliminar los edificios 3D decorativos de los mapas estándar incluidos. ABRP 8.0.4 dispone de su propio ajuste de detalle reducido.

![ABRP en la pantalla BYD](docs/images/abrp-home.png)

![Navegación ABRP](docs/images/abrp-navigation.png)

### Voces de navegación en español: dos métodos comprobados

**Prueba real (29/12/2026): BYD Dolphin, DiLink 3.0 / Android 10, ABRP 8.0.4 (6166), parcheador 2.2-gerok.2.** Se ha confirmado que funcionan tanto BYD Cerence como Google TTS con voz en castellano.

| Opción al parchear ABRP | Cerence | Google TTS |
| --- | --- | --- |
| Enviar el SOC del BYD directamente | Activada | Activada |
| Usar voces nativas BYD Cerence | Activada | **Desactivada** |
| Idioma Cerence | Español (España) | No aplica |
| Desactivar integraciones de Google Play Services | Activada si no se necesita el acceso nativo con Google | Activada si no se necesita el acceso nativo con Google |
| Desactivar Firebase Analytics | Activada | Activada |
| Registro técnico de 5 minutos | Solo si hay problemas | Solo si hay problemas |

Las dos opciones de Google se mantuvieron deshabilitadas en la prueba. No desactivan el motor de voz Google TTS del sistema, pero sí determinadas funciones de ABRP, como el acceso nativo con Google, las compras por Google Play y las notificaciones FCM. No alteran los derechos de cuenta.

#### Método A: voces nativas BYD Cerence (sin instalar un motor adicional)

1. Usa la versión [2.2-gerok.2](https://github.com/gerok1984/BYD-Multi-Patcher/releases/tag/v2.2-gerok.2) o posterior compatible.
2. Selecciona el APKM original de ABRP 8.0.4 (6166).
3. Activa **Usar voces nativas BYD Cerence en ABRP** y selecciona Español (España).
4. Parchea e instala ABRP. Si Android solicita permiso para leer el almacenamiento, concédelo.
5. Comprueba que aparece BYD Cerence en el selector de voz de ABRP y que las indicaciones suenan en castellano.

En este vehículo, la incidencia de inicialización presente en 8.0.4 quedó resuelta al añadir el permiso de lectura en el manifiesto y solicitarlo antes de inicializar Cerence. ABRP indica una calidad de voz baja; el puente anuncia `Voice.QUALITY_NORMAL`, una clasificación que no mide la calidad acústica real.

#### Método B: Google TTS (motor de voz predeterminado de Android)

1. Instala [Morphe MicroG 8.0.0 (ARM64)](https://github.com/MorpheApp/MicroG-RE/releases/tag/8.0.0) si no lo tienes ya instalado. Si tu instalación de Google Maps utiliza esa misma versión, consérvala.
2. Instala [Google TTS para MicroG, versión r2 ARM64](https://github.com/fangkampanat/google-tts-microg/releases/tag/v20260817.01_p0.966249458-r2), del proyecto de fangkampanat. El APK se descarga desde sus Releases.
3. Abre Google TTS y descarga una voz en español. Reproduce una muestra para comprobar que está disponible. Si una descarga permanece bloqueada, no des por hecho que se ha instalado: inicialmente hubo dificultades para descargar idiomas distintos del inglés, pero finalmente se consiguió utilizar una voz española. No se ha documentado una solución reproducible para ese bloqueo.
4. En BYD, permite el inicio automático de Google TTS y Morphe MicroG: en **Disable Autostart**, deja sus interruptores desmarcados (gris).
5. Con el vehículo estacionado y ADB autorizado, ejecuta:

```bash
adb shell settings put secure tts_default_synth com.google.android.tts
adb shell dumpsys deviceidle whitelist +com.google.android.tts
```

El primer comando selecciona Google TTS como motor predeterminado; el segundo excluye el motor de la optimización energética Doze. Puedes consultar el motor seleccionado con:

```bash
adb shell settings get secure tts_default_synth
```

Si utilizas Bugjaeger en la consola Shell, omite el prefijo `adb shell`.

6. Parchea de nuevo ABRP desde su APKM original **con Cerence desactivado** e instálalo.
7. **Reinicia el sistema multimedia del BYD.** En la prueba real, ABRP no detectó Google TTS hasta reiniciar el sistema.
8. Abre y prueba ABRP con el vehículo estacionado: debe utilizar el motor estándar de Android con la voz española instalada.

No es necesario habilitar las integraciones de Google Play Services ni Firebase Analytics de ABRP para usar este motor. Google TTS es una aplicación independiente; no se incluye en el APK del parcheador.

**Alcance de la comprobación:** los dos métodos han funcionado en ABRP 8.0.4 en el Dolphin probado. No se garantiza el mismo resultado en otros modelos, firmwares o ABRP 8.0.5, que sigue siendo experimental.

#### Diagnóstico si falla el sonido

- Comprueba que el modo Cerence corresponde al motor elegido y que los permisos están concedidos.
- En Google TTS, comprueba la muestra de voz, el motor predeterminado, el inicio automático y que hayas reiniciado el sistema multimedia.
- En Cerence, activa temporalmente el registro técnico de 5 minutos al parchear. Se guarda en `Downloads/BYD-Multi-Patcher/`. También puedes buscar errores con `adb logcat -s BYD-ABRP-TTS` si tienes ADB autorizado.
- Indica modelo, firmware, versión de ABRP, motor y opciones de parche seleccionadas. Revisa los registros antes de compartirlos y no publiques datos personales.

[Documentación técnica del perfil 8.0.4](tests/abrp/HERMES804.md) · [Cerence multilingüe](docs/ABRP_CERENCE_MULTILINGUAL.md) · [Proyecto Google TTS para MicroG](https://github.com/fangkampanat/google-tts-microg)

## Spotify

- **9.1:** diseño panorámico, escala del 100–150% (115% por defecto), reproductor a izquierda o derecha, perfil de rendimiento opcional.
- **8.9:** recomendada para hardware más lento; tamaño de letra ajustable, panel lateral a izquierda o derecha y adaptación horizontal.
- Ambas versiones: nombre y aspecto del icono personalizables, distintivo + opcional, recuperación de reproducción y pista en el cuadro de instrumentos cuando es compatible.

![Spotify 9.1](docs/images/spotify-9.1.png)

## Waze

Ajustes de mapa, velocímetro, panel de instrucciones, posición de controles y tamaño del cajón inferior. Incluye ajustes para vehículos eléctricos (CCS2) y retirada opcional de controles de audio o micrófono. La versión 5.25.5.0 emplea GPS de Android y admite una opción de compatibilidad sin determinadas integraciones de Google Play Services; consulta [GPS nativo](docs/WAZE_NATIVE_LOCATION.md) y [compatibilidad Google](docs/WAZE_GOOGLE_COMPATIBILITY.md).

![Waze en BYD](docs/images/waze-map.png)

## Compilación y versiones

La edición 2.2-gerok.2 es una compilación Android de la rama [`gerok/v2.2-experimental`](https://github.com/gerok1984/BYD-Multi-Patcher/tree/gerok/v2.2-experimental), firmada con una clave Gerok persistente. Se han verificado compilación, firma v2/v3 e integridad del APK. No es una release oficial de AR-D-R, Kiroha ni BYD. Para compilaciones posteriores se necesita mantener la misma clave para actualizar sin desinstalar.

Para compilar la versión aquí descrita, cambia primero a la rama `gerok/v2.2-experimental`. Compilar Android: JDK 17 y SDK Android plataforma 35 / build-tools. Configura `ANDROID_HOME` o `local.properties`. El repositorio incluye una configuración de JVM de Gradle que solicita JDK 25; con JDK 17 disponible, puede ajustarse la selección de JVM localmente.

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
- Perfil ABRP 8.0.5: [dpatrongomez](https://github.com/AR-D-R/BYD-Multi-Patcher/pull/17).
- Google TTS para MicroG (proyecto independiente): [fangkampanat](https://github.com/fangkampanat/google-tts-microg).
- Esta edición: compilación Android, documentación en español, corrección Cerence y pruebas comunitarias.
- Licencia del parcheador: [MIT](LICENSE). Se conservan el código, el historial y los [avisos de terceros](THIRD_PARTY_NOTICES.md).

No es un producto oficial de BYD, Spotify, Waze, Rivian o ABRP. Las aplicaciones y marcas pertenecen a sus titulares. No se distribuyen los APKM originales ni las aplicaciones parcheadas; el usuario debe aportar los paquetes compatibles. Usa bajo tu responsabilidad, respeta las condiciones de cada aplicación y realiza las pruebas con el vehículo estacionado.
