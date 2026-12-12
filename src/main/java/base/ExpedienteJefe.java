package base;

public class ExpedienteJefe extends DocumentoRegistro {
    private final String nombreJefe;
    private final int vidaInicial;

    public ExpedienteJefe(String nombreJefe, int vidaInicial) {
        super("EXP-" + nombreJefe.toUpperCase().replace(" ", "-"));
        this.nombreJefe = nombreJefe;
        this.vidaInicial = vidaInicial;
    }

    public String obtenerNombreJefe() {
        return nombreJefe;
    }

    @Override
    public String obtenerResumenPrincipal() {
        return "Expediente del jefe " + nombreJefe + " con vida inicial " + vidaInicial + ".";
    }
}
