package flyweight;

public interface ElementoArena {
    void renderizar(int x, int y, boolean activo);
    String obtenerTipo();
    String obtenerSimbolo();
    String obtenerColor();
    int obtenerPesoBase();
    String obtenerComportamientoBase();
}
