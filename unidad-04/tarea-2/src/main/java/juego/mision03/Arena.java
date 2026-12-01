package juego.mision03;

/**
 * Clase que cuenta los rivales dentro del rango, incluidos ambos extremos
 * @author RhazarDev
 * @version 1.0.1
 */
public final class Arena {
    private Arena() {
    }

    /**
     * Funcion que cuenta los rivales dentro del rango, incluidos ambos extremos
     * @param niveles String que almacena los enteros a contar
     * @param nivelMinimo int con el nivel minimo del umbral
     * @param nivelMaximo int con el nivel maximo del umbral
     * @return int con la cantidad de numeros dentro del umbral
     * @throws IllegalArgumentException si el tablero esta vacio o si los umbrales estan mal
     */
    public static int contarRivalesEnRango(String niveles, int nivelMinimo, int nivelMaximo) {
        if (niveles == null || niveles.isBlank()) {
            throw new IllegalArgumentException("El tablero esta vacio o es nulo");
        }
        if (nivelMinimo > nivelMaximo) {
            throw new IllegalArgumentException("El nivel minimo no puede ser mayor al maximo");
        }
        int resultado = 0;
        niveles = niveles.replace(" ", "");
        String[] arrayNiveles = niveles.split(",");
        for (int i = 0; i < arrayNiveles.length; i++) {
            if (arrayNiveles[i] == null || arrayNiveles[i].isBlank()){
                throw new IllegalArgumentException("El array esta mal formado");
            }
            int valor = Integer.parseInt(arrayNiveles[i]);
            if (valor >= nivelMinimo && valor <= nivelMaximo) {
                resultado++;
            }
        }

        return resultado;
    }

}
