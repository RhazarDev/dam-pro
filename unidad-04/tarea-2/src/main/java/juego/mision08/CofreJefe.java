package juego.mision08;

import java.util.Objects;

/**
 * @author RhazarDev
 * @version 1.0.1
 */
public class CofreJefe {
    private final String runa;
    private int recompensa;
    private boolean abierto;

    /**
     * Constructor por defecto
     */
    public CofreJefe() {
        this.runa = "Alpha";
    }

    /**
     * Constructor de la clase
     * @param runa String que almacena el nombre de la runa
     * @param recompensa int con el numero de monedas en el cofre
     */
    public CofreJefe(String runa, int recompensa) {
        if (runa == null || runa.isBlank()) {
            throw new IllegalArgumentException("la runa no puede ser nula");
        }
        this.runa = runa.trim();
        if (recompensa <= 0) {
            throw new IllegalArgumentException("La recompensa debe ser positiva");
        }
        this.recompensa = recompensa;
        this.abierto = false;
    }

    public String getRuna() {
        return runa;
    }


    public int getRecompensa() {
        return recompensa;
    }

    public void setRecompensa(int recompensa) {
        this.recompensa = recompensa;
    }

    public boolean isAbierto() {
        return abierto;
    }

    public void setAbierto(boolean abierto) {
        this.abierto = abierto;
    }

    public int abrir() {
        if (isAbierto()) {
            return 0;
        }
        this.abierto = true;
        return getRecompensa();
    }

    @Override
    public String toString() {
        return getRuna()+ " | recompensa: " +getRecompensa()+ " | abierto: " +isAbierto();
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        CofreJefe cofreJefe = (CofreJefe) object;
        if (!this.runa.equals(cofreJefe.getRuna())) {
            return false;
        }
        return true;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(runa);
    }
}
