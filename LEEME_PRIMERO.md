# Dieta Fácil Android 1.0.2 — presentación visual sobre la base 1.0.1
27/12/2026. Candidata visual, no versión definitiva.

## Compilar
1. Descomprimir en una carpeta nueva. No reutilizar ni desinstalar las aplicaciones Android anteriores: este proyecto es independiente (`es.dietafacil.paneles`).
2. Tener Android Studio, JDK 17 compatible, Android SDK 36. Gradle wrapper 8.11.1 y AGP 8.10.1; la primera compilación requiere conexión para descargar dependencias.
3. Ejecutar `01_COMPILAR_APK.cmd`. Si no se encuentra el SDK, definir ANDROID_HOME o crear local.properties con sdk.dir (la ruta de tu equipo).
4. Instalar `SALIDA/DietaFacil_1_0_2_PANELES_PRUEBAS.apk`. Firma de depuración provisional; no distribuir como versión final.
5. Enviar el registro de compilación si falla.

## Prueba de aceptación
Primero comprobar el recorrido real Inicio y perfil → Objetivo diario → Configuración → Tipo de recetas / Ayuno / Keto → Mi semana. Menú superior ☰ conserva los ocho accesos del escritorio y añade acceso al paso Tipo de recetas cuando procede. Los paneles se apilan en vertical en móvil. Comprueba los controles con el teclado abierto. Generar un menú real, guardar, cerrar la app, recuperar el menú y abrir la compra. Probar también el selector de archivos JSON y el diálogo Android de impresión / Guardar como PDF. No probar con datos sensibles antes de confirmar la estabilidad.

## Alcance
20 HTML originales (10 pantallas, 10 ventanas auxiliares) y los diálogos del contenedor original. Las opciones adicionales que aparecieron en ilustraciones no se inventan. Se conserva el motor Windows 4.0.3 y su catálogo, no hay menús ficticios nuevos. La capa Android añade almacenamiento privado mediante AtomicFile y adaptador del protocolo nativo, impresión mediante PrintManager, importación y exportación JSON mediante selector Android. El diseño no se ha perfeccionado todavía. La opción de compartir directamente por WhatsApp queda pendiente, igual que la validación del PDF y de la interfaz real. Android 8 o posterior previsto, requiere WebView actualizado. No solicita INTERNET. No se usa el código de los prototipos Android previos; solo se reutilizan los ficheros estándar de Gradle wrapper.

## Estado de pruebas de la versión base 1.0.0
12 baterías de regresión Windows ejecutadas sobre los archivos adaptados, todas con código de salida 0; 7 verificaciones del puente Android simulado; 20 HTML conservan los 278 controles originales comprobados por firma estructural. 62 recursos coinciden byte a byte con Windows, incluidos los nueve JS de lógica compartida indicados en PRUEBAS/integridad_adaptacion.json. No se ha compilado ni ejecutado el APK, no hay SDK Android en este entorno. Chromium bloqueó la navegación local simulada por política del entorno. No se certifica el renderizado táctil, la persistencia nativa ni la impresión real. Incidencia Keto con suplementos sustitutivos aplazada, sin cambios. No se modifica la versión de escritorio.

## Actualización 1.0.1 — corrección de navegación
Instalar encima de 1.0.0 si se compiló con la misma clave de depuración; no desinstalar si Android rechaza la actualización. Se mantiene el identificador `es.dietafacil.paneles`, el archivo privado `biblioteca.json`, las claves de almacenamiento y el código nativo. Se aumenta versionCode a 2. 
- Se elimina el límite de altura de la barra y el carrusel horizontal heredado; menú vertical desplazable. La biblioteca permanece habilitada desde el arranque. Las acciones de semana, compra, guardar e imprimir requieren una dieta vigente; el acceso a Tipo de recetas se habilita cuando se ha alcanzado ese paso o recuperado una dieta compatible.
- Atrás cierra las ventanas de detalle dentro del panel y el menú antes de volver a Inicio. No se toca el motor ni los HTML originales.
- Revisar en el teléfono: abrir biblioteca desde Inicio sin generar, volver al asistente, avanzar hasta la semana, abrir el detalle de una comida y pulsar Atrás. Guardar y recuperar una dieta, cerrar la app y comprobar que la biblioteca sigue disponible. El diseño visual, PDF y WhatsApp siguen pendientes de validación o desarrollo.
- 11 pruebas de navegación Android en DOM simulado y 7 del transporte nativo simulado. Repetición de las pruebas de regresión incluidas en `PRUEBAS/REVISION_101`. 84 de 88 recursos web son byte a byte idénticos a la 1.0.0; solo cambian cuatro ficheros de navegación. El navegador local está bloqueado por política y no se ha compilado ni ejecutado el APK de esta revisión. La corrección visual necesita validación real.

## Continuidad
Fuente: DIETA_FACIL_WINDOWS_4_0_3_PARA_COMPILAR.zip, versión estable validada por el usuario. Referencia visual: Bocetos_Dieta_Facil_Android_paneles_Windows.html. Próximos pasos: compilar y validar paneles en teléfono, corregir incidencias funcionales, completar compartir PDF y modernizar diseño después de aprobar funcionalidad. No volver a los prototipos anteriores.

## Actualización 1.0.2 — presentación visual
Versión de diseño sobre 1.0.1, validada previamente por el usuario. Instalar encima con la misma firma (no desinstalar). versionCode 3, mismo applicationId. Cambios web exclusivamente en assets/android_paneles.css y assets/android_host.css; el resto de recursos, formularios, JavaScript, catálogos, fotografías y Java se conserva byte a byte. Se mantiene la navegación validada.
- Paleta marfil, verde bosque y salvia; tipografía de sistema y paneles verdes con menos sombras; controles táctiles principales de al menos 44 px CSS, separación, selección y foco más visibles.
- Resumen semanal, días, comidas, lista de compra, biblioteca, modales y transiciones armonizados. No cambia la estructura de pantallas ni la generación del menú.
- CSS acotado a pantalla para no modificar directamente el documento de impresión. Sin fuentes remotas ni imágenes nuevas.
- Pendiente de comprobación visual en Android real (anchuras estrechas, teclado, escalado de texto, estados seleccionados, desplazamiento de ventanas y contraste de títulos); no se ha compilado aquí. PDF nativo, botón Atrás real, compartir WhatsApp y limitaciones Keto conocidas continúan pendientes.
- Pruebas y comparación de archivos: PRUEBAS/REVISION_102.
