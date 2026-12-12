package servicio;

public class ExcepcionServicioNegocio extends RuntimeException {
    public ExcepcionServicioNegocio(String mensaje) {
        super(mensaje);
    }

    public ExcepcionServicioNegocio(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
