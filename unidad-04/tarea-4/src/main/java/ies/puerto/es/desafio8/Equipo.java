package ies.puerto.es.desafio8;

import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
public class Equipo {
    private final String identificador;
    private Jugador[] elementos;

    // TODO: Implementar y documentar.
    public Equipo() {
        this.identificador = UUID.randomUUID().toString();
        this.elementos = new Jugador[3];
    }

    // TODO: Implementar y documentar.
    public Equipo(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.elementos = new Jugador[3];
    }

    // TODO: Implementar y documentar.
    public Equipo(String identificador, Jugador[] elementos) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;

        if (elementos == null) {
            throw new NullPointerException();
        }
        if (elementos.length != 3) {
            throw new IllegalArgumentException();
        }
        for (int i = 0; i < elementos.length; i++) {
            for (int j = i + 1; j < elementos.length; j++) {
                if (elementos[i] != null && elementos[i].equals(elementos[j])) {
                    throw new IllegalArgumentException("Hay jugadores repetidos");
                }
            }
        }
        this.elementos = elementos.clone();
    }

    public String getIdentificador() {
        return identificador;
    }

    public Jugador[] getElementos() {
        return elementos.clone();
    }

    // TODO: Implementar y documentar.
    public boolean agregar(Jugador objeto) {
        if (objeto == null) {
            throw new IllegalArgumentException();
        }
        if (buscar(objeto.getIdentificador()) != null) {
            return false;
        }
        for (int i = 0; i < elementos.length; i++) {
            if (elementos[i] == null) {
                elementos[i] = objeto;
                return true;
            }
        }
        return false;
    }

    // TODO: Implementar y documentar.
    public Jugador buscar(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        for (int i = 0; i < elementos.length; i++) {
            if (elementos[i] != null && elementos[i].getIdentificador().equals(identificador)) {
                return elementos[i];
            }
        }
        return null;
    }

    // TODO: Implementar y documentar.
    public boolean eliminar(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        for (int i = 0; i < elementos.length; i++) {
            if (elementos[i] != null && elementos[i].getIdentificador().equals(identificador)) {
                elementos[i] = null;
                return true;
            }
        }
        return false;
    }

    // TODO: Implementar y documentar.
    public int contar() {
        int total = 0;
        for (int i = 0; i < elementos.length; i++) {
            if (elementos[i] != null) {
                total++;
            }
        }
        return total;
    }

    // TODO: Implementar y documentar.
    public long totalPuntos() {
        long total = 0;
        for (int i = 0; i < elementos.length; i++) {
            if (elementos[i] != null) {
                total += elementos[i].getPuntos();
            }
        }
        return total;
    }

    // TODO: Implementar y documentar.
    public Jugador mejorJugador() {
        int posicion = 0;
        for (int i = 1; i < elementos.length; i++) {
            if (elementos[i] != null) {
                if (elementos[posicion] == null || elementos[i].getPuntos() > elementos[posicion].getPuntos()) {
                    posicion = i;
                }
            }
        }
        return elementos[posicion];
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Equipo equipo = (Equipo) object;
        return Objects.equals(identificador, equipo.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Equipo{" +
                "identificador='" + identificador + '\'' +
                ", elementos=" + Arrays.toString(elementos) +
                '}';
    }
}