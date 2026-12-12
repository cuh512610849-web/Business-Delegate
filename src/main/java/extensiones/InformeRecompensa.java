package extensiones;

public class InformeRecompensa implements Exportable, Imprimible {
    private final String texto;

    public InformeRecompensa(String texto) {
        this.texto = texto;
    }

    @Override
    public String exportar() {
        return "[INFORME-DE-RECOMPENSA] " + texto;
    }

    @Override
    public void imprimirEnConsola() {
        System.out.println("Informe de recompensa: " + texto);
    }
}
