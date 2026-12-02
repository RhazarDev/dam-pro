package juego.mision07;

import java.util.Objects;

public class EscudoRunico {
    private final String nombre;
    private int energia;

    private EscudoRunico() {
        this.nombre = "Alpha";
    }

    public EscudoRunico(String nombre, int energia) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede ser nulo");
        }
        this.nombre = nombre.trim();
        if (energia < 0 || energia > 100) {
            throw new IllegalArgumentException("La energia va de 0 a 100");
        }
        this.energia = energia;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEnergia() {
        return energia;
    }

    public void setEnergia(int energia) {
        this.energia = energia;
    }

    public boolean bloquear() {
        if (energia < 25) {
            return false;
        }
        this.energia = getEnergia() - 25;
        return true;
    }

    public int recargar() {
        this.energia = getEnergia() + 40;
        if (getEnergia() > 100) {
            setEnergia(100);
        }
        return getEnergia();
    }

    @Override
    public String toString() {
        return getNombre()+ " | energía: " +getEnergia();
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()){
            return false;
        }
        EscudoRunico that = (EscudoRunico) object;
        return Objects.equals(nombre, that.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nombre);
    }
}
