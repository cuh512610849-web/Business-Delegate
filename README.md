# Role Object: Boss Rush

## Problema y caso de uso

El proyecto es un juego de consola Boss Rush totalmente jugable. El participante conserva su
identidad (`id` y `nombre`) y puede asumir varias responsabilidades durante la preparación y
el combate. Sin Role Object, habría que crear una jerarquía como `Combatiente`, `Estratega`,
`Alquimista` o combinaciones múltiples para representar cada capacidad.

El caso jugable permite asignar, consultar y retirar los roles `RolCombatiente`,
`RolEstratega` y `RolAlquimista` sobre la misma `Persona`. Los roles modifican el combate:
el Combatiente ejecuta un duelo contra el jefe, el Estratega analiza el patrón del jefe y el
Alquimista administra una poción. Todos se combinan sin cambiar la clase base.

## Patrón Role Object aplicado

- Entidad base: `entidad.Persona`, con identidad común y un registro de roles activos.
- Interfaz común: `roles.Rol`.
- Roles concretos: `RolCombatiente`, `RolEstratega` y `RolAlquimista`.
- Operaciones: `asignarRol`, `obtenerRol`, `tieneRol`, `obtenerRoles` y `quitarRol`.
- Cliente: `cliente.DemostracionRoleObject`, el menú principal y `juego.BossRush`.

Los roles se asignan sin crear subclases:

```java
Persona participante = new Persona("P-001", "Aren");
participante.asignarRol(new RolCombatiente());
participante.asignarRol(new RolEstratega());

participante.obtenerRol(RolCombatiente.class)
    .ifPresent(rol -> rol.ejecutarDuelo(cazador, jefe));

participante.quitarRol(RolEstratega.class);
```

## Diferencia con Strategy

**Role Object** asigna responsabilidades o facetas independientes a una entidad y conserva su
identidad mientras combina varias de ellas. Los roles pueden durar, agregarse o retirarse.

**Strategy** hace que una entidad pueda intercambiar un algoritmo para realizar una operación
particular. Cambia **cómo** se realiza una operación, pero no expresa varias responsabilidades
activas simultáneamente de la misma entidad.

## Mecánica conservada

- Recorrido completo Boss Rush: tres jefes, vida, energía, pociones y victoria o derrota.
- Flyweight para reutilizar elementos visuales del escenario.
- Bridge para comunicaciones básicas y urgentes.
- Extension Object para documentos y registros opcionales.

## Estructura

```text
src/main/java/
  entidad/       Persona y identidad común
  roles/         Rol e implementaciones concretas
  cliente/       Demostración directa de Role Object
  juego/         Cazador, Jefe y Boss Rush
  ui/            Entrada y menú principal
  base/          Mecánica de registros existente
  extensiones/   Extension Object existente
  flyweight/     Flyweight existente
  fabrica/       Fábrica de elementos del escenario
  contexto/      Contexto de elementos visuales
  notificaciones/Bridge existente
src/test/java/
docs/
  flujo_agentico.md
  uml/
    diagrama_clases_role_object.svg
    diagrama_secuencia_role_object.svg
pom.xml
README.md
```

## Requisitos

- JDK 17 o superior.
- Apache Maven 3.8 o superior.
- Consola compatible con entrada estándar.

## Compilar y ejecutar

Desde la raíz del proyecto:

```powershell
mvn clean test
mvn clean package
java -jar target\role-object-boss-rush-1.0.0.jar
```

La clase principal también puede ejecutarse con:

```powershell
java -cp target\role-object-boss-rush-1.0.0.jar ui.Principal
```

## Uso

En el menú principal:

1. Jugar Boss Rush.
2. Ver la demostración Flyweight.
3. Probar Bridge.
4. Ver la demostración Extension Object.
5. Ver la demostración directa de Role Object.

Durante el combate aparecen las acciones de ataque, poción, registro y gestión de roles:

- Consultar y gestionar roles permite añadir y retirar responsabilidades.
- Ejecutar operaciones activa simultáneamente los roles disponibles.
- Una entidad puede tener Combatiente, Estratega y Alquimista al mismo tiempo.
