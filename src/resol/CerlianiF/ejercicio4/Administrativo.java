package resol.CerlianiF.ejercicio4;

public class Administrativo extends Empleado {

    private boolean remoto;

    public Administrativo(String nombre, String dni, double sueldoBase, int antiguedad, boolean remoto) {
        super(nombre, dni, sueldoBase, antiguedad);
        this.remoto = remoto;
    }

    @Override
    public double calcularSalario() {

        double salario;

        if (remoto) {
            salario = getSueldoBase() * 0.88; // descuento 12%
        } else {
            salario = getSueldoBase() * 0.92; // descuento 8%
        }

        if (getAntiguedad() > 15) {
            salario *= 1.20;
        } else if (getAntiguedad() > 10) {
            salario *= 1.15;
        } else if (getAntiguedad() > 5) {
            salario *= 1.10;
        }

        return salario;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Modalidad: " + (remoto ? "Remoto" : "Presencial"));
    }
}