package entidad;

import roles.Rol;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class Persona {
    private final String id;
    private final String nombre;
    private final Map<Class<? extends Rol>, Rol> roles;

    public Persona(String id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.roles = new LinkedHashMap<>();
    }

    public String obtenerId() {
        return id;
    }

    public String obtenerNombre() {
        return nombre;
    }

    public void asignarRol(Rol rol) {
        roles.put(rol.getClass(), rol);
    }

    public boolean quitarRol(Class<? extends Rol> tipoRol) {
        return roles.remove(tipoRol) != null;
    }

    public <T extends Rol> Optional<T> obtenerRol(Class<T> tipoRol) {
        Rol rol = roles.get(tipoRol);
        return rol == null ? Optional.empty() : Optional.of(tipoRol.cast(rol));
    }

    public boolean tieneRol(Class<? extends Rol> tipoRol) {
        return roles.containsKey(tipoRol);
    }

    public List<Rol> obtenerRoles() {
        return new ArrayList<>(roles.values());
    }
}
