package juego.mision10;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Objects;

public class InscripcionIncursion {
    private final String codigo;
    private LocalDateTime inicio;
    private boolean retirada;

    private InscripcionIncursion() {
        this.codigo = "Alpha";
    }

    public InscripcionIncursion(String codigo, LocalDateTime inicio) {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El codigo no puede ser nulo");
        }
        this.codigo = codigo;
        if (inicio == null) {
            throw new IllegalArgumentException("El inicio no puede ser nulo");
        }
        this.inicio = inicio;
        this.retirada = false;
    }

    public String getCodigo() {
        return codigo;
    }

    public boolean isRetirada() {
        return retirada;
    }

    public void setRetirada(boolean retirada) {
        this.retirada = retirada;
    }

    public LocalDateTime getInicio() {
        return inicio;
    }

    public void setInicio(LocalDateTime inicio) {
        this.inicio = inicio;
    }

    public static boolean puedeRetirarse(LocalDateTime solicitud, LocalDateTime inicio) {
        if (inicio == null || solicitud == null || solicitud.isAfter(inicio)) {
            throw new IllegalArgumentException("la solicitud no puede ser nula ni ocurrir despues del inicio");
        }
        if (Duration.between(solicitud, inicio).compareTo(Duration.ofHours(24)) < 0) {
            return false;
        }
        return true;
    }

    public boolean retirarse(LocalDateTime solicitud) {
        if (solicitud == null || solicitud.isAfter(getInicio())) {
            throw new IllegalArgumentException("la solicitud no puede ser nulo");
        }
        if (Duration.between(solicitud, inicio).compareTo(Duration.ofHours(24)) < 0) {
            return false;
        }
        if (isRetirada()){
            return false;
        }
        this.retirada = true;
        return true;
    }

    @Override
    public String toString() {
        return getCodigo()+ " | inicio: " +getInicio().toString()+ " | retirada: " +isRetirada();
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()){
            return false;
        }
        InscripcionIncursion that = (InscripcionIncursion) object;
        return Objects.equals(codigo, that.codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(codigo);
    }
}
