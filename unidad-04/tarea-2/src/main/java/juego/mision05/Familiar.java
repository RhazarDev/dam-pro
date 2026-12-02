package juego.mision05;

import java.util.Objects;

/**
 * @author RhazarDev
 * @version 1.0.1
 */
public class Familiar {
    private final String nombre;
    private String especie;

    /**
     * Constructor por defecto
     */
    public Familiar(){
        this.nombre = "Alpha";
    }

    public Familiar(String nombre, String especie) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede ser nulo");
        }
        this.nombre = nombre.trim();
        if (especie == null || especie.isBlank()) {
            throw new IllegalArgumentException("La especie no puede ser nulo");
        }
        this.especie = especie.trim();
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public String getNombre() {
        return nombre;
    }

    public void mostrarFicha() {
        System.out.println(getNombre()+ " | especie: " +getEspecie());
    }

    @Override
    public String toString() {
        return getNombre()+ " | especie: " +getEspecie();
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) {
            return false;
        }
        Familiar familiar = (Familiar) object;
        return Objects.equals(nombre, familiar.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nombre);
    }
}
