package ies.puerto.es.mision9;

/**
 * @author RhazarDev
 * @version 1.0.1
 */
public final class Main {
    private Main() {

    }

    public static void main(String[] args) {
        MarcadorArcade marcador = new MarcadorArcade("M-01");
        MarcadorArcade otro = new MarcadorArcade();
        System.out.println(marcador);
        marcador.sumarPuntos(MarcadorArcade.calcularPremio(3, 5));
        System.out.println(marcador);
        System.out.println(otro);
        System.out.println(marcador);
    }
}
