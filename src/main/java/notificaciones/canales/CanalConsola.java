package notificaciones.canales;

import notificaciones.implementacion.CanalNotificacion;

public class CanalConsola implements CanalNotificacion {
    @Override
    public void enviar(String mensaje) {
        System.out.println("[Consola de batalla] " + mensaje);
    }
}
