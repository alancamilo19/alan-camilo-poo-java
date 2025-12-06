package veterinaria.implementaciones;
import veterinaria.abstractas.Animal;
import veterinaria.interfaces.*;

public class Gato extends Animal implements Vacunable, Desparasitable, Esterilizable {
    private boolean esterilizado;

    public Gato(String nombre, int edad, String raza, double peso, boolean esterilizado) {
        super(nombre, edad, raza, peso);
        this.esterilizado = esterilizado;
    }

    @Override public double calcularCostoConsulta() { return esterilizado ? 42500 : 52000; }
    @Override public String obtenerTipo() { return "Gato"; }
    @Override public String obtenerDescripcion() { return "Gato (" + (esterilizado ? "Esterilizado" : "No esterilizado") + "): " + nombre; }

    @Override public boolean necesitaVacuna() { return true; }
    @Override public void aplicarVacuna() { System.out.println(nombre + " vacunado (triple felina)"); }
    @Override public String obtenerEsquemaVacunacion() { return "Triple felina + Leucemia"; }

    @Override public void desparasitar() { System.out.println(nombre + " desparasitado con pipeta"); }
    @Override public int getMesesUltimaDesparasitacion() { return 3; }

    @Override public boolean estaEsterilizado() { return esterilizado; }
    @Override public void realizarEsterilizacion() {
        esterilizado = true;
        System.out.println(nombre + " ha sido esterilizado");
    }
}