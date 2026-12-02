package juego.mision09;

import java.time.LocalDate;
import java.util.Objects;

public class Aventurero {
    private final String alias;
    private LocalDate fechaIngreso;

    private Aventurero() {
        this.alias = "Alpha";
    }

    public Aventurero(String alias, LocalDate fechaIngreso) {
        if (alias == null || alias.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede ser nulo");
        }
        this.alias = alias.trim();
        if (fechaIngreso == null) {
            throw new IllegalArgumentException("La fecha no puede ser nulo");
        }
        this.fechaIngreso = fechaIngreso;
    }

    public String getAlias() {
        return alias;
    }

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(LocalDate fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public LocalDate inicioMesIngreso() {
        return fechaIngreso.withDayOfMonth(1);
    }

    @Override
    public String toString() {
        return getAlias()+ " | ingreso: " +getFechaIngreso();
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()){
            return false;
        }
        Aventurero that = (Aventurero) object;
        return Objects.equals(alias, that.alias);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(alias);
    }
}
