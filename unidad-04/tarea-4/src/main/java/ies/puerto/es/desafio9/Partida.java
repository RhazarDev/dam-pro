package ies.puerto.es.desafio9;

import java.util.Objects;
import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
public class Partida {
    private final String identificador;
    private Marcador marcador;

    // TODO: Implementar y documentar.
    public Partida() {
        this.identificador = UUID.randomUUID().toString();
        this.marcador = new Marcador();
    }

    // TODO: Implementar y documentar.
    public Partida(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.marcador = new Marcador();
    }

    // TODO: Implementar y documentar.
    public Partida(String identificador, Marcador marcador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        if (marcador == null) {
            throw new NullPointerException();
        }
        this.marcador = marcador;
    }

    // TODO: Implementar y documentar.
    public String getIdentificador() {
        return identificador;
    }

    // TODO: Implementar y documentar.
    public Marcador getMarcador() {
        return marcador;
    }

    // TODO: Implementar y documentar.
    public void sumar(int cantidad) {
        marcador.sumar(cantidad);
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Partida partida = (Partida) object;
        return Objects.equals(identificador, partida.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Partida{" +
                "identificador='" + identificador + '\'' +
                ", marcador=" + marcador +
                '}';
    }
}
