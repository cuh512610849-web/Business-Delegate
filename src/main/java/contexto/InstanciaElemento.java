package contexto;

import flyweight.ElementoArena;

public final class InstanciaElemento {
    private final ElementoArena tipoCompartido;
    private final int x;
    private final int y;
    private boolean activo;

    public InstanciaElemento(ElementoArena tipoCompartido, int x, int y, boolean activo) {
        this.tipoCompartido = tipoCompartido;
        this.x = x;
        this.y = y;
        this.activo = activo;
    }

    public void renderizar() {
        tipoCompartido.renderizar(x, y, activo);
    }

    public void actualizar(boolean activo) {
        this.activo = activo;
    }

    public ElementoArena obtenerTipoCompartido() {
        return tipoCompartido;
    }

    public int obtenerX() {
        return x;
    }

    public int obtenerY() {
        return y;
    }

    public boolean estaActivo() {
        return activo;
    }
}
