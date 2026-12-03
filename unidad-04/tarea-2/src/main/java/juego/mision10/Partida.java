package juego.mision10;

import java.time.LocalDateTime;

public final class Partida {
    private Partida() {
    }

    public static void main(String[] args) {
        InscripcionIncursion inscripcion = new InscripcionIncursion("RAID-1", LocalDateTime.parse("2026-07-02T20:00"));
        LocalDateTime hace24Horas = inscripcion.getInicio().minusHours(24);
        LocalDateTime hace23Horas = inscripcion.getInicio().minusHours(23).minusMinutes(59);

        System.out.println(inscripcion.retirarse(hace23Horas));
        System.out.println(inscripcion.retirarse(hace24Horas));
        System.out.println(inscripcion.retirarse(hace24Horas));
    }
}
