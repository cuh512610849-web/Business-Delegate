package contexto;

import fabrica.FabricaElementosArena;
import flyweight.ElementoArena;

import java.util.ArrayList;
import java.util.List;

public class DemostracionFlyweight {
    public static void main(String[] args) {
        new DemostracionFlyweight().ejecutar();
    }

    public void ejecutar() {
        FabricaElementosArena fabrica = new FabricaElementosArena();
        String[] tipos = {"Pilar", "Antorcha", "Runa", "Pinchos"};
        List<InstanciaElemento> ubicaciones = new ArrayList<>();

        System.out.println("\n=== LLUVIA DE ELEMENTOS DEL JEFE ===");
        for (int indice = 0; indice < 24; indice++) {
            ElementoArena tipo = fabrica.obtener(tipos[indice % tipos.length]);
            ubicaciones.add(new InstanciaElemento(
                    tipo,
                    3 + (indice % 6) * 11,
                    2 + (indice / 6) * 4,
                    indice % 3 != 0));
        }

        for (InstanciaElemento instancia : ubicaciones) {
            instancia.renderizar();
        }

        ElementoArena primero = ubicaciones.get(0).obtenerTipoCompartido();
        ElementoArena antorcha = ubicaciones.get(1).obtenerTipoCompartido();
        ElementoArena runa = ubicaciones.get(2).obtenerTipoCompartido();
        ElementoArena mismoPilar = fabrica.obtener("Pilar");

        System.out.println("\nVerificación de reutilización:");
        System.out.println("Instancias únicas en caché: " + fabrica.obtenerConteoInstanciasUnicas());
        System.out.println("Referencias reutilizadas: " + fabrica.obtenerReferenciasReutilizadas());
        System.out.println("Ubicaciones renderizadas: " + ubicaciones.size());
        System.out.println("identityHashCode(Pilar 1): " + System.identityHashCode(primero));
        System.out.println("identityHashCode(Pilar 5): " + System.identityHashCode(mismoPilar));
        System.out.println("identityHashCode(Runa): " + System.identityHashCode(
                runa));
        System.out.println("Antorcha y Runa son distintas: "
                + (antorcha != runa));
        System.out.println("¿Pilar 1 y Pilar 5 son la misma instancia?: "
                + (primero == mismoPilar));
    }
}
