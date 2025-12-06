package veterinaria.implementaciones;
import veterinaria.abstractas.Animal;
import veterinaria.interfaces.Vacunable;
import veterinaria.interfaces.Desparasitable;

public class Perro extends Animal implements Vacunable, Desparasitable {
    private boolean esGrande;
    private int mesesUltimaDesparasitacion = 6;

    public Perro(String nombre, int edad, String raza, double peso) {
        super(nombre, edad, raza, peso);
        this.esGrande = peso > 10;
    }

    @Override public double calcularCostoConsulta() { return esGrande ? 72000 : 60500; }
    @Override public String obtenerTipo() { return "Perro " + (esGrande ? "Grande" : "Pequeño"); }
    @Override public String obtenerDescripcion() { return obtenerTipo() + ": " + nombre; }

    @Override public boolean necesitaVacuna() { return edad >= 1; }
    @Override public void aplicarVacuna() { System.out.println(nombre + " vacunado (rabia + parvovirus)"); }
    @Override public String obtenerEsquemaVacunacion() { return "Anual: Rabia + Polivalente"; }

    @Override public void desparasitar() {
        System.out.println(nombre + " desparasitado con tableta");
        mesesUltimaDesparasitacion = 0;
    }
    @Override public int getMesesUltimaDesparasitacion() { return mesesUltimaDesparasitacion; }
}