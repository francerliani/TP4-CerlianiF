package resol.CerlianiF.ejercicio4;

public class Ejercicio4 {

    public static void ejecutar() {

        Administrativo admin = new Administrativo(
                "Juan Perez",
                "30111222",
                100000,
                8,
                true);

        Produccion operario = new Produccion(
                "Maria Gomez",
                "28999888",
                120000,
                12,
                "nocturno");

        System.out.println("=== ADMINISTRATIVO ===");
        admin.mostrarInformacion();
        System.out.println("Salario Neto: $" + admin.calcularSalario());

        System.out.println();

        System.out.println("=== PRODUCCION ===");
        operario.mostrarInformacion();
        System.out.println("Salario Neto: $" + operario.calcularSalario());

        System.out.println();

        System.out.println("Total de empleados registrados: "
                + Empleado.getTotalEmpleados());
    }
}