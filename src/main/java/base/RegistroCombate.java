package base;

public class RegistroCombate extends DocumentoRegistro {
    private final String cazador;
    private final String jefe;
    private final int rondas;
    private final boolean victoria;

    public RegistroCombate(String identificador, String cazador, String jefe, int rondas, boolean victoria) {
        super(identificador);
        this.cazador = cazador;
        this.jefe = jefe;
        this.rondas = rondas;
        this.victoria = victoria;
    }

    @Override
    public String obtenerResumenPrincipal() {
        return "Combate " + obtenerIdentificador() + ": " + cazador + " contra " + jefe
                + " en " + rondas + " rondas. Resultado: " + (victoria ? "victoria" : "derrota") + ".";
    }
}
