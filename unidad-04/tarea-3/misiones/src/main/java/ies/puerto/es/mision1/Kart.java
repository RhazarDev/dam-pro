package ies.puerto.es.mision1;


import java.util.Locale;
import java.util.Objects;
import java.util.UUID;

/**
 * @author RhazarDev
 * @version 1.0.1
 */
public final class Kart {
    private final String id;
    private final String nombre;
    private int velocidad;
    private final int velocidadMaxima;

    public Kart() {
        this(UUID.randomUUID().toString());
    }

    public Kart(String id) {
        this(id, "Kart básico", 0, 80);
    }

    public Kart(String id, String nombre, int velocidadMaxima) {
        this(id, nombre, 0, velocidadMaxima);
    }

    public Kart(String id, String nombre, int velocidad, int velocidadMaxima) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id no puede ser nulo o vacío");
        }
        this.id = id.trim();
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede ser nulo o vacío");
        }
        this.nombre = nombre.trim();
        if (velocidadMaxima <= 0) {
            throw new IllegalArgumentException("La velocidad máxima debe ser positiva");
        }
        this.velocidadMaxima = velocidadMaxima;
        if (velocidad < 0 || velocidad > velocidadMaxima) {
            throw new IllegalArgumentException("La velocidad debe estar entre 0 y la velocidad máxima");
        }
        this.velocidad = velocidad;
    }

    public void acelerar(int incremento) {
        if (incremento <= 0) {
            throw new IllegalArgumentException("El incremento debe ser positivo");
        }
        if (incremento > velocidadMaxima - velocidad) {
            velocidad = velocidadMaxima;
        } else {
            velocidad += incremento;
        }
    }

    public int getVelocidad() {
        return velocidad;
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        Kart that = (Kart) otro;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Kart | id=" + id + " | nombre=" + nombre + " | velocidad=" + velocidad
                + " | velocidadMaxima=" + velocidadMaxima;
    }
}
