package veterinaria;
import veterinaria.implementaciones.*;
import veterinaria.abstractas.Animal;

public class Main {
    public static void main(String[] args) {
        ClinicaVetCare clinica = new ClinicaVetCare();

        Animal p1 = new Perro("Rex", 5, "Pastor Alemán", 32);
        Animal g1 = new Gato("Luna", 3, "Persa", 4.2, true);
        Animal p2 = new Perro("Canelo", 2, "Chihuahua", 3.5);
        Animal g2 = new Gato("Garfield", 7, "Atigrado", 6.0, false);
        Animal ave = new Ave("Piolín", 1, "Canario");

        clinica.atender(p1);
        clinica.atender(g1);
        clinica.atender(p2);
        clinica.atender(g2);
        clinica.atender(ave);

        clinica.mostrarResumenDia();
    }
}