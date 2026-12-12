package base;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public abstract class ObjetoBaseExtensible {
    private final Map<Class<?>, Object> extensiones = new HashMap<>();

    public final <T> void registrarExtension(Class<T> tipo, T extension) {
        if (tipo == null || extension == null) {
            throw new IllegalArgumentException("El tipo y la extensión deben existir.");
        }
        extensiones.put(tipo, extension);
    }

    public final <T> Optional<T> obtenerExtension(Class<T> tipo) {
        if (tipo == null) {
            return Optional.empty();
        }
        Object extension = extensiones.get(tipo);
        return tipo.isInstance(extension) ? Optional.of(tipo.cast(extension)) : Optional.empty();
    }
}
