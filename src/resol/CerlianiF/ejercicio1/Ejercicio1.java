package resol.CerlianiF.ejercicio1;

public class Ejercicio1 {

    public static void ejecutar() {

        Estudiante estudiante1 = new Estudiante("Juan", 20, 9);
        Estudiante estudiante2 = new Estudiante("Maria", 22, 7);
        Estudiante estudiante3 = new Estudiante("Pedro", 19, 4);

        Estudiante[] estudiantes = {estudiante1, estudiante2, estudiante3};

        for (Estudiante e : estudiantes) {

            e.mostrarRol();

            System.out.println(e.generarReporte());

            if (e.getNotaFinal() >= 6) {
                System.out.println("Resultado: Promociono");
            } else {
                System.out.println("Resultado: No promociono");
            }

            System.out.println("---------------------");
        }
    }
}