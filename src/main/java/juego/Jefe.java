package juego;

public class Jefe {
    private final String nombre;
    private int vida;
    private final int vidaInicial;
    private boolean faseCriticaAvisada;

    public Jefe(String nombre, int vida) {
        this.nombre = nombre;
        this.vida = vida;
        this.vidaInicial = vida;
        this.faseCriticaAvisada = false;
    }

    public String obtenerNombre() { return nombre; }
    public int obtenerVida() { return vida; }
    public int obtenerVidaInicial() { return vidaInicial; }
    public boolean estaVivo() { return vida > 0; }

    public void recibirDanio(int dano) {
        vida = Math.max(0, vida - dano);
    }

    public boolean pasoAFaseCritica() {
        if (!faseCriticaAvisada && vida <= vidaInicial / 2 && vida > 0) {
            faseCriticaAvisada = true;
            return true;
        }
        return false;
    }

    public int atacar() {
        if (vida <= vidaInicial / 2) {
            return 16;
        }
        return 10;
    }

    public boolean puedeUsarAtaqueDefinitivo() {
        return estaVivo() && vida <= vidaInicial / 4;
    }
}
