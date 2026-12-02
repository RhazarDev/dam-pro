package juego.mision09;

import java.util.Locale;

public final class Alias {
    private Alias() {
    }

    public static int contarVocalesDelAlias(String alias) {
        if (alias == null) {
            throw new IllegalArgumentException("El alias es nulo");
        }
        if (alias.isBlank()) {
            return 0;
        }
        int resultado = 0;
        alias = alias.toLowerCase();
        for (int i = 0; i < alias.length(); i++) {
            char caracter = alias.charAt(i);
            if (caracter == 'a' || caracter == 'á' || caracter == 'e' || caracter == 'é'
                    || caracter == 'i' || caracter == 'í' || caracter == 'ó'
                    || caracter == 'o' || caracter == 'u' || caracter == 'ú' || caracter == 'ü') {
                resultado ++;
            }
        }
        return resultado;
    }

}
