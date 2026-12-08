package ies.puerto.es.mision4;

import java.util.Objects;
import java.util.UUID;

/**
 * @author RhazarDev
 * @version 1.0.1
 */
public final class RobotExplorador {
    private final String id;
    private int energia;
    private final int energiaMaxima;

    public RobotExplorador() {
        this(UUID.randomUUID().toString());
    }

    public RobotExplorador(String id) {
        this(id, 10, 10);
    }

    public RobotExplorador(String id, int energiaMaxima) {
        this(id, energiaMaxima, energiaMaxima);
    }

    public RobotExplorador(String id, int energia, int energiaMaxima) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id no puede ser nulo o vacío");
        }
        this.id = id.trim();
        if (energiaMaxima <= 0) {
            throw new IllegalArgumentException("La energía máxima debe ser positiva");
        }
        this.energiaMaxima = energiaMaxima;
        if (energia < 0 || energia > energiaMaxima) {
            throw new IllegalArgumentException("La energía debe estar entre 0 y la energía máxima");
        }
        this.energia = energia;
    }

    public boolean consumirEnergia(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser positiva");
        }
        if (cantidad > energia) {
            return false;
        }
        energia -= cantidad;
        return true;
    }

    public void recargar(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser positiva");
        }
        if (cantidad > energiaMaxima - energia) {
            energia = energiaMaxima;
        } else {
            energia += cantidad;
        }
    }

    public int getEnergia() {
        return energia;
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        RobotExplorador that = (RobotExplorador) otro;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "RobotExplorador | id=" + id + " | energia=" + energia + " | energiaMaxima=" + energiaMaxima;
    }
}
