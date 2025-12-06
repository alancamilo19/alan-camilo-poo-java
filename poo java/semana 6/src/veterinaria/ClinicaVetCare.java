package veterinaria;

import veterinaria.abstractas.Animal;
import veterinaria.interfaces.*;
import java.util.ArrayList;

public class ClinicaVetCare {
    private ArrayList<Animal> pacientes = new ArrayList<>();

    public void atender(Animal a) {
        pacientes.add(a);
        System.out.println("Atendiendo: " + a.obtenerDescripcion());
    }

    public void mostrarResumenDia() {
        System.out.println("\n=== RESUMEN DEL DÍA - VETCARE ===\n");
        for (Animal a : pacientes) {
            a.mostrarInfoBasica();
            System.out.println("Tipo: " + a.obtenerTipo());
            System.out.printf("Costo: $%,.0f%n", a.calcularCostoConsulta());

            if (a instanceof Vacunable v && v.necesitaVacuna()) {
                v.aplicarVacuna();
            }
            if (a instanceof Desparasitable d) {
                d.desparasitar();
            }
            if (a instanceof Esterilizable e && !e.estaEsterilizado()) {
                e.realizarEsterilizacion();
            }
            System.out.println("---");
        }
    }
}