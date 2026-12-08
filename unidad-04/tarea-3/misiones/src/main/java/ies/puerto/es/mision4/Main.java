package ies.puerto.es.mision4;

/**
 * @author RhazarDev
 * @version 1.0.1
 */
public final class Main {
    private Main() {

    }

    public static void main(String[] args) {
        RobotExplorador robot = new RobotExplorador("R-01");
        robot.recargar(9);
        System.out.println(robot);
    }
}
