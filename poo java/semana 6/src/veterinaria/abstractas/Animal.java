package veterinaria.abstractas;

public abstract class Animal {
    protected String nombre;
    protected int edad;
    protected String raza;
    protected double peso;

    public Animal(String nombre, int edad, String raza, double peso) {
        this.nombre = nombre;
        this.edad = edad;
        this.raza = raza;
        this.peso = peso;
    }

    public void mostrarInfoBasica() {
        System.out.println("Nombre: " + nombre + " | Edad: " + edad +
                " años | Raza: " + raza + " | Peso: " + peso + "kg");
    }

    public abstract double calcularCostoConsulta();
    public abstract String obtenerTipo();
    public abstract String obtenerDescripcion();

    public String getNombre() { return nombre; }
    public double getPeso() { return peso; }
}