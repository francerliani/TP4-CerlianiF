package resol.CerlianiF;

import java.util.Scanner;
import resol.CerlianiF.ejercicio1.Ejercicio1;
import resol.CerlianiF.ejercicio2.Ejercicio2;
import resol.CerlianiF.ejercicio3.Ejercicio3;
import resol.CerlianiF.ejercicio4.Ejercicio4;
import resol.CerlianiF.ejercicio5.Ejercicio5;
public class Principal {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== TP4 ===");
        System.out.println("1 - Gestion Academica");
        System.out.println("2 - Sistema de Vehiculos");
        System.out.println("3 - Sistema Bancario");
        System.out.println("4 - Gestion de Empleados");
        System.out.println("5 - Gestion de Prestamos");
        System.out.print("Seleccione una opcion: ");

        int opcion = sc.nextInt();

        switch (opcion) {

            case 1:
                Ejercicio1.ejecutar();
                break;
            case 2:
                Ejercicio2.ejecutar();
                break;
            case 3:
                Ejercicio3.ejecutar();
                break;
            case 4:
                Ejercicio4.ejecutar();
                break;    
            case 5:
                Ejercicio5.ejecutar();
                break;
            default:
                System.out.println("Opcion invalida");
        }

        sc.close();
    }
}