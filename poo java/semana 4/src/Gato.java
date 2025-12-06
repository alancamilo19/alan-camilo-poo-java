

public class Gato extends Mascota {
    private boolean esterilizado;

    public Gato(String nombre, int edad, String raza, double peso, double costoBase, boolean esterilizado) {
        super(nombre, edad, raza, peso, costoBase);
        this.esterilizado = esterilizado;
    }

    @Override
    public double calcularCostoConsulta() {
        double descuento = esterilizado ? costoBase * 0.15 : 0;
        return costoBase - descuento;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Tipo    : Gato " + (esterilizado ? "(Esterilizado)" : "(No esterilizado)"));
    }
}