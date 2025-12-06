public class Mascota {
    protected String nombre;
    protected int edad;
    protected String raza;
    protected double peso;
    protected double costoBase;

    public Mascota(String nombre, int edad, String raza, double peso, double costoBase) {
        this.nombre = nombre;
        this.edad = edad;
        this.raza = raza;
        this.peso = peso;
        this.costoBase = costoBase;
    }

    public void mostrarInfo() {
        System.out.println("Mascota : " + nombre);
        System.out.println("Edad    : " + edad + " años");
        System.out.println("Raza    : " + raza);
        System.out.println("Peso    : " + peso + " kg");
    }

    public double calcularCostoConsulta() {
        return costoBase;
    }

    // MÉTODOS NUEVOS PARA POLIMORFISMO
    public String obtenerDescripcion() {
        return "Mascota genérica: " + nombre + " (" + raza + ")";
    }

    public double aplicarDescuentoFrecuente() {
        return 0;
    }

    // Getters
    public String getNombre() { return nombre; }
    public double getPeso() { return peso; }
    public double getCostoBase() { return costoBase; }
}
