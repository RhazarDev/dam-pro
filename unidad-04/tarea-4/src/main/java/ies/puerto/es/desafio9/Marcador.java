package ies.puerto.es.desafio9;

import java.util.Objects;
import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
public class Marcador {
    private final String identificador;
    private int puntos;

    // TODO: Implementar y documentar.
    public Marcador() {
        this.identificador = UUID.randomUUID().toString();
        this.puntos = 0;
    }

    // TODO: Implementar y documentar.
    public Marcador(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.puntos = 0;
    }

    // TODO: Implementar y documentar.
    public Marcador(String identificador, int puntos) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        if (puntos < 0){
            throw new IllegalArgumentException();
        }
        this.puntos = puntos;
    }

    // TODO: Implementar y documentar.
    public String getIdentificador() {
        return identificador;
    }

    // TODO: Implementar y documentar.
    public int getPuntos() {
        return puntos;
    }

    // TODO: Implementar y documentar.
    public void sumar(int cantidad) {
        if (cantidad < 0 || cantidad == Integer.MAX_VALUE) {
            throw new IllegalArgumentException();
        }
        this.puntos = getPuntos() + cantidad;
    }

    // TODO: Implementar y documentar.
    public static String formatear(int puntos) {
        if(puntos < 0) {
            throw new IllegalArgumentException();
        }
        String sPuntos = String.valueOf(puntos);
        String texto = "" + sPuntos;
        for (int i = texto.length(); i < 6; i++) {
            texto = "0" + texto;
        }

        return texto;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Marcador marcador = (Marcador) object;
        return Objects.equals(identificador, marcador.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Marcador{" +
                "identificador='" + identificador + '\'' +
                ", puntos=" + puntos +
                '}';
    }
}
