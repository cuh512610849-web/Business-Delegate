package delegado;

import servicio.ServicioNegocioClasificacion;

public class LocalizadorServicioNegocio {
    private final ServicioNegocioClasificacion servicio;

    public LocalizadorServicioNegocio(ServicioNegocioClasificacion servicio) {
        this.servicio = servicio;
    }

    public ServicioNegocioClasificacion obtenerServicioClasificacion() {
        return servicio;
    }
}
