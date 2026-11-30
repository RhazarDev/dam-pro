package mision08;

/**
 * Programa de prueba de la misión 8.
 * @author RhazarDev
 * @version 1.0.1
 */
public class Ejercicio8 {
    /**
     * Punto de entrada del programa.
     * @param args argumentos de la línea de comandos
     */
    public static void main(String[] args) {
        System.out.println("Misión 08: proyecto preparado");

        Cofre cofre = new Cofre("Alpha", 50);

        cofre.abrir();
        cofre.abrir();

        System.out.println(cofre);
    }
}
