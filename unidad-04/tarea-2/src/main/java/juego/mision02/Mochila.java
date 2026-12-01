package juego.mision02;

/**
 * Clase que ordena una mochila, colocando los negativos al final del array
 * @author RhazarDev
 * @version 1.0.1
 */
public final class Mochila {
    private Mochila() {
    }

    /**
     * Funcion que ordena una mochila, colocando los negativos al final del array
     * @param mochila int[] con los numeros de la mochila
     * @return int[] con los numeros ordenados de la mochila
     * @throws IllegalArgumentException No puede ser nulo
     */
    public static int[] moverMaldicionesAlFondo(int[] mochila) {
        if (mochila == null) {
            throw new IllegalArgumentException("No puede ser nulo");
        }
        if (mochila.length == 0) {
            return new int[0];
        }
        int[] resultado = new int[mochila.length];
        int contador = 0;
        for (int i = 0; i < mochila.length; i++) {
            if (mochila[i] >= 0) {
                resultado[contador] = mochila[i];
                contador++;
            }
        }
        for (int i = 0; i < mochila.length || contador < mochila.length; i++) {
            if (mochila[i] < 0) {
                resultado[contador] = mochila[i];
                contador++;
            }
        }
        return resultado;
    }

}
