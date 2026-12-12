package extensiones;

import base.ExpedienteJefe;
import base.RegistroCombate;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ObjetoBaseExtensibleTest {
    @Test
    void registraYConsultaExtensionesPorTipo() {
        ExpedienteJefe expediente = new ExpedienteJefe("Centinela de Hierro", 110);
        expediente.registrarExtension(Exportable.class,
                new DocumentoSistema(expediente.obtenerResumenPrincipal()));

        assertTrue(expediente.obtenerExtension(Exportable.class).isPresent());
        assertFalse(expediente.obtenerExtension(Imprimible.class).isPresent());
    }

    @Test
    void conservaElContratoPrincipalSinInflarLaClaseBase() {
        RegistroCombate registro = new RegistroCombate("COM-1", "Ada", "Jefe", 4, true);

        assertEquals("COM-1", registro.obtenerIdentificador());
        assertTrue(registro.obtenerResumenPrincipal().contains("victoria"));
    }

    @Test
    void permiteQueUnaExtensionImplementeMasDeUnaCapacidad() {
        InformeRecompensa informe = new InformeRecompensa("20 orbes");

        assertTrue(informe instanceof Exportable);
        assertTrue(informe instanceof Imprimible);
        assertTrue(informe.exportar().contains("20 orbes"));
    }
}
