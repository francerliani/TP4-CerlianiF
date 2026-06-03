package resol.CerlianiF.ejercicio3;

public class CajaAhorro extends Cuenta {

    public CajaAhorro(double saldoInicial) {
        super(saldoInicial);
    }

    @Override
    public void registrarLog() {
        System.out.println("Movimiento registrado correctamente.");
    }
}
