package ies.puerto.es.mision3;

import java.util.Objects;
import java.util.UUID;

/**
 * @author RhazarDev
 * @version 1.0.1
 */
public final class PuertaSecreta {
    private final String id;
    private final String codigo;
    private boolean abierta;

    public PuertaSecreta() {
        this(UUID.randomUUID().toString());
    }

    public PuertaSecreta(String id) {
        this(id, "0000", false);
    }

    public PuertaSecreta(String id, String codigo) {
        this(id, codigo, false);
    }

    public PuertaSecreta(String id, String codigo, boolean abierta) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id no puede ser nulo o vacío");
        }
        this.id = id.trim();
        if (codigo == null || codigo.length() != 4) {
            throw new IllegalArgumentException("El código debe tener cuatro dígitos");
        }
        this.codigo = codigo;
        this.abierta = abierta;
    }

    public boolean intentarAbrir(String intento) {
        if (intento == null) {
            throw new IllegalArgumentException("El intento no puede ser nulo");
        }
        if (!codigo.equals(intento)) {
            return false;
        }
        abierta = true;
        return true;
    }

    public void cerrar() {
        abierta = false;
    }

    public boolean estaAbierta() {
        return abierta;
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        PuertaSecreta that = (PuertaSecreta) otro;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "PuertaSecreta | id=" + id + " | abierta=" + abierta;
    }
}
