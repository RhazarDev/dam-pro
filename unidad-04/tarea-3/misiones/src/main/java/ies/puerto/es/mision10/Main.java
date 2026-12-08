package ies.puerto.es.mision10;

/**
 * @author RhazarDev
 * @version 1.0.1
 */
public final class Main {
    private Main() {

    }

    public static void main(String[] args) {
        Dron dron = new Dron("D-01");
        Dron otro = new Dron();
        dron.moverA(3);
        System.out.println(dron);
        System.out.println(otro);
        System.out.println("Drones creados: " + Dron.getTotalCreados());
    }
}
