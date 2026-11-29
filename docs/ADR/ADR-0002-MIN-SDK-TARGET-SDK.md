# ADR-0002: Versiones de SDK de Android

*   **Estado:** Aprobado (sujeto a validación final)
*   **Fecha:** 2026-11-29
*   **Contexto:** Necesitamos definir qué teléfonos podrán instalar la app y qué comportamiento del sistema se aplicará.
*   **Decisión:**
    *   `minSdk`: 26 (Android 8.0). Permite un alcance amplio y APIs modernas de Bluetooth.
    *   `compileSdk`: 36.
    *   `targetSdk`: 36. Requerido por Google Play para nuevas aplicaciones a partir del 31 de agosto de 2026.
*   **Razón:** Equilibrar compatibilidad con dispositivos antiguos (como el Redmi 9) y el cumplimiento de las políticas modernas de Google.
