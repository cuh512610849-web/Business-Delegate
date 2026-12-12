package simulacion;

import servicio.ExcepcionServicioNegocio;
import servicio.ServicioNegocioClasificacion;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class ServicioClasificacionSimulado implements ServicioNegocioClasificacion {
    private final List<EntradaClasificacion> entradas = new ArrayList<>();
    private ModoServicio modo = ModoServicio.DISPONIBLE;

    public enum ModoServicio {
        DISPONIBLE,
        INDISPONIBLE,
        FALLA
    }

    public void configurarModo(ModoServicio nuevoModo) {
        this.modo = nuevoModo;
    }

    public ModoServicio obtenerModo() {
        return modo;
    }

    @Override
    public ResultadoNegocio registrarDerrotaJefe(String nombreCazador, String nombreJefe,
                                                   int rondas, int puntuacion) {
        comprobarDisponibilidad();
        EntradaClasificacion entrada = new EntradaClasificacion(
                nombreCazador, nombreJefe, rondas, puntuacion);
        entradas.add(entrada);
        return new ResultadoNegocioImplementacion(
                true,
                "Clasificación actualizada: " + nombreCazador
                        + " derrotó a " + nombreJefe + ".",
                entrada);
    }

    @Override
    public ResultadoNegocio consultarClasificacion() {
        comprobarDisponibilidad();
        List<EntradaClasificacion> copia = entradas.stream()
                .sorted(Comparator.comparingInt(EntradaClasificacion::obtenerPuntuacion).reversed())
                .toList();
        return new ResultadoNegocioImplementacion(
                true, "Clasificación obtenida correctamente.", copia);
    }

    @Override
    public ResultadoNegocio validarMarcaOficial(String marca) {
        comprobarDisponibilidad();
        boolean valida = marca != null
                && marca.startsWith("OFICIAL-")
                && marca.length() >= 16;
        return new ResultadoNegocioImplementacion(
                valida,
                valida ? "Marca oficial válida." : "Marca oficial inválida.",
                valida);
    }

    private void comprobarDisponibilidad() {
        if (modo == ModoServicio.INDISPONIBLE) {
            throw new ExcepcionServicioNegocio(
                    "El servicio de clasificación no está disponible.");
        }
        if (modo == ModoServicio.FALLA) {
            throw new ExcepcionServicioNegocio(
                    "El servicio remoto simuló una falla interna.",
                    new IllegalStateException("Falla simulada local"));
        }
    }

    public record EntradaClasificacion(String nombreCazador, String nombreJefe,
                                       int rondas, int puntuacion) {
        public String obtenerNombreCazador() {
            return nombreCazador;
        }

        public int obtenerPuntuacion() {
            return puntuacion;
        }

        @Override
        public String toString() {
            return nombreCazador + " | " + nombreJefe
                    + " | " + rondas + " rondas | " + puntuacion + " puntos";
        }
    }

    public static class ResultadoNegocioImplementacion implements ResultadoNegocio {
        private final boolean exitoso;
        private final String mensaje;
        private final Object datos;

        public ResultadoNegocioImplementacion(boolean exitoso, String mensaje, Object datos) {
            this.exitoso = exitoso;
            this.mensaje = mensaje;
            this.datos = datos;
        }

        @Override
        public boolean fueExitoso() {
            return exitoso;
        }

        @Override
        public String obtenerMensaje() {
            return mensaje;
        }

        @Override
        public Object obtenerDatos() {
            return datos;
        }
    }
}
