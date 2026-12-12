package roles;

import juego.Jefe;

public class RolEstratega implements Rol {
    @Override
    public String obtenerNombre() {
        return "Estratega";
    }

    public String analizarPatron(Jefe jefe) {
        if (jefe.obtenerVida() <= jefe.obtenerVidaInicial() / 4) {
            return "Patrón hostil crítico: evita el ataque definitivo y prepara una curación.";
        }
        if (jefe.obtenerVida() <= jefe.obtenerVidaInicial() / 2) {
            return "Patrón agresivo: conserva energía y usa una poción antes del próximo turno.";
        }
        return "Patrón estable: ataca ahora para acumular ventaja.";
    }
}
