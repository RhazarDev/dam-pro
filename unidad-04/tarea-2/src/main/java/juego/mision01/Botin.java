package juego.mision01;

/**
 * Clase que suma el valor de las piezas que superen el umbral
 * @author RhazarDev
 * @version 1.0.1
 */
public final class Botin {
    private Botin() {
    }

    /**
     * Funcion que suma el valor de las piezas que superen el umbral
     * @param valoresBotin int[] con los valores a sumar
     * @param umbralRareza int con el umbral que deben superar los numeros
     * @return long con la suma de los numeros que superan el umbral
     * @throws IllegalArgumentException cuando los valores son nulos
     */
    public static long sumarBotinDeElite(int[] valoresBotin, int umbralRareza) {
        if (valoresBotin == null) {
            throw new IllegalArgumentException("Los valores no pueden ser nulos");
        }
        if (valoresBotin.length == 0) {
            return 0L;
        }
        long resultado = 0L;
        for(int numero:valoresBotin) {
            if (numero > umbralRareza) {
                resultado += numero;
            }
        }
        System.out.println(resultado);
        return resultado;
    }

}
