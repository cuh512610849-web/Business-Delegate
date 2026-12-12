package delegado;

import org.junit.jupiter.api.Test;
import simulacion.ServicioClasificacionSimulado;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DelegadoNegocioClasificacionTest {
    @Test
    void devuelveRespuestaExitosaSinExponerLaImplementacionRemota() {
        ServicioClasificacionSimulado servicio =
                new ServicioClasificacionSimulado();
        DelegadoNegocioClasificacion delegado =
                new DelegadoNegocioClasificacion(
                        new LocalizadorServicioNegocio(servicio), 1);

        DelegadoNegocioClasificacion.ResultadoDelDelegado resultado =
                delegado.registrarDerrotaJefe(
                        "Ada", "Centinela de Hierro", 6, 900);

        assertTrue(resultado.exitoso());
        assertTrue(resultado.mensaje().contains("Clasificación"));
    }

    @Test
    void traduceIndisponibilidadAErrorControlado() {
        ServicioClasificacionSimulado servicio =
                new ServicioClasificacionSimulado();
        servicio.configurarModo(
                ServicioClasificacionSimulado.ModoServicio.INDISPONIBLE);
        DelegadoNegocioClasificacion delegado =
                new DelegadoNegocioClasificacion(
                        new LocalizadorServicioNegocio(servicio), 1);

        DelegadoNegocioClasificacion.ResultadoDelDelegado resultado =
                delegado.consultarClasificacion();

        assertFalse(resultado.exitoso());
        assertTrue(resultado.mensaje().contains("No fue posible"));
    }

    @Test
    void validaMarcaOficialCorrectamente() {
        ServicioClasificacionSimulado servicio =
                new ServicioClasificacionSimulado();
        DelegadoNegocioClasificacion delegado =
                new DelegadoNegocioClasificacion(
                        new LocalizadorServicioNegocio(servicio));

        DelegadoNegocioClasificacion.ResultadoDelDelegado valida =
                delegado.validarMarcaOficial("OFICIAL-CAZADOR-2026");
        DelegadoNegocioClasificacion.ResultadoDelDelegado invalida =
                delegado.validarMarcaOficial("FALSA");

        assertTrue(valida.exitoso());
        assertFalse(invalida.exitoso());
    }
}
