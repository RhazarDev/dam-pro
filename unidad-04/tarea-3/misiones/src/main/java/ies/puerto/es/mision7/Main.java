package ies.puerto.es.mision7;

/**
 * @author RhazarDev
 * @version 1.0.1
 */
public final class Main {
    private Main() {

    }

    public static void main(String[] args) {
        Monedero monedero = new Monedero("M-01", 30);
        System.out.println(monedero);
    }
}
