# MALLA_LOCATE

Localizador familiar Android — Fase 1: localización directa entre dos teléfonos
mediante BLE (Bluetooth de bajo consumo) y Wi-Fi Direct, sin internet ni servidor.

> **Nombre provisional.** No es marca ni nombre de paquete definitivo. Ver D-001.

## Estado del proyecto

Fase 1 en preparación. Repositorio en arranque inicial. Base documental en creación.
El estado real se registra en `docs/PROJECT_STATUS.md`.

## Alcance de Fase 1

- Aplicación Android nativa: Kotlin + Jetpack Compose + Material 3.
- Modos PADRE e HIJO en una sola APK.
- Vinculación presencial por QR de un solo uso, con confirmación bilateral.
- Comunicación directa por BLE y Wi-Fi Direct; sin internet, sin cuenta, sin backend.
- Comandos autenticados START_ALARM / STOP_ALARM / ACK.
- Alarma audible y vibración configurables en el teléfono HIJO.
- Diagnóstico visible de permisos, radios, disponibilidad y batería.

## Fuera de alcance en Fase 1

Nodos Malla Messenger, GPS, mapas, H3, seguimiento de movimiento, backend, cuentas,
relay multisalto, UWB, balizas externas y cualquier forma de vigilancia encubierta.
Pertenecen a Fases 2 y 3 y no se implementan sin autorización explícita de Eduardo.

## Documentación

- `docs/PROJECT_STATUS.md` — bitácora append-only del estado real (fuente de verdad operativa).
- `docs/` — especificaciones, ADRs, modelo de seguridad, matriz de permisos y plan de pruebas
  (se irán creando con contenido real, no como archivos vacíos).

## Autoridad y roles

- Product Owner y autoridad final: **Eduardo**.
- Asistente de arquitectura, revisión crítica y continuidad: **ChatGPT**.
- Ingeniero principal de implementación previsto: **DeepSeek**.
- Entorno de trabajo: **GitHub Codespaces**, operación por terminal.
