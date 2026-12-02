package juego.mision06;

public final class Partida {
    private Partida() {
    }

    public static void main(String[] args) {
        BolsaGemas bolsa = new BolsaGemas("Luna", 10);

        System.out.println(bolsa.guardar(8));
        System.out.println(bolsa.guardar(3));
        System.out.println(bolsa.retirar(8));
        System.out.println(bolsa);
    }
}
