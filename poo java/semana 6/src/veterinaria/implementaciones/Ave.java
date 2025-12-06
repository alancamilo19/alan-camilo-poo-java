package veterinaria.implementaciones;
import veterinaria.abstractas.Animal;
import veterinaria.interfaces.Vacunable;

public class Ave extends Animal implements Vacunable {
    public Ave(String nombre, int edad, String raza) {
        super(nombre, edad, raza, 0.5);
    }

    @Override public double calcularCostoConsulta() { return 80000; }
    @Override public String obtenerTipo() { return "Ave exótica"; }
    @Override public String obtenerDescripcion() { return "Ave: " + nombre + " (" + raza + ")"; }

    @Override public boolean necesitaVacuna() { return false; }
    @Override public void aplicarVacuna() { System.out.println(nombre + " no requiere vacunas"); }
    @Override public String obtenerEsquemaVacunacion() { return "Ninguna obligatoria"; }
}