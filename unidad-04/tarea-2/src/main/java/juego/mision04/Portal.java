package juego.mision04;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

/**
 * Clase que comprueba cuando el portal se cierra cuando faltan menos de 12 horas. Con 12 horas exactas sigue abierto y al llegar justo al inicio ya está cerrado. Compara los tiempos con precisión de nanosegundos.
 * @author RhazarDev
 * @version 1.0.
 */
public final class Portal {
    private Portal() {
    }

    /**
     * Funcion que comprueba cuando el portal se cierra cuando faltan menos de 12 horas. Con 12 horas exactas sigue abierto y al llegar justo al inicio ya está cerrado. Compara los tiempos con precisión de nanosegundos.
     * @param llegada LocalDateTime con la hora a la que llega el jugador
     * @param inicioIncursion LocalDateTime con la hora en la que se cierra el portal
     * @return Boolean que es true si el portal esta abierto y false en caso contrario
     */
    public static boolean portalCerrado(LocalDateTime llegada, LocalDateTime inicioIncursion) {
        if (llegada == null || inicioIncursion == null || llegada.isAfter(inicioIncursion)) {
            throw new IllegalArgumentException("Horas introducidas incorrectas");
        }
        if (Duration.between(llegada, inicioIncursion).compareTo(Duration.ofHours(12)) >= 0) {
            return false;
        }

        return true;
    }

}
