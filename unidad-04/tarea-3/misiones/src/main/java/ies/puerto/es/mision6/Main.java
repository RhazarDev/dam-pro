package ies.puerto.es.mision6;

/**
 * @author RhazarDev
 * @version 1.0.1
 */
public final class Main {
    private Main() {

    }

    public static void main(String[] args) {
        Personaje personaje = new Personaje("P-01");
        System.out.println(personaje);
        personaje.recibirDanio(30);
        System.out.println(personaje);
        personaje.recibirDanio(150);
        System.out.println(personaje);
    }
}
