package fabrica;

import flyweight.ElementoArena;
import flyweight.TipoElementoArena;

import java.util.LinkedHashMap;
import java.util.Map;

public class FabricaElementosArena {
    private final Map<String, ElementoArena> cache = new LinkedHashMap<>();
    private long referenciasReutilizadas;

    public ElementoArena obtener(String claveIntrinseca) {
        ElementoArena existente = cache.get(claveIntrinseca);
        if (existente != null) {
            referenciasReutilizadas++;
            return existente;
        }

        ElementoArena nuevo = crearTipo(claveIntrinseca);
        cache.put(claveIntrinseca, nuevo);
        return nuevo;
    }

    private ElementoArena crearTipo(String claveIntrinseca) {
        return switch (claveIntrinseca) {
            case "Pilar" -> new TipoElementoArena(
                    "Pilar", "|||", "GRIS", 24, "bloqueaMovimiento");
            case "Antorcha" -> new TipoElementoArena(
                    "Antorcha", "*", "FUEGO", 8, "proyectaCalor");
            case "Runa" -> new TipoElementoArena(
                    "Runa", "◇", "MAGENTA", 5, "emiteArcano");
            case "Pinchos" -> new TipoElementoArena(
                    "Pinchos", "/\\", "ROJO", 12, "infligeDano");
            default -> new TipoElementoArena(
                    claveIntrinseca, "?", "BLANCO", 1, "decoracion");
        };
    }

    public int obtenerConteoInstanciasUnicas() {
        return cache.size();
    }

    public long obtenerReferenciasReutilizadas() {
        return referenciasReutilizadas;
    }

    public boolean contiene(String claveIntrinseca) {
        return cache.containsKey(claveIntrinseca);
    }
}
