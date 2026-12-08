package ies.puerto.es.mision8;

import java.util.Objects;
import java.util.UUID;

/**
 * @author RhazarDev
 * @version 1.0.1
 */
public final class SalaMultijugador {
    private final String id;
    private final String codigo;
    private boolean ocupada;

    public SalaMultijugador() {
        this(UUID.randomUUID().toString());
    }

    public SalaMultijugador(String id) {
        this(id, "ABC123", false);
    }

    public SalaMultijugador(String id, String codigo) {
        this(id, codigo, false);
    }

    public SalaMultijugador(String id, String codigo, boolean ocupada) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El id no puede ser nulo o vacío");
        }
        this.id = id.trim();
        if (!esCodigoValido(codigo)) {
            throw new IllegalArgumentException("El código debe tener seis caracteres de A-Z o 0-9");
        }
        this.codigo = codigo;
        this.ocupada = ocupada;
    }

    public static boolean esCodigoValido(String codigo) {
        return codigo != null && codigo.matches("[A-Z0-9]{6}");
    }

    public boolean entrar(String intento) {
        if (intento == null) {
            throw new IllegalArgumentException("El intento no puede ser nulo");
        }
        if (ocupada || !codigo.equals(intento)) {
            return false;
        }
        ocupada = true;
        return true;
    }

    public boolean estaOcupada() {
        return ocupada;
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || getClass() != otro.getClass()) {
            return false;
        }
        SalaMultijugador that = (SalaMultijugador) otro;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "SalaMultijugador | id=" + id + " | ocupada=" + ocupada;
    }
}
