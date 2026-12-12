package extensiones;

public class DocumentoSistema implements Exportable {
    private final String contenido;

    public DocumentoSistema(String contenido) {
        this.contenido = contenido;
    }

    @Override
    public String exportar() {
        return "[DOCUMENTO-SISTEMA] " + contenido;
    }
}
