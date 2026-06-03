package resol.CerlianiF.ejercicio2;

public class Ejercicio2 {

    public static void ejecutar() {

        Auto auto = new Auto("Toyota", 8000, 4);
        Moto moto = new Moto("Honda", 2500, 150);

        System.out.println("=== AUTO ===");
        int faltanAuto = auto.proximoServicio() - auto.getKilometraje();

        System.out.println("Kilometraje actual: " + auto.getKilometraje());
        System.out.println("Faltan " + faltanAuto + " km para el service");

        auto.setKilometraje(auto.getKilometraje() + faltanAuto);

        if (auto.getKilometraje() == auto.proximoServicio()) {
            auto.realizarRevision();
        }

        System.out.println();

        System.out.println("=== MOTO ===");
        int faltanMoto = moto.proximoServicio() - moto.getKilometraje();

        System.out.println("Kilometraje actual: " + moto.getKilometraje());
        System.out.println("Faltan " + faltanMoto + " km para el service");

        moto.setKilometraje(moto.getKilometraje() + faltanMoto);

        if (moto.getKilometraje() == moto.proximoServicio()) {
            moto.realizarRevision();
        }
    }
}