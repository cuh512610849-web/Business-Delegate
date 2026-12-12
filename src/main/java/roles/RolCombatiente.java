package roles;

import juego.Cazador;
import juego.Jefe;

public class RolCombatiente implements Rol {
    @Override
    public String obtenerNombre() {
        return "Combatiente";
    }

    public int ejecutarDuelo(Cazador cazador, Jefe jefe) {
        int dano = 32 + (cazador.obtenerEnergiaEspecial() / 10);
        jefe.recibirDanio(dano);
        cazador.agregarEnergiaEspecial(20);
        return dano;
    }
}
