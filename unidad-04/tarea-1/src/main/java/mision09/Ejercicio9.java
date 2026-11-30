package mision09;

/**
 * Programa de prueba de la misión 9.
 * @author RhazarDev
 * @version 1.0.1
 */
public class Ejercicio9 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        System.out.println("Misión 09: proyecto preparado");
        Montura montura = new Montura("Alpha", 60);

        montura.viajar();
        montura.viajar();
        montura.viajar();
    }
}
