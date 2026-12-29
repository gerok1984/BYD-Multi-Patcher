# BYD Multi Patcher 2.2 — notas técnicas

- Se mantienen los cinco perfiles ABRP: 7.1.7, 7.1.8, 7.1.12, 8.0.4 y 8.0.5.
- Perfil 8.0.5 adaptado de [dpatrongomez #17](https://github.com/AR-D-R/BYD-Multi-Patcher/pull/17), MIT. Se conserva la validación del SHA-256 completo del APK base 8.0.5 (6179), y el hook ABI 8.0.4 porque la contribución informa que los DEX son idénticos. Se incorpora también la prioridad de GPS en modos Balanced/Low de la última revisión de dpatrongomez, exclusivamente en 8.0.5 y con guardas de instrucciones. No se han portado los parches Google de Hermes 8.0.4 a 8.0.5: los desplazamientos no son intercambiables.
- Cerence: español (España) por defecto en nuevas configuraciones; se conservan las preferencias del usuario. Acepta setters nativos que devuelven void y sigue rechazando respuestas booleanas falsas.
- Diagnóstico: etiqueta logcat BYD-ABRP-TTS, eventos breves de inicialización y catálogo sin texto de navegación ni credenciales. El registro opcional de arranque incorpora estados fijos del hook TTS y disponibilidad SOC (sin porcentaje ni ID), y si el proveedor GPS está habilitado (sin coordenadas).
- Permiso de solicitud de desinstalación para el diálogo Android de cambio de versión.
- Traducción de los controles y textos principales de Android.
- Compilación automatizada con GitHub Actions. Los APK debug no son de producción.

## Validación en vehículo y tareas pendientes

ABRP 8.0.4: Cerence y Google TTS en castellano confirmados en un BYD Dolphin con DiLink Android 10 el 29/12/2026. ABRP 8.0.5 sigue sin validación en vehículo; quedan pendientes las pruebas de inicio, orientación, GPS, SOC, voz y actualización de ese perfil.

La [PR #15 de kingofiron159-svg](https://github.com/AR-D-R/BYD-Multi-Patcher/pull/15) implementa caché de respuestas de inicio para 7.1.7, incluida la respuesta OAuth /token. No se activa sin una revisión de almacenamiento, caducidad, aislamiento entre cuentas y compatibilidad ABI en versiones 8.x. No se deben simular autenticación o permisos. La navegación libre y la instalación simultánea ABRP2 quedan como tareas separadas; no existe un parche completo verificado en los forks inspeccionados.

**Firma:** 2.2-gerok.2 utiliza una clave persistente que no coincide con 2.1 ni 2.2-gerok.1. La versión 2.2.2 conserva esta clave. No desinstales el parcheador anterior sin conservar los datos y la clave usada para las apps parcheadas.

## Corrección de permiso para Cerence (28/12/2026)

Una prueba real de ABRP 8.0.4 en DiLink Android 10 mostró `TTS_INIT` y `TTS_FAILED` separados por unos 30 segundos, y SOC disponible. El manifiesto de ese APKM no declaraba `READ_EXTERNAL_STORAGE`; `WRITE_EXTERNAL_STORAGE` estaba limitado a API 28. Se añade y verifica la declaración de lectura solo al activar Cerence, se solicita únicamente lectura y se registran estados de permiso. Incluido en 2.2-gerok.2 y confirmado en el vehículo el 29/12/2026: Cerence aparece en ABRP y habla en castellano. No se incluye el APKM de prueba ni su registro privado.

## Prueba de Google TTS (29/12/2026)

También se ha confirmado Google TTS en español con Morphe MicroG 8.0.0 y Cerence desactivado en ABRP 8.0.4. Antes del reinicio se seleccionó `com.google.android.tts` con `settings put secure tts_default_synth` y se añadió a la whitelist de Doze con `dumpsys deviceidle whitelist +com.google.android.tts`. El reinicio de DiLink fue necesario para que ABRP detectase el motor. Las integraciones Google Play Services y Firebase Analytics de ABRP seguían deshabilitadas. Consulta el [procedimiento completo](../README.md#voces-de-navegación-en-español-dos-métodos-comprobados). No se ha confirmado la causa del bloqueo inicial al descargar voces no inglesas.
