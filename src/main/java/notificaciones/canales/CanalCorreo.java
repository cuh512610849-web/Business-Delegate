package notificaciones.canales;

import notificaciones.implementacion.CanalNotificacion;

public class CanalCorreo implements CanalNotificacion {
    private final String destinatario;

    public CanalCorreo(String destinatario) {
        this.destinatario = destinatario;
    }

    @Override
    public void enviar(String mensaje) {
        System.out.println("[Correo al gremio -> " + destinatario + "] " + mensaje);
    }
}
