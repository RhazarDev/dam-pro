package ies.puerto.es.desafio8;

import java.util.Objects;
import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
public class Jugador {
    private final String identificador;
    private int puntos;

    // TODO: Implementar y documentar.
    public Jugador() {
        this.identificador = UUID.randomUUID().toString();
        this.puntos = 0;
    }

    // TODO: Implementar y documentar.
    public Jugador(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.puntos = 0;
    }

    // TODO: Implementar y documentar.
    public Jugador(String identificador, int puntos) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;

        if (puntos < 0) {
            throw new IllegalArgumentException();
        }
        this.puntos = puntos;
    }

    public String getIdentificador() {
        return identificador;
    }

    public int getPuntos() {
        return puntos;
    }

    // TODO: Implementar y documentar.
    public void sumar(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException("La cantidad debe ser positiva");
        }
        if (cantidad > Integer.MAX_VALUE - puntos) {
            puntos = Integer.MAX_VALUE;
            return;
        }
        puntos += cantidad;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Jugador jugador = (Jugador) object;
        return puntos == jugador.puntos && Objects.equals(identificador, jugador.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hash(identificador, puntos);
    }

    @Override
    public String toString() {
        return "Jugador{" +
                "identificador='" + identificador + '\'' +
                ", puntos=" + puntos +
                '}';
    }
}