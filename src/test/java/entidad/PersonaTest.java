package entidad;

import org.junit.jupiter.api.Test;
import roles.RolAlquimista;
import roles.RolCombatiente;
import roles.RolEstratega;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PersonaTest {
    @Test
    void puedeCombinarConsultarQuitarRoles() {
        Persona persona = new Persona("P-1", "Aren");
        persona.asignarRol(new RolCombatiente());
        persona.asignarRol(new RolEstratega());
        persona.asignarRol(new RolAlquimista());

        assertEquals("Aren", persona.obtenerNombre());
        assertEquals(3, persona.obtenerRoles().size());
        assertTrue(persona.tieneRol(RolCombatiente.class));
        assertTrue(persona.obtenerRol(RolEstratega.class).isPresent());

        assertTrue(persona.quitarRol(RolEstratega.class));
        assertFalse(persona.tieneRol(RolEstratega.class));
    }
}
