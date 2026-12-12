package notificaciones.abstraccion;

import notificaciones.implementacion.CanalNotificacion;

public class NotificacionUrgente extends Notificacion {
    public NotificacionUrgente(CanalNotificacion canal) {
        super(canal);
    }

    @Override
    public void enviar(String contenido) {
        canal.enviar("!!! ALERTA URGENTE !!! " + contenido);
    }
}
