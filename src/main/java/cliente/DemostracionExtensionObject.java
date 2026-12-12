package cliente;

import base.ExpedienteJefe;
import base.RegistroCombate;
import extensiones.DocumentoSistema;
import extensiones.Exportable;
import extensiones.Imprimible;
import extensiones.InformeRecompensa;

import java.util.Optional;

public class DemostracionExtensionObject {
    public void ejecutar() {
        System.out.println("\n=== CASO DE USO: EXTENSION OBJECT ===");

        ExpedienteJefe expediente = new ExpedienteJefe("Dragón del Último Amanecer", 190);
        expediente.registrarExtension(Exportable.class,
                new DocumentoSistema(expediente.obtenerResumenPrincipal()));

        System.out.println(expediente.obtenerResumenPrincipal());
        Optional<Exportable> exportable = expediente.obtenerExtension(Exportable.class);
        exportable.ifPresentOrElse(
                capacidad -> System.out.println("Extensión disponible: " + capacidad.exportar()),
                () -> System.out.println("Extensión Exportable no disponible."));

        Optional<Imprimible> imprimible = expediente.obtenerExtension(Imprimible.class);
        imprimible.ifPresentOrElse(
                capacidad -> capacidad.imprimirEnConsola(),
                () -> System.out.println("Extensión Imprimible no disponible en este objeto."));

        RegistroCombate registro = new RegistroCombate("R-001", "Cazador Demo", "Centinela de Hierro", 6, true);
        registro.registrarExtension(Exportable.class,
                new InformeRecompensa("Premio: 120 orbes y llave del siguiente jefe."));
        registro.registrarExtension(Imprimible.class,
                new InformeRecompensa("Ronda final superada sin perder la última poción."));

        System.out.println("\n" + registro.obtenerResumenPrincipal());
        registro.obtenerExtension(Exportable.class).ifPresent(
                capacidad -> System.out.println("Registro exportado: " + capacidad.exportar()));
        registro.obtenerExtension(Imprimible.class).ifPresent(
                capacidad -> capacidad.imprimirEnConsola());
    }
}
