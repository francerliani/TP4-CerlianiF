package resol.CerlianiF.ejercicio3;

public abstract class Cuenta implements Auditable {

    private double saldo;

    public Cuenta(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    public double getSaldo() {
        return saldo;
    }

    public void depositar(double monto) {

        if (monto > 0) {
            saldo += monto;
            registrarLog();
        }
    }

    public void retirar(double monto) {

        if (monto > 0 && monto <= saldo) {
            saldo -= monto;
            registrarLog();
        } else {
            System.out.println("Fondos insuficientes");
        }
    }
}