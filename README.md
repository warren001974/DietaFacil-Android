# Dieta Fácil Android

Versión de referencia: **1.0.2**. Herramienta de planificación de alimentación cotidiana, basada en recetas, alimentos y cantidades prácticas.

> **Copia local de preparación. No publicar ni redistribuir todavía.** Está pendiente el inventario de derechos de imágenes, catálogos y otros contenidos. La intención es ofrecer el código propio bajo MIT una vez confirmado su alcance; esta copia no concede licencias nuevas.

## Funciones

- Estimación de calorías y objetivos diarios para adultos.
- Planificación semanal por recetas o alimentos, ayuno y Keto.
- Configuración de suplementos y exclusiones.
- Biblioteca de menús, lista de compra e impresión.
- Funcionamiento local del motor nutricional.

## Compilación

Requisitos: Android Studio, JDK 17 compatible, SDK 36. Wrapper Gradle 8.11.1 y AGP 8.10.1. La primera compilación descarga dependencias.

1. Ejecuta `01_COMPILAR_APK.cmd` en Windows.
2. El APK de depuración aparece en `SALIDA/DietaFacil_1_0_2_PANELES_PRUEBAS.apk`.
3. Para actualizar una instalación anterior, se necesita la misma firma; no desinstales sin una copia de los menús.

Consulta `LEEME_PRIMERO.md`. Para las pruebas de navegación y del puente en Node.js, utiliza los scripts de `PRUEBAS/`.

## Código y datos

El código web y los catálogos se encuentran en `app/src/main/assets/www/` (catálogos exportados; SQLite maestro no incluido). No se han alterado los cálculos, las pantallas ni los datos nutricionales para preparar esta copia.

## Limitaciones

Valores estimados y orientativos: no sustituye la atención de profesionales sanitarios ni garantiza ausencia de alérgenos. Se mantienen los bloqueos conocidos en algunas configuraciones de Keto con suplementos sustitutivos. En Android quedan pendientes la validación real de PDF y del botón Atrás y el mecanismo de compartir directo.

## Colaboración y licencias

Consulta `CONTRIBUTING.md`, `CHANGELOG.md` y `docs/PUBLICACION_PENDIENTE.md`. No se aporta una licencia global ni se autoriza el uso de recursos de terceros sin comprobar las condiciones aplicables.
