package ies.puerto.es.mision3;

/**
 * @author RhazarDev
 * @version 1.0.1
 */
public final class Main {
    private Main() {

    }

    public static void main(String[] args) {
        PuertaSecreta puerta = new PuertaSecreta("P-01", "0427", false);
        System.out.println(puerta);
        puerta.cerrar();
        System.out.println(puerta);

    }
}
