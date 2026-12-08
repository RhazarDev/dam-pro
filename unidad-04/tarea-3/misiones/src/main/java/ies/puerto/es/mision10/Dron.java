package ies.puerto.es.mision10;

import java.util.Objects;
import java.util.UUID;

/**
 * @author RhazarDev
 * @version 1.0.1
 */
public final class Dron {
    private final String id;
    private final String alias;
    private int sector;
    private static int totalCreados;

    public Dron() {
        this(UUID.randomUUID().toString());
    }

    public Dron(String id) {
        this(id, "Dron", 0);
    }

    public Dron(String id, String alias) {
        this(id, alias, 0);
    }

    public Dron(String id, String alias, int sector) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id no puede ser nulo o vacío");
        }
        this.id = id.trim();
        if (alias == null || alias.isBlank()) {
            throw new IllegalArgumentException("El alias no puede ser nulo o vacío");
        }
        this.alias = alias.trim();
        if (sector < 0) {
            throw new IllegalArgumentException("El sector no puede ser negativo");
        }
        this.sector = sector;
        totalCreados++;
    }

    public void moverA(int sectorDestino) {
        if (sectorDestino < 0) {
            throw new IllegalArgumentException("El sector de destino no puede ser negativo");
        }
        sector = sectorDestino;
    }

    public int getSector() {
        return sector;
    }

    public static int getTotalCreados() {
        return totalCreados;
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        Dron that = (Dron) otro;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "Dron | id=" + id + " | alias=" + alias + " | sector=" + sector;
    }
}
