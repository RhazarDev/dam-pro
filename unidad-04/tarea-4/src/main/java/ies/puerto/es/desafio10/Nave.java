package ies.puerto.es.desafio10;

import java.util.Objects;
import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
public class Nave {
    private final String identificador;
    private final Motor motor;
    private final Deposito deposito;

    // TODO: Implementar y documentar.
    public Nave() {
        this.identificador = UUID.randomUUID().toString();
        this.motor = new Motor();
        this.deposito = new Deposito();
    }

    // TODO: Implementar y documentar.
    public Nave(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;

        this.motor = new Motor();
        this.deposito = new Deposito();
    }

    // TODO: Implementar y documentar.
    public Nave(String identificador, Motor motor, Deposito deposito) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;

        if (motor == null) {
            throw new NullPointerException();
        }
        this.motor = motor;

        if (deposito == null) {
            throw new NullPointerException();
        }
        this.deposito = deposito;
    }

    public String getIdentificador() {
        return identificador;
    }

    public Motor getMotor() {
        return motor;
    }

    public Deposito getDeposito() {
        return deposito;
    }

    // TODO: Implementar y documentar.
    public boolean despegar() {
        if (motor.getEncendido()) {
            return false;
        }
        if (!deposito.consumir(3)) {
            return false;
        }
        motor.encender();
        return true;
    }

    // TODO: Implementar y documentar.
    public void aterrizar() {
        motor.apagar();
    }

    // TODO: Implementar y documentar.
    public boolean repostar(int cantidad) {
        if (cantidad <= 0) {
            throw new IllegalArgumentException();
        }
        if (motor.getEncendido()) {
            return false;
        }
        deposito.recargar(cantidad);
        return true;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Nave nave = (Nave) object;
        return Objects.equals(identificador, nave.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Nave{" +
                "identificador='" + identificador + '\'' +
                ", motor=" + motor +
                ", deposito=" + deposito +
                '}';
    }
}