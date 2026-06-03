package resol.CerlianiF;

import java.util.Scanner;
import resol.CerlianiF.ejercicio1.Ejercicio1;
import resol.CerlianiF.ejercicio2.Ejercicio2;

public class Principal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== TP4 ===");
        System.out.println("1 - Gestion Academica");
        System.out.println("2 - Sistema de Vehiculos");
        System.out.print("Seleccione una opcion: ");

        int opcion = sc.nextInt();

        switch (opcion) {

            case 1:
                Ejercicio1.ejecutar();
                break;
            case 2:
                Ejercicio2.ejecutar();
                break;

            default:
                System.out.println("Opcion invalida");
        }

        sc.close();
    }
}