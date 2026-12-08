package ies.puerto.es.mision9;

import java.util.Objects;
import java.util.UUID;

/**
 * @author RhazarDev
 * @version 1.0.1
 */
public final class MarcadorArcade {
    private final String id;
    private int puntos;

    public MarcadorArcade() {
        this(UUID.randomUUID().toString());
    }

    public MarcadorArcade(String id) {
        this(id, 0);
    }

    public MarcadorArcade(String id, int puntos) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id no puede ser nulo o vacío");
        }
        this.id = id.trim();
        if (puntos < 0) {
            throw new IllegalArgumentException("Los puntos no pueden ser negativos");
        }
        this.puntos = puntos;
    }

    public static int calcularPremio(int gemas, int segundosRestantes) {
        if (gemas < 0) {
            throw new IllegalArgumentException("Las gemas no pueden ser negativas");
        }
        if (segundosRestantes < 0) {
            throw new IllegalArgumentException("Los segundos restantes no pueden ser negativos");
        }
        return gemas * 10 + segundosRestantes * 2;
    }

    public void sumarPuntos(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException("La cantidad no puede ser negativa");
        }
        puntos += cantidad;
    }

    public int getPuntos() {
        return puntos;
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        MarcadorArcade that = (MarcadorArcade) otro;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "MarcadorArcade | id=" + id + " | puntos=" + puntos;
    }
}
