# Gerok 2.2 — desarrollo experimental

- Se mantienen los cinco perfiles ABRP: 7.1.7, 7.1.8, 7.1.12, 8.0.4 y 8.0.5.
- Perfil 8.0.5 adaptado de [dpatrongomez #17](https://github.com/AR-D-R/BYD-Multi-Patcher/pull/17), MIT. Se conserva la validación del SHA-256 completo del APK base 8.0.5 (6179), y el hook ABI 8.0.4 porque la contribución informa que los DEX son idénticos. No se han portado los parches Google de Hermes 8.0.4 a 8.0.5: los desplazamientos no son intercambiables.
- Cerence: español (España) por defecto en nuevas configuraciones; se conservan las preferencias del usuario. Acepta setters nativos que devuelven void y sigue rechazando respuestas booleanas falsas.
- Diagnóstico: etiqueta logcat BYD-ABRP-TTS, eventos breves de inicialización y catálogo sin texto de navegación ni credenciales. El registro opcional de arranque incorpora estados fijos del hook TTS y disponibilidad SOC (sin porcentaje ni ID), y si el proveedor GPS está habilitado (sin coordenadas).
- Permiso de solicitud de desinstalación para el diálogo Android de cambio de versión.
- Traducción de los controles y textos principales de Android.
- Compilación automatizada con GitHub Actions. Los APK debug no son de producción.

## Pendiente antes de uso estable

No se ha probado aún el APKM original 8.0.5 en este entorno ni el TTS en el vehículo. Probar estacionado: inicio, orientación, GPS, SOC, lista de voces, voz en español, recuperación tras reinicio y actualización desde 8.0.4.

La [PR #15 de kingofiron159-svg](https://github.com/AR-D-R/BYD-Multi-Patcher/pull/15) implementa caché de respuestas de inicio para 7.1.7, incluida la respuesta OAuth /token. No se activa sin una revisión de almacenamiento, caducidad, aislamiento entre cuentas y compatibilidad ABI en versiones 8.x. No se deben simular autenticación o permisos. La navegación libre y la instalación simultánea ABRP2 quedan como tareas separadas; no existe un parche completo verificado en los forks inspeccionados.

**Firma:** la clave debug de esta compilación no coincide con la publicada en 2.1. No desinstales el parcheador anterior sin conservar los datos y la clave usada para las apps parcheadas.

## Corrección de permiso para Cerence (28/12/2026)

Una prueba real de ABRP 8.0.4 en DiLink Android 10 mostró `TTS_INIT` y `TTS_FAILED` separados por unos 30 segundos, y SOC disponible. El manifiesto de ese APKM no declaraba `READ_EXTERNAL_STORAGE`; `WRITE_EXTERNAL_STORAGE` estaba limitado a API 28. Se añade y verifica la declaración de lectura solo al activar Cerence, se solicita únicamente lectura y se registran estados de permiso. Incluido en 2.2-gerok.2; requiere validar en el vehículo. No se incluye el APKM de prueba ni su registro privado.
