package servicio;

import java.util.List;

public interface ServicioNegocioClasificacion {
    ResultadoNegocio registrarDerrotaJefe(String nombreCazador, String nombreJefe,
                                           int rondas, int puntuacion);

    ResultadoNegocio consultarClasificacion();

    ResultadoNegocio validarMarcaOficial(String marca);

    interface ResultadoNegocio {
        boolean fueExitoso();
        String obtenerMensaje();
        Object obtenerDatos();
    }
}
