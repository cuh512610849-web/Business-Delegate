package roles;

import juego.Cazador;

public class RolAlquimista implements Rol {
    @Override
    public String obtenerNombre() {
        return "Alquimista";
    }

    public boolean prepararPocion(Cazador cazador) {
        return cazador.usarPocion();
    }
}
