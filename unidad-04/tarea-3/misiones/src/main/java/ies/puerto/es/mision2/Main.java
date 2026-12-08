package ies.puerto.es.mision2;

/**
 * @author RhazarDev
 * @version 1.0.1
 */
public final class Main {
    private Main() {

    }

    public static void main(String[] args) {
        Avatar avatar = new Avatar("A-01");
        System.out.println(avatar);
        avatar.mover(2, 1);
        System.out.println(avatar);
    }
}
