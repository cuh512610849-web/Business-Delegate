package delegado;

import servicio.ExcepcionServicioNegocio;
import servicio.ServicioNegocioClasificacion;

import java.util.Optional;

public class DelegadoNegocioClasificacion {
    private final LocalizadorServicioNegocio localizador;
    private final int reintentos;

    public DelegadoNegocioClasificacion(LocalizadorServicioNegocio localizador) {
        this(localizador, 1);
    }

    public DelegadoNegocioClasificacion(LocalizadorServicioNegocio localizador, int reintentos) {
        this.localizador = localizador;
        this.reintentos = Math.max(0, reintentos);
    }

    public ResultadoDelDelegado registrarDerrotaJefe(String nombreCazador,
                                                       String nombreJefe,
                                                       int rondas,
                                                       int puntuacion) {
        return ejecutar(() -> localizador.obtenerServicioClasificacion()
                .registrarDerrotaJefe(nombreCazador, nombreJefe, rondas, puntuacion));
    }

    public ResultadoDelDelegado consultarClasificacion() {
        return ejecutar(() -> localizador.obtenerServicioClasificacion()
                .consultarClasificacion());
    }

    public ResultadoDelDelegado validarMarcaOficial(String marca) {
        return ejecutar(() -> localizador.obtenerServicioClasificacion()
                .validarMarcaOficial(marca));
    }

    private ResultadoDelDelegado ejecutar(OperacionServicio operacion) {
        int intentosRestantes = reintentos + 1;
        ExcepcionServicioNegocio ultimoError = null;

        while (intentosRestantes > 0) {
            try {
                ServicioNegocioClasificacion.ResultadoNegocio resultado =
                        operacion.ejecutar();
                if (!resultado.fueExitoso()) {
                    return ResultadoDelDelegado.error(resultado.obtenerMensaje(),
                            resultado.obtenerDatos());
                }
                return ResultadoDelDelegado.exito(resultado.obtenerMensaje(),
                        resultado.obtenerDatos());
            } catch (ExcepcionServicioNegocio error) {
                ultimoError = error;
            } catch (RuntimeException error) {
                ultimoError = new ExcepcionServicioNegocio(
                        "Error técnico controlado al consultar clasificación.", error);
            }
            intentosRestantes--;
        }

        return ResultadoDelDelegado.error(
                "No fue posible completar la operación: "
                        + Optional.ofNullable(ultimoError)
                        .map(Throwable::getMessage)
                        .orElse("servicio no disponible."),
                null);
    }

    @FunctionalInterface
    private interface OperacionServicio {
        ServicioNegocioClasificacion.ResultadoNegocio ejecutar();
    }

    public record ResultadoDelDelegado(boolean exitoso, String mensaje, Object datos) {
        public static ResultadoDelDelegado exito(String mensaje, Object datos) {
            return new ResultadoDelDelegado(true, mensaje, datos);
        }

        public static ResultadoDelDelegado error(String mensaje, Object datos) {
            return new ResultadoDelDelegado(false, mensaje, datos);
        }
    }
}
