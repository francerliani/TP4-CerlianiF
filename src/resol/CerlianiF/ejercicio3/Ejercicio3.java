package resol.CerlianiF.ejercicio3;

public class Ejercicio3 {

    public static void ejecutar() {

        CajaAhorro cuenta = new CajaAhorro(10000);

        System.out.println("Saldo inicial: $" + cuenta.getSaldo());

        System.out.println("\nDepositando $5000...");
        cuenta.depositar(5000);

        System.out.println("Saldo actual: $" + cuenta.getSaldo());

        System.out.println("\nRetirando $3000...");
        cuenta.retirar(3000);

        System.out.println("Saldo actual: $" + cuenta.getSaldo());

        System.out.println("\nIntentando retirar $15000...");
        cuenta.retirar(15000);

        System.out.println("Saldo final: $" + cuenta.getSaldo());
    }
}
