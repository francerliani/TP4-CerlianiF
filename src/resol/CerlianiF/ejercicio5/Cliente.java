package resol.CerlianiF.ejercicio5;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public abstract class Cliente implements PrestamoCalculable {

    private String nombre;
    private String dni;
    private LocalDate fechaPrestamo;
    private double montoSolicitado;
    private LocalDate fechaPactadaPago;

    public Cliente(String nombre, String dni, LocalDate fechaPrestamo,
                   double montoSolicitado, LocalDate fechaPactadaPago) {

        this.nombre = nombre;
        this.dni = dni;
        this.fechaPrestamo = fechaPrestamo;
        this.montoSolicitado = montoSolicitado;
        this.fechaPactadaPago = fechaPactadaPago;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDni() {
        return dni;
    }

    public double getMontoSolicitado() {
        return montoSolicitado;
    }

    public LocalDate getFechaPactadaPago() {
        return fechaPactadaPago;
    }

    public long calcularDiasAtraso(LocalDate fechaPago) {

        if (fechaPago.isAfter(fechaPactadaPago)) {
            return ChronoUnit.DAYS.between(fechaPactadaPago, fechaPago);
        }

        return 0;
    }

    public double calcularPenalidad(LocalDate fechaPago) {

        long dias = calcularDiasAtraso(fechaPago);

        return montoSolicitado * 0.02 * dias;
    }

    public void mostrarInformacion() {

        System.out.println("Nombre: " + nombre);
        System.out.println("DNI: " + dni);
        System.out.println("Monto solicitado: $" + montoSolicitado);
        System.out.println("Fecha pactada de pago: " + fechaPactadaPago);
    }
}
