package notificaciones.abstraccion;

import notificaciones.implementacion.CanalNotificacion;

public abstract class Notificacion {
    protected CanalNotificacion canal;

    protected Notificacion(CanalNotificacion canal) {
        this.canal = canal;
    }

    public void cambiarCanal(CanalNotificacion canal) {
        this.canal = canal;
    }

    public abstract void enviar(String contenido);
}
