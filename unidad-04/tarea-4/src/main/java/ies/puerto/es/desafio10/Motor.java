package ies.puerto.es.desafio10;

import java.util.Objects;
import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
public class Motor {
    private final String identificador;
    private boolean encendido;

    // TODO: Implementar y documentar.
    public Motor() {
        this.identificador = UUID.randomUUID().toString();
        this.encendido = false;
    }

    // TODO: Implementar y documentar.
    public Motor(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.encendido = false;
    }

    // TODO: Implementar y documentar.
    public Motor(String identificador, boolean encendido) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.encendido = encendido;
    }

    // TODO: Implementar y documentar.
    public String getIdentificador() {
        return identificador;
    }

    // TODO: Implementar y documentar.
    public boolean getEncendido() {
        return encendido;
    }

    // TODO: Implementar y documentar.
    public void encender() {
        this.encendido = true;
    }

    // TODO: Implementar y documentar.
    public void apagar() {
        this.encendido = false;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Motor motor = (Motor) object;
        return Objects.equals(identificador, motor.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Motor{" +
                "identificador='" + identificador + '\'' +
                ", encendido=" + encendido +
                '}';
    }
}
