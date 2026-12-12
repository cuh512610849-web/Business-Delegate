# Flujo agentico

## Objetivo

Integrar el patrón Role Object en el Boss Rush Java existente sin perder las mecánicas
jugables, Flyweight, Bridge y Extension Object.

## Entradas

- Repositorio Java existente y sus archivos de juego.
- Requisitos funcionales para Role Object.
- Solicitud de documentación, SVG y subida a un repositorio nuevo.

## Pasos seguidos

1. Inspección de `pom.xml`, menú principal, flujo de combate y clases existentes.
2. Identificación de `Cazador` como participante jugable que conserva una `Persona`.
3. Creación de la interfaz `Rol`, la entidad `Persona` y tres roles concretos.
4. Integración de asignación, consulta y retirada de roles en el combate.
5. Conservación de la lógica existente de jefes, arena, registros y notificaciones.
6. Actualización del README y creación de pruebas unitarias.
7. Generación de UML SVG y ejecución de compilación, pruebas y juego.
8. Preparación del repositorio nuevo con el nombre solicitado.

## Agentes y herramientas

- GitHub Copilot fue utilizado como asistente de programación dentro de VS Code.
- Las herramientas de edición aplicaron cambios precisos en archivos Java y documentación.
- Apache Maven valida compilación y pruebas.
- Java 17+ ejecuta el JAR del Boss Rush.
- Git prepara y publica el repositorio nuevo.

## Archivos creados o modificados

- Creados: `entidad/Persona.java`, `roles/Rol.java`, roles concretos y
  `cliente/DemostracionRoleObject.java`.
- Modificados: `juego/Cazador.java`, `juego/BossRush.java`, `juego/Jefe.java`,
  `ui/Principal.java`, `pom.xml` y `README.md`.
- Creados: los dos diagramas SVG bajo `docs/uml/`.
- Añadida documentación de validación y pruebas en el repositorio.

## Validación humana realizada

La revisión humana debe confirmar que:

- El programa inicia y muestra el menú principal.
- La partida avanza por los tres jefes sin errores.
- Una misma persona puede tener dos o más roles simultáneamente.
- Las operaciones de los roles producen resultados visibles.
- Los roles pueden añadirse, consultarse y retirarse.
- El jar compila y ejecuta desde la raíz.
- La documentación y los SVG contienen los elementos solicitados.
