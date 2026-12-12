package cliente;

import entidad.Persona;
import roles.RolAlquimista;
import roles.RolCombatiente;
import roles.RolEstratega;

public class DemostracionRoleObject {
    public void ejecutar() {
        Persona participante = new Persona("P-001", "Aren");
        participante.asignarRol(new RolCombatiente());
        participante.asignarRol(new RolEstratega());

        System.out.println("\n=== DEMOSTRACION DIRECTA DE ROLE OBJECT ===");
        System.out.println("Entidad: " + participante.obtenerId() + " - " + participante.obtenerNombre());
        participante.obtenerRoles().forEach(rol ->
                System.out.println("Rol activo: " + rol.obtenerNombre()));

        participante.obtenerRol(RolEstratega.class).ifPresent(rol ->
                System.out.println("Operación Estratega: patrón disponible para preparación táctica."));
        participante.obtenerRol(RolCombatiente.class).ifPresent(rol ->
                System.out.println("Operación Combatiente: técnica de duelo disponible."));

        participante.asignarRol(new RolAlquimista());
        System.out.println("Alquimista añadido. Roles activos: "
                + participante.obtenerRoles().stream()
                .map(rol -> rol.obtenerNombre())
                .reduce((a, b) -> a + ", " + b).orElse("ninguno"));
        participante.quitarRol(RolEstratega.class);
        System.out.println("Estratega retirado. Tiene Estratega: "
                + participante.tieneRol(RolEstratega.class));
    }
}
