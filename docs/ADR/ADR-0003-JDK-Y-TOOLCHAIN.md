# ADR-0003: Entorno de Java (JDK) para Gradle

*   **Estado:** Aprobado
*   **Fecha:** 2026-11-29
*   **Contexto:** La terminal de Codespaces tiene OpenJDK 25 instalado. Las versiones actuales del Android Gradle Plugin (AGP) no son 100% compatibles con la versión 25 y requieren JDK 17 o 21.
*   **Decisión:** Configurar el proyecto Gradle para usar explícitamente JDK 21.
*   **Razón:** Evitar fallos de compilación impredecibles por usar una versión de Java para la que las herramientas de Android aún no están preparadas.
