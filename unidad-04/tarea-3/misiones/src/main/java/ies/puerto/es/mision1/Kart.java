package ies.puerto.es.mision1;


import java.util.Locale;

public final class Kart {
    private final String id;
    private final String sNombre;
    private int velocidad;
    private final int velocidadMaxima;

    /**
     * Constructor por defecto
     */
    public Kart() {
        this("KART-01", "Kart básico", 0, 80);
    }

    /**
     * Constructor con el identificador del kart
     * @param id String que almacena el identificador unico del kart
     */
    public Kart(String id) {
        this(id, "Kart básico", 0, 80);
    }

    /**
     * Constructor con todas las propiedades
     * @param id String que almacena el identificador unico del kart
     * @param nombre String con el nombre del kart
     * @param velocidadMaxima int con la velocidad maxima del kart
     */
    public Kart(String id, String nombre, int velocidadMaxima) {
        this(id,nombre,0,velocidadMaxima);
    }

    /**
     * Constructor que crea el kart con todas sus propiedades
     * @param sId String que almacena el identificador unico del kart
     * @param sNombre String con el nombre del kart
     * @param iVelocidad int velocidad del kart
     * @param iVelocidadMaxima int con la velocidad maxima del kart
     */
    public Kart(String sId, String sNombre, int iVelocidad, int iVelocidadMaxima) {
        if (sId == null || sId.isBlank()) {
            throw new IllegalArgumentException("El id no puede ser vacio ni nulo");
        }
        this.id = sId.trim().toUpperCase();
        if (sNombre == null || sNombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede ser vacio ni nulo");
        }
        this.sNombre = sNombre.trim().toUpperCase();
        if (iVelocidadMaxima < 0) {
            throw new IllegalArgumentException("La velocidad maxima tiene que ser positiva");
        }
        this.velocidadMaxima = iVelocidadMaxima;
        if (iVelocidad < 0 || iVelocidad > iVelocidadMaxima) {
            throw new IllegalArgumentException("La velocidad tiene que estar entre 0 y la velocidad maxima");
        }
        this.velocidad = iVelocidad;
    }

    public void acelerar(int incremento) {
        // TODO: Implementar esta operación
        throw new UnsupportedOperationException("Pendiente: Implementar esta operación");
    }

    public int getVelocidad() {
        return velocidad;
    }

    @Override
    public boolean equals(Object otro) {
        if (otro == null || otro.getClass() != getClass()) {
            return false;
        }
        Kart kart = (Kart) otro;
        if (!this.id.equals(kart.id)) {
            return false;
        }
        return true;
    }

    @Override
    public int hashCode() {
        // TODO: Implementar el contrato del objeto
        throw new UnsupportedOperationException("Pendiente: Implementar el contrato del objeto");
    }

    @Override
    public String toString() {
        // TODO: Implementar el contrato del objeto
        throw new UnsupportedOperationException("Pendiente: Implementar el contrato del objeto");
    }
}
