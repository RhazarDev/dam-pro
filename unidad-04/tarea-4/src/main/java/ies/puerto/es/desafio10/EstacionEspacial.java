package ies.puerto.es.desafio10;

import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
public class EstacionEspacial {
    private final String identificador;
    private final Nave[] elementos;

    // TODO: Implementar y documentar.
    public EstacionEspacial() {
        this.identificador = UUID.randomUUID().toString();
        this.elementos = new Nave[3];
    }

    // TODO: Implementar y documentar.
    public EstacionEspacial(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;

        this.elementos = new Nave[3];
    }

    // TODO: Implementar y documentar.
    public EstacionEspacial(String identificador, Nave[] elementos) {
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
                    throw new IllegalArgumentException();
                }
            }
        }
        this.elementos = elementos.clone();
    }

    public String getIdentificador() {
        return identificador;
    }

    public Nave[] getElementos() {
        return elementos.clone();
    }

    // TODO: Implementar y documentar.
    public boolean agregar(Nave objeto) {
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
    public Nave buscar(String identificador) {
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
    public boolean autorizarDespegue(String identificador) {
        Nave nave = buscar(identificador);
        if (nave == null) {
            return false;
        }
        return nave.despegar();
    }

    // TODO: Implementar y documentar.
    public boolean repostar(String identificador, int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException();
        }
        Nave nave = buscar(identificador);
        if (nave == null) {
            return false;
        }
        return nave.repostar(cantidad);
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        EstacionEspacial that = (EstacionEspacial) object;
        return Objects.equals(identificador, that.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "EstacionEspacial{" +
                "identificador='" + identificador + '\'' +
                ", elementos=" + Arrays.toString(elementos) +
                '}';
    }
}