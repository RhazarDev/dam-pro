package ies.puerto.es.mision1;

/**
 * @author RhazarDev
 * @version 1.0.1
 */
public final class Main {
    private Main() {

    }

    public static void main(String[] args) {
        Kart kart = new Kart("K-01");
        System.out.println(kart);
        kart.acelerar(90);
        System.out.println(kart);
    }
}
