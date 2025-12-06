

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

    // MÉTODO QUE ESPERA TU CLASE Cita
    public double calcularCostoConsulta() {
        return costoBase;
    }

    // Getters necesarios
    public String getNombre() { return nombre; }
    public double getCostoBase() { return costoBase; }
}