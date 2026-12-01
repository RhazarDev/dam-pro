package juego.mision08;

/**
 * Clase que abre el cofre y lo comprueba
 * @author RhazarDev
 * @version 1.0.1
 */
public final class Partida {
    private Partida() {
    }

    /**
     * Funcion que abre el cofre y lo comprueba
     * @param args argumento de la linea de comandos
     */
    public static void main(String[] args) {
        CofreJefe cofre = new CofreJefe("LUX", 75);
        CofreJefe cofre1 = new CofreJefe("LUX", 75);
        cofre.abrir();
        cofre.abrir();
        cofre.abrir();
        System.out.println(cofre);

        if (cofre1.equals(cofre)) {
            System.out.println("Iguales: true");
        }
    }
}
