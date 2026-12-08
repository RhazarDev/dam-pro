package ies.puerto.es.mision2;

import java.util.Objects;
import java.util.UUID;

/**
 * @author RhazarDev
 * @version 1.0.1
 */
public final class Avatar {
    private final String id;
    private final String nombre;
    private int x;
    private int y;

    public Avatar() {
        this(UUID.randomUUID().toString());
    }

    public Avatar(String id) {
        this(id, "Avatar", 0, 0);
    }

    public Avatar(String id, String nombre, int x, int y) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id no puede ser nulo o vacío");
        }
        this.id = id.trim();
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede ser nulo o vacío");
        }
        this.nombre = nombre.trim();
        this.x = x;
        this.y = y;
    }

    public void mover(int desplazamientoX, int desplazamientoY) {
        x += desplazamientoX;
        y += desplazamientoY;
    }

    public boolean comparteCasillaCon(Avatar otro) {
        if (otro == null) {
            throw new IllegalArgumentException("El avatar no puede ser nulo");
        }
        return x == otro.x && y == otro.y;
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        Avatar that = (Avatar) otro;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Avatar | id=" + id + " | nombre=" + nombre + " | x=" + x + " | y=" + y;
    }
}
