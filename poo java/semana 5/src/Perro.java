public class Perro extends Mascota {
    private boolean esGrande;

    public Perro(String nombre, int edad, String raza, double peso, double costoBase) {
        super(nombre, edad, raza, peso, costoBase);
        this.esGrande = peso > 10;
    }

    @Override
    public double calcularCostoConsulta() {
        double suplemento = esGrande ? costoBase * 0.20 : costoBase * 0.10;
        return costoBase + suplemento;
    }

    @Override
    public String obtenerDescripcion() {
        return "Perro " + (esGrande ? "Grande" : "Pequeño") + ": " + nombre + " - " + raza;
    }

    @Override
    public double aplicarDescuentoFrecuente() {
        return esGrande ? 5000 : 3000;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Tipo    : Perro " + (esGrande ? "(Grande)" : "(Pequeño)"));
    }
}