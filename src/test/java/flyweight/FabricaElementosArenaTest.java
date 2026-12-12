package flyweight;

import fabrica.FabricaElementosArena;
import contexto.InstanciaElemento;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

class FabricaElementosArenaTest {
    @Test
    void reutilizaCuatroTiposEnVeinticuatroUbicaciones() {
        FabricaElementosArena fabrica = new FabricaElementosArena();
        String[] tipos = {"Pilar", "Antorcha", "Runa", "Pinchos"};
        List<InstanciaElemento> ubicaciones = new ArrayList<>();

        for (int indice = 0; indice < 24; indice++) {
            ElementoArena tipo = fabrica.obtener(tipos[indice % tipos.length]);
            ubicaciones.add(new InstanciaElemento(tipo, indice, indice * 2, indice % 2 == 0));
        }

        assertEquals(4, fabrica.obtenerConteoInstanciasUnicas());
        assertEquals(24, ubicaciones.size());
        assertEquals(20, fabrica.obtenerReferenciasReutilizadas());
        assertSame(fabrica.obtener("Pilar"), ubicaciones.get(0).obtenerTipoCompartido());
    }

    @Test
    void conservaEstadoExtrinsecoEnCadaContexto() {
        FabricaElementosArena fabrica = new FabricaElementosArena();
        ElementoArena runa = fabrica.obtener("Runa");
        InstanciaElemento primera = new InstanciaElemento(runa, 8, 12, true);
        InstanciaElemento segunda = new InstanciaElemento(runa, 40, 55, false);

        assertSame(runa, primera.obtenerTipoCompartido());
        assertSame(runa, segunda.obtenerTipoCompartido());
        assertEquals(8, primera.obtenerX());
        assertEquals(55, segunda.obtenerY());
        assertEquals(true, primera.estaActivo());
        assertEquals(false, segunda.estaActivo());
    }
}
