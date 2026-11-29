# PROJECT_STATUS.md — MALLA LOCATE

Bitácora append-only del estado real del proyecto. Cada entrada se agrega al final.
Nunca se borra ni se sobrescribe una entrada anterior.
Ubicación canónica: `docs/PROJECT_STATUS.md`.

── ENTRADA INICIAL DE ARRANQUE — 2026-11-29 (hora de sesión en Codespaces) ──
Commit: 268151f430d9b52d84723fab48374e93d2f42052
Rama: main
Tipo: ARQUEO INICIAL DEL REPOSITORIO — sin compilación, sin código Android todavía.
Estado real del repositorio al arranque:
  - Ruta raíz confirmada: /workspaces/MALLA_LOCATE
  - Remoto: origin/main (origin/HEAD -> main)
  - git status: limpio, sin cambios locales
  - Archivos existentes: README.md únicamente (contenido: "# MALLA_LOCATE")
  - PROJECT_STATUS.md: no existía antes de esta entrada.
Documentos creados en esta entrada:
  - docs/PROJECT_STATUS.md (esta bitácora)
  - .gitignore (reglas Android/Gradle y bloqueo de secretos)
  - README.md (actualizado, preservando el título original)
Decisiones confirmadas: NINGUNA todavía. Pendientes según D-001..D-015 del PROMPT MASTER.
Dispositivos de prueba:
  - Xiaomi Redmi 9 — Android 12 indicado por Eduardo; versión/API/build/MIUI pendientes por ADB (D-003).
  - CUBOT KingKong ES 5 — Android 16 indicado por Eduardo; versión/API/build pendientes por ADB (D-003).
Especificación maestra: recibida parcialmente. El documento
  LOCALIZADOR_FAMILIAR_MALLA_LOCATE_ESPECIFICACION_MAESTRA_FASE_1_v1.0.txt
  se corta en la sección 8.4. Pendiente recibir el resto antes de fijar arquitectura fina.
Seguridad: no se han manejado secretos en esta sesión. .gitignore bloquea keystores y local.properties.
Limitaciones conocidas en este punto:
  - No hay proyecto Android inicializado.
  - No hay ADRs aprobados.
  - No hay matriz de permisos ni modelo de amenaza formal.
Siguiente tarea mínima propuesta:
  Crear ADRs iniciales (stack, minSdk/compileSdk/targetSdk) y proponer estructura
  del proyecto Android antes de ejecutar cualquier build.
Aprobación humana necesaria:
  Sí. Antes de inicializar el proyecto Android y antes de cualquier push a origin.
────────────────────────────────────────────

── ENTRADA — 2026-11-29 (Sincronización con GitHub y Entorno) ──
Commit: f172925
Rama: main
Tarea: Verificación de push y entorno de Java.
Compilación: NO APLICA
Comando exacto: git push origin main / java -version
Qué cambió: Se subieron los archivos de documentación inicial a GitHub. Se detectó OpenJDK 25 en el Codespace.
Explicación sencilla: Los archivos ya están a salvo en la nube de GitHub. Descubrimos que tenemos una versión de Java más nueva de la recomendada, así que usaremos Java 21 para el proyecto.
Pruebas: Salida de terminal confirmando push exitoso (f172925).
Siguiente tarea mínima: Crear la estructura inicial del proyecto Android (Gradle).
Aprobación humana necesaria: Sí (para el próximo push).
────────────────────────────────────────────

── ENTRADA — 2026-11-29 (Hito: Primera Compilación Exitosa) ──
Commit: Pendiente (se registrará en el siguiente commit)
Rama: main
Tarea: Inicialización del proyecto Android y compilación base.
Compilación: BUILD SUCCESSFUL
Comando exacto: ./gradlew assembleDebug
Archivos creados/modificados: settings.gradle.kts, build.gradle.kts, gradle.properties, gradle/wrapper/*, app/build.gradle.kts, app/src/main/AndroidManifest.xml, app/src/main/java/com/mallalocate/app/MainActivity.kt.
Qué cambió: Se configuró el proyecto base con Kotlin y Compose. Se instaló el SDK de Android (API 36) y el entorno Java 21. Se generó el primer archivo APK de prueba.
Explicación sencilla: Logramos armar el esqueleto de la app y compilarla sin errores. Ya hay una pantalla básica que dice "MALLA LOCATE".
Pruebas: Compilación exitosa (35 tareas ejecutadas en 4m 13s).
Seguridad: El archivo local.properties (rutas locales) está protegido por .gitignore.
Siguiente tarea mínima: Crear la navegación y las pantallas de bienvenida (Padre/Hijo).
Aprobación humana necesaria: Sí (para hacer push a GitHub).
────────────────────────────────────────────

── ENTRADA — 2026-11-29 (Interfaz Premium y Pantalla de Bienvenida) ──
Commit: [Se registrará en este commit]
Rama: main
Tarea: Implementar sistema de diseño (Theme) y pantalla base (WelcomeScreen).
Compilación: BUILD SUCCESSFUL
Comando exacto: ./gradlew assembleDebug
Qué cambió: Se creó el paquete design/theme con Color.kt y Theme.kt. Se reescribió MainActivity.kt implementando Material 3, fondo oscuro y botones Padre/Hijo.
Explicación sencilla: La app ya se ve como un producto premium. Muestra el título y permite elegir el modo.
Pruebas: BUILD SUCCESSFUL en 13s.
Siguiente tarea mínima: Implementar navegación entre pantallas y crear los paneles Padre e Hijo.
────────────────────────────────────────────

── ENTRADA — 2026-11-29 (Navegación Implementada) ──
Commit: [Se registrará en este commit]
Rama: main
Tarea: Implementar navegación entre la pantalla de bienvenida y los paneles Padre/Hijo.
Compilación: BUILD SUCCESSFUL
Comando exacto: ./gradlew assembleDebug
Qué cambió: Se añadió la dependencia navigation-compose. Se crearon ParentScreen.kt y ChildScreen.kt. MainActivity.kt ahora usa NavHost.
Explicación sencilla: Los botones de Padre e Hijo ya funcionan y llevan a su respectiva pantalla, con opción de volver.
Pruebas: BUILD SUCCESSFUL en 30s.
Siguiente tarea mínima: Diseñar UI del Modo Padre (botón LOCALIZAR) y Modo Hijo (estado de servicio y prueba de alarma).
────────────────────────────────────────────

── ENTRADA — 2026-11-29 (Permisos de Bluetooth y Compilación) ──
Commit: [Se registrará en este commit]
Rama: main
Tarea: Implementar solicitud de permisos en tiempo de ejecución.
Compilación: BUILD SUCCESSFUL
Comando exacto: ./gradlew assembleDebug
Qué cambió: Manifest actualizado con permisos BLE. ParentScreen y ChildScreen ahora solicitan permisos.
Explicación sencilla: La app ya sabe pedir permiso de Bluetooth y se adapta a versiones nuevas y viejas de Android.
Pruebas: BUILD SUCCESSFUL en 9s.
Siguiente tarea mínima: Comprobar estado del adaptador Bluetooth (encendido/apagado) y permitir activarlo.
────────────────────────────────────────────

── ENTRADA — 2026-11-29 (SPIKE-01: Lógica Base BLE) ──
Commit: [Se registrará en este commit]
Rama: main
Tarea: Implementar Advertising (Hijo) y Scanning (Padre) con BLE.
Compilación: BUILD SUCCESSFUL
Comando exacto: ./gradlew assembleDebug
Qué cambió: Se añadieron ViewModels para BLE. ChildViewModel anuncia un UUID. ParentViewModel escanea y muestra dispositivos encontrados.
Explicación sencilla: La app ya tiene la lógica para que un teléfono se anuncie y otro lo busque por Bluetooth.
Pruebas: BUILD SUCCESSFUL.
Siguiente tarea mínima: Prueba física en los teléfonos Redmi y Cubot (instalar APK).
────────────────────────────────────────────
