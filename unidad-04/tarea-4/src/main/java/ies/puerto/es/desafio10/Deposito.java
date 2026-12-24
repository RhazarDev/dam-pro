package ies.puerto.es.desafio10;

import java.util.Objects;
import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
public class Deposito {
    private final String identificador;
    private int capacidad;
    private int combustible;
    // TODO: Implementar y documentar.
    public Deposito() {
        this.identificador = UUID.randomUUID().toString();
        this.capacidad = 10;
        this.combustible = 10;
    }

    // TODO: Implementar y documentar.
    public Deposito(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.capacidad = 10;
        this.combustible = 10;
    }

    // TODO: Implementar y documentar.
    public Deposito(String identificador, int capacidad, int combustible) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        if (capacidad < 0) {
            throw new IllegalArgumentException();
        }
        this.capacidad = capacidad;
        if (combustible < 0 || combustible > capacidad) {
            throw new IllegalArgumentException();
        }
        this.combustible = combustible;
    }

    // TODO: Implementar y documentar.
    public String getIdentificador() {
        return identificador;
    }

    // TODO: Implementar y documentar.
    public int getCapacidad() {
        return capacidad;
    }

    // TODO: Implementar y documentar.
    public int getCombustible() {
        return combustible;
    }

    // TODO: Implementar y documentar.
    public boolean consumir(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException();
        }
        if (cantidad > combustible) {
            return false;
        }
        this.combustible = getCombustible() - cantidad;
        return true;
    }

    // TODO: Implementar y documentar.
    public void recargar(int cantidad) {
        if (cantidad < 0) {
            throw new IllegalArgumentException();
        }
        this.combustible = cantidad + combustible;
        if (this.combustible > capacidad) {
            this.combustible = getCapacidad();
        }
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Deposito deposito = (Deposito) object;
        return Objects.equals(identificador, deposito.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Deposito{" +
                "identificador='" + identificador + '\'' +
                ", capacidad=" + capacidad +
                ", combustible=" + combustible +
                '}';
    }
}
