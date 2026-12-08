package ies.puerto.es.mision5;

/**
 * @author RhazarDev
 * @version 1.0.1
 */
public final class Main {
    private Main() {

    }

    public static void main(String[] args) {
        CronometroCarrera cronometro = new CronometroCarrera("C-01");
        System.out.println(cronometro);
        cronometro.registrarVuelta(72);
        cronometro.registrarVuelta(68);
        cronometro.registrarVuelta(70);
        System.out.println(cronometro);
    }
}
