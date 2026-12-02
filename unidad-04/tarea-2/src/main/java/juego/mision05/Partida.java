package juego.mision05;

/**
 * Clase que prueba la clase Familiar
 * @author RhazarDev
 * @version 1.0.1
 */
public final class Partida {
    private Partida() {
    }

    /**
     * Funcion que prueba la clase Familiar
     * @param args String con los arg de la linea de comandos
     */
    public static void main(String[] args) {
        Familiar familiar = new Familiar("Luna", "cuervo");
        Familiar familiar1 = new Familiar("Luna","zorro");
        familiar.mostrarFicha();
        if (familiar.equals(familiar1)) {
            System.out.println("Iguales: true");
        }
    }
}
