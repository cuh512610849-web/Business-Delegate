package notificaciones.abstraccion;

import notificaciones.implementacion.CanalNotificacion;

public class NotificacionBasica extends Notificacion {
    public NotificacionBasica(CanalNotificacion canal) {
        super(canal);
    }

    @Override
    public void enviar(String contenido) {
        canal.enviar("INFORMATIVA: " + contenido);
    }
}
