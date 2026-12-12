package base;

public abstract class DocumentoRegistro extends ObjetoBaseExtensible {
    private final String identificador;

    protected DocumentoRegistro(String identificador) {
        this.identificador = identificador;
    }

    public String obtenerIdentificador() {
        return identificador;
    }

    public abstract String obtenerResumenPrincipal();
}
