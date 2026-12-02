package juego.mision06;

import java.util.Objects;

public class BolsaGemas {
    private final String propietario;
    private int capacidad;
    private int gemas;

    /**
     * Constructor por defecto
     */
    private BolsaGemas() {
        this.propietario = "Alpha";
    }

    /**
     * Constructor de la clase
     * @param propietario String que almacena el propietario
     * @param capacidad int que almacena la capacidad de la bolsa
     */
    public BolsaGemas(String propietario, int capacidad) {
        if (propietario == null || propietario.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede ser nulo");
        }
        this.propietario = propietario;
        if (capacidad <= 0) {
            throw new IllegalArgumentException("El nombre no puede ser nulo");
        }
        this.capacidad = capacidad;
        this.gemas = 0;
    }

    public String getPropietario() {
        return propietario;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public int getGemas() {
        return gemas;
    }

    public void setGemas(int gemas) {
        this.gemas = gemas;
    }

    public boolean guardar(int cantidad) {
        if (cantidad <= 0 || getGemas() + cantidad > getCapacidad() || cantidad > capacidad) {
            return false;
        }
        this.gemas = getGemas() + cantidad;
        return true;
    }

    public boolean retirar(int cantidad) {
        if (cantidad <= 0 || getGemas() - cantidad < 0) {
            return false;
        }
        this.gemas = getGemas() - cantidad;
        return true;
    }

    @Override
    public String toString() {
        return getPropietario()+ " | capacidad: " +getCapacidad()+ " | gemas: " + getGemas();
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        BolsaGemas that = (BolsaGemas) object;
        return Objects.equals(propietario, that.propietario);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(propietario);
    }
}
