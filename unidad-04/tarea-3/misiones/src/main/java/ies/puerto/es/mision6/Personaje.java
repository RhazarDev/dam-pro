package ies.puerto.es.mision6;

import java.util.Objects;
import java.util.UUID;

/**
 * @author RhazarDev
 * @version 1.0.1
 */
public final class Personaje {
    private final String id;
    private final String nombre;
    private int vida;
    private final int vidaMaxima;

    public Personaje() {
        this(UUID.randomUUID().toString());
    }

    public Personaje(String id) {
        this(id, "Personaje", 100, 100);
    }

    public Personaje(String id, String nombre, int vidaMaxima) {
        this(id, nombre, vidaMaxima, vidaMaxima);
    }

    public Personaje(String id, String nombre, int vida, int vidaMaxima) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id no puede ser nulo o vacío");
        }
        this.id = id.trim();
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede ser nulo o vacío");
        }
        this.nombre = nombre.trim();
        if (vidaMaxima <= 0) {
            throw new IllegalArgumentException("La vida máxima debe ser positiva");
        }
        this.vidaMaxima = vidaMaxima;
        if (vida < 0 || vida > vidaMaxima) {
            throw new IllegalArgumentException("La vida debe estar entre 0 y la vida máxima");
        }
        this.vida = vida;
    }

    public void recibirDanio(int puntos) {
        if (puntos <= 0) {
            throw new IllegalArgumentException("Los puntos de daño deben ser positivos");
        }
        vida = Math.max(0, vida - puntos);
    }

    public boolean curar(int puntos) {
        if (puntos <= 0) {
            throw new IllegalArgumentException("Los puntos de curación deben ser positivos");
        }
        if (vida == 0) {
            return false;
        }
        if (puntos > vidaMaxima - vida) {
            vida = vidaMaxima;
        } else {
            vida += puntos;
        }
        return true;
    }

    public int getVida() {
        return vida;
    }

    public boolean estaActivo() {
        return vida > 0;
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        Personaje that = (Personaje) otro;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Personaje | id=" + id + " | nombre=" + nombre + " | vida=" + vida + " | vidaMaxima=" + vidaMaxima;
    }
}
