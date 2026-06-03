package resol.CerlianiF.ejercicio5;

import java.time.LocalDate;

public class Ejercicio5 {

    public static void ejecutar() {

        Jubilado jubilado = new Jubilado(
                "Carlos Perez",
                "12345678",
                LocalDate.of(2025, 5, 1),
                100000,
                LocalDate.of(2025, 6, 1));

        LocalDate fechaPago = LocalDate.of(2025, 6, 5);

        System.out.println("=== DATOS DEL CLIENTE ===");
        jubilado.mostrarInformacion();

        double interes = jubilado.calcularInteres(
                jubilado.getMontoSolicitado(),
                3);

        System.out.println("Interes calculado: $" + interes);

        long diasAtraso = jubilado.calcularDiasAtraso(fechaPago);

        if (diasAtraso > 0) {

            double penalidad = jubilado.calcularPenalidad(fechaPago);

            System.out.println("Dias de atraso: " + diasAtraso);
            System.out.println("Penalidad: $" + penalidad);

            double total = jubilado.getMontoSolicitado()
                    + interes
                    + penalidad;

            System.out.println("Monto final a pagar: $" + total);

        } else {

            System.out.println("Pago realizado en termino.");

            double total = jubilado.getMontoSolicitado()
                    + interes;

            System.out.println("Monto final a pagar: $" + total);
        }
    }
}