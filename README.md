# Business Delegate: Boss Rush

## Problema y caso de uso

El proyecto es un juego de consola Boss Rush completamente jugable de principio a fin.
Conserva los patrones Role Object, Flyweight, Bridge y Extension Object existentes y añade
**Business Delegate** para comunicar al cliente con un servicio de clasificación simulado.

El caso de uso permite registrar la derrota de un jefe, consultar puntuaciones y validar una
marca oficial del cazador. Toda la comunicación pasa por `DelegadoNegocioClasificacion`.
La implementación local puede operar con éxito, quedar indisponible o simular una falla.
Esto permite demostrar una respuesta correcta y un error controlado sin red real, credenciales
ni dependencias externas.

## Patrón Business Delegate aplicado

- **Cliente:** `juego.BossRush` y `ui.Principal`.
- **Business Delegate:** `delegado.DelegadoNegocioClasificacion`.
- **Localizador:** `delegado.LocalizadorServicioNegocio`.
- **Contrato de negocio:** `servicio.ServicioNegocioClasificacion`.
- **Implementación simulada:** `simulacion.ServicioClasificacionSimulado`.
- **Resultado traducido:** `DelegadoNegocioClasificacion.ResultadoDelDelegado`.

El cliente nunca obtiene ni invoca directamente la implementación simulada. El delegado:

1. Obtiene el servicio mediante el localizador.
2. Traduce las operaciones de juego al contrato de negocio.
3. Ejecuta hasta un reintento configurable.
4. Convierte excepciones técnicas e indisponibilidad en resultados controlados.
5. Mantiene al juego activo aunque el servicio falle.

### Riesgo de responsabilidades excesivas

El delegado no debe contener reglas de combate, cálculos de puntuación del juego o lógica visual.
Si empieza a evaluar jefes, gestionar menú o transformar modelos de presentación, concentra
demasiadas responsabilidades y pierde la separación del patrón. Los métodos deben mantenerse
orientados al acceso al servicio y traducción de fallos.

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
  servicio/      Contrato de negocio común
  simulacion/    Servicio remoto localmente simulado
  delegado/      Business Delegate y localizador
src/test/java/
docs/
  flujo_agentico.md
  uml/
    diagrama_clases_business_delegate.svg
    diagrama_secuencia_business_delegate.svg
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
java -jar target\business-delegate-boss-rush-1.0.0.jar
```

La clase principal también puede ejecutarse con:

```powershell
java -cp target\business-delegate-boss-rush-1.0.0.jar ui.Principal
```

## Uso

En el menú principal:

1. Jugar Boss Rush.
2. Ver la demostración Flyweight.
3. Probar Bridge.
4. Ver la demostración Extension Object.
5. Ver la demostración directa de Role Object.
6. Probar clasificación con respuesta exitosa y error controlado.
7. Salir.

Durante el combate aparecen las acciones de ataque, poción, registro y gestión de roles:

- Consultar y gestionar roles permite añadir y retirar responsabilidades.
- Ejecutar operaciones activa simultáneamente los roles disponibles.
- Una entidad puede tener Combatiente, Estratega y Alquimista al mismo tiempo.
- Registrar la victoria de cada jefe mediante el delegado en el servicio local.
- Consultar clasificación o cambiar el modo a disponible, indisponible o falla.
