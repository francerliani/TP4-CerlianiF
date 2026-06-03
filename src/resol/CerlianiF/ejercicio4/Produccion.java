package resol.CerlianiF.ejercicio4;

public class Produccion extends Empleado {

    private String turno;

    public Produccion(String nombre, String dni, double sueldoBase, int antiguedad, String turno) {
        super(nombre, dni, sueldoBase, antiguedad);
        this.turno = turno;
    }

    @Override
    public double calcularSalario() {

        double salario;

        if (turno.equalsIgnoreCase("diurno")) {
            salario = getSueldoBase() * 0.92; // descuento 8%
        } else {
            salario = getSueldoBase() * 0.94; // descuento 6%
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
        System.out.println("Turno: " + turno);
    }
}