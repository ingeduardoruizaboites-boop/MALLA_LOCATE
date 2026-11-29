# ADR-0001: Uso de Kotlin y Android Nativo

*   **Estado:** Aprobado
*   **Fecha:** 2026-11-29
*   **Contexto:** Necesitamos construir una aplicación Android que haga uso intensivo de hardware (BLE, Wi-Fi Direct, alarmas). Se evaluaron alternativas multiplataforma (Flutter, React Native).
*   **Decisión:** Se usará Kotlin como lenguaje principal y Jetpack Compose para la interfaz gráfica (UI).
*   **Razón:** El acceso directo a las APIs de hardware de Android es crítico para el rendimiento y control de los radios. Las herramientas híbridas añaden capas innecesarias y limitan el acceso a APIs como `WifiP2pManager`.
