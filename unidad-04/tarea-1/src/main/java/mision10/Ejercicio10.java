package mision10;

/**
 * Programa de prueba de la misión 10.
 * @author RhazarDev
 * @version 1.0.1
 */
public class Ejercicio10 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        System.out.println("Misión 10: proyecto preparado");
        Mision mision = new Mision("Alpha", 100);

        mision.completar();
        mision.completar();
        System.out.println(mision);
    }
}
