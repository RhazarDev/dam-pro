package mision01;

import java.util.Objects;

/**
 * Representa un personaje del videojuego.
 * @author RhazarDev
 * @version 1.0.1
 */
public class Personaje {
    // TODO: Declara los atributos según el README.
    String nombre;
    int nivel;
    int vida;

    /**
     * Constructor por defecto
     */
    public Personaje() {}

    /**
     * Constructor de la clase
     * @param nombre String nombre del personaje
     * @param nivel int nivel del personaje
     * @param vida int vida del personaje
     */
    public Personaje(String nombre, int nivel, int vida) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre es nulo o vacio");
        }
        this.nombre = nombre.trim();
        if (nivel < 1) {
            throw new IllegalArgumentException("El nivel introducido es incorrecto");
        }
        this.nivel = nivel;
        if (vida < 0  || vida > 100) {
            throw new IllegalArgumentException("La valor de vida es incorrecto");
        }
        this.vida = vida;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    @Override
    public String toString() {
        return getNombre()+ " | Nivel: " +nivel+ " | Vida: " +vida;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null) {
            return false;
        }
        if (getClass() != object.getClass()) {
            return false;
        }
        Personaje personaje = (Personaje) object;

        if (!this.nombre.equals(personaje.getNombre())) {
            return false;
        }

        return true;
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre);
    }




    // TODO: Implementa el constructor si corresponde.
    // TODO: Implementa los métodos de la misión.
    // TODO: Sobrescribe toString(), equals() y hashCode().
}
