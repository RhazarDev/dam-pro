package mision02;

import java.util.Objects;

/**
 * Representa una espada del videojuego.
 * @author RhazarDev
 * @version 1.0.1
 */
public class Espada {
    String nombre;
    String material;
    int danio;

    /**
     * Constructor por defecto
     */
    public Espada() {}

    /**
     * Constructor de la clase
     * @param nombre String con el nombre de la espada
     * @param material String con el material de la espada
     * @param danio int con el daño de la espada
     */
    public Espada(String nombre, String material, int danio) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre es nulo o vacio");
        }
        this.nombre = nombre.trim();

        if (material == null || material.isBlank()) {
            throw new IllegalArgumentException("El material es nulo o vacio");
        }
        this.material = material.trim();

        if (danio <= 0){
            throw new IllegalArgumentException("El daño es incorrecto");
        }
        this.danio = danio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public int getDanio() {
        return danio;
    }

    public void setDanio(int danio) {
        this.danio = danio;
    }

    public void mostrarInformacion() {
        System.out.println(nombre + " - " + material + " - " + danio + " de daño");
    }

    @Override
    public String toString() {
        return getNombre()+ " - " + getMaterial() + " - " + getDanio() + " de daño";
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()){
            return false;
        }
        Espada espada = (Espada) object;
        if (!this.nombre.equals(espada.getNombre())) {
            return false;
        }
        return true;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nombre);
    }
}
