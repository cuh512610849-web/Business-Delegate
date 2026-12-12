# Flujo agéntico

## Objetivo

Integrar el patrón **Business Delegate** en el juego Java Boss Rush existente sin alterar su
mecánica jugable y documentar el trabajo asistido.

## Entradas

- Requisitos funcionales para un servicio de clasificación local.
- Código Java existente con Boss Rush, Role Object, Flyweight, Bridge y Extension Object.
- Requisitos de Maven, README, pruebas y diagramas SVG.
- Solicitud de publicar el resultado en un repositorio completamente nuevo llamado
  `Business Delegate`.

## Pasos seguidos

1. Inspección de `pom.xml`, menú principal, combate, jefes y cazador.
2. Identificación de los puntos temáticos para puntuaciones y marcas oficiales.
3. Creación del contrato común `ServicioNegocioClasificacion`.
4. Creación de la implementación local configurable
   `ServicioClasificacionSimulado`.
5. Creación del localizador y del delegado con traducción de excepciones y reintentos.
6. Integración de acciones de clasificación en `BossRush` y `Principal`.
7. Conservación de la mecánica de combate, roles, arena, registro y notificaciones.
8. Creación de pruebas para éxito, indisponibilidad y validación.
9. Actualización de README y sustitución de los UML antiguos por los dos SVG requeridos.
10. Compilación, ejecución de pruebas y revisión del programa y documentación.
11. Preparación de Git y publicación en un repositorio nuevo.

## Agentes y herramientas utilizadas

- **GitHub Copilot**, dentro de VS Code/Copilot SDK, asistió en análisis, edición, pruebas,
  documentación y preparación de entrega.
- **Herramientas de archivo y modificación** aplicaron cambios precisos en Java y SVG.
- **Apache Maven** valida compilación y pruebas.
- **JDK 17** ejecuta el JAR del juego.
- **Git** prepara y publica el repositorio nuevo.
- **GitHub CLI**, si está disponible, crea el repositorio remoto; en caso contrario se utiliza
  la API o interfaz correspondiente según las credenciales del usuario.

## Archivos creados o modificados

### Código añadido

- `src/main/java/servicio/ServicioNegocioClasificacion.java`
- `src/main/java/servicio/ExcepcionServicioNegocio.java`
- `src/main/java/simulacion/ServicioClasificacionSimulado.java`
- `src/main/java/delegado/LocalizadorServicioNegocio.java`
- `src/main/java/delegado/DelegadoNegocioClasificacion.java`
- `src/test/java/delegado/DelegadoNegocioClasificacionTest.java`

### Código modificado

- `src/main/java/juego/BossRush.java`
- `src/main/java/ui/Principal.java`
- `pom.xml`
- `README.md`

### Documentación

- `docs/flujo_agentico.md`
- `docs/uml/diagrama_clases_business_delegate.svg`
- `docs/uml/diagrama_secuencia_business_delegate.svg`

## Validación humana realizada

La revisión humana confirma o debe confirmar antes de aceptar la entrega:

- El JAR inicia sin errores y muestra el menú principal.
- La opción de prueba de clasificación muestra una respuesta exitosa.
- La opción de indisponibilidad muestra un mensaje de error controlado.
- El juego continúa después de activar modo indisponible o falla.
- Cada victoria puede registrar puntaje y rondas mediante el delegado.
- Los tres jefes pueden vencerse sin errores no controlados.
- Las pruebas Maven finalizan con resultado exitoso.
- Los SVG contienen los roles solicitados y ambos flujos sin texto superpuesto.
- El repositorio remoto nuevo tiene el nombre exacto `Business Delegate`.
