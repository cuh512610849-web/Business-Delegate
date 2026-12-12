package flyweight;

public final class TipoElementoArena implements ElementoArena {
    private final String tipo;
    private final String simbolo;
    private final String color;
    private final int pesoBase;
    private final String comportamientoBase;

    public TipoElementoArena(String tipo, String simbolo, String color,
                             int pesoBase, String comportamientoBase) {
        this.tipo = tipo;
        this.simbolo = simbolo;
        this.color = color;
        this.pesoBase = pesoBase;
        this.comportamientoBase = comportamientoBase;
    }

    @Override
    public void renderizar(int x, int y, boolean activo) {
        String estado = activo ? "ACTIVO" : "QUIETO";
        System.out.printf("[%s %s %s@(%d,%d) %s]%n",
                color, simbolo, tipo, x, y, estado);
    }

    @Override
    public String obtenerTipo() {
        return tipo;
    }

    @Override
    public String obtenerSimbolo() {
        return simbolo;
    }

    @Override
    public String obtenerColor() {
        return color;
    }

    @Override
    public int obtenerPesoBase() {
        return pesoBase;
    }

    @Override
    public String obtenerComportamientoBase() {
        return comportamientoBase;
    }
}
