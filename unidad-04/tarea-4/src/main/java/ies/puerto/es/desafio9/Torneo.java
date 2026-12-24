package ies.puerto.es.desafio9;

import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
public class Torneo {
    private final String identificador;
    private Partida[] elementos;

    // TODO: Implementar y documentar.
    public Torneo() {
        this.identificador = UUID.randomUUID().toString();
        this.elementos = new Partida[3];
    }

    // TODO: Implementar y documentar.
    public Torneo(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.elementos = new Partida[3];
    }

    // TODO: Implementar y documentar.
    public Torneo(String identificador, Partida[] elementos) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        for (int i = 0; i < elementos.length; i++) {
            if (elementos [i] == null) {
                continue;
            }
            for (int j = i + 1; j < elementos.length ; j++) {
                if (elementos[i].equals(elementos[j])) {
                    throw new IllegalArgumentException();
                }
            }
        }
        this.elementos = elementos.clone();
    }

    // TODO: Implementar y documentar.
    public String getIdentificador() {
        return identificador;
    }

    // TODO: Implementar y documentar.
    public Partida[] getElementos() {
        return elementos;
    }

    // TODO: Implementar y documentar.
    public boolean agregar(Partida objeto) {
        if (objeto == null) {
            throw new NullPointerException();
        }
        for (int i = 0; i < elementos.length; i++) {
            int contador = 0;
            if (objeto.equals(elementos[i])){
                return false;
            }
            if (elementos[i] == null) {
                contador++;
            }
            if (contador == elementos.length) {
                return false;
            }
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
    public Partida buscar(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        for (int i = 0; i < elementos.length; i++) {
            if (Objects.equals(identificador, elementos[i].getIdentificador())) {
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
            if (Objects.equals(identificador, elementos[i].getIdentificador())) {
                elementos[i] = null;
                return true;
            }
        }
        return false;
    }

    // TODO: Implementar y documentar.
    public int contar() {
        int contador = 0;
        for (int i = 0; i < elementos.length; i++) {
            if (elementos[i] != null) {
                contador++;
            }
        }
        return contador;
    }

    // TODO: Implementar y documentar.
    public long totalPuntos() {
        long resultado = 0;
        for (int i = 0; i < elementos.length; i++) {
            if (elementos [i] == null) {
                continue;
            }
            resultado = elementos[i].getMarcador().getPuntos() + resultado;
        }
        return resultado;
    }

    // TODO: Implementar y documentar.
    public int maximo() {
        int resultado = 0;
        for (int i = 0; i < elementos.length; i++) {
            if (elementos[i] != null) {
                if (elementos[i].getMarcador().getPuntos() > resultado) {
                    resultado = elementos[i].getMarcador().getPuntos();
                }
            }
        }
        return resultado;
    }

    // TODO: Implementar y documentar.
    public double media() {
        int suma = 0;
        int contador = 0;
        for (int i = 0; i < elementos.length; i++) {
            if (elementos[i] != null) {
                contador++;
            }
        }

        for (int i = 0; i < elementos.length; i++) {
            if (elementos[i] != null) {
                suma = elementos[i].getMarcador().getPuntos() + suma;
            }
        }
        if (contador == 0) {
            return 0;
        }
        return (double) suma / contador;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Torneo torneo = (Torneo) object;
        return Objects.equals(identificador, torneo.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Torneo{" +
                "identificador='" + identificador + '\'' +
                ", elementos=" + Arrays.toString(elementos) +
                '}';
    }
}
