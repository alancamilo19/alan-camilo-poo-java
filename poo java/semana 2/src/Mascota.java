/**
 * Clase Principal del Dominio: Clínica Veterinaria VetCare
 * Representa una mascota registrada en la clínica
 *
 * @author Alan Camilo Romero Giraldo
 * @ficha 3228973B
 * Semana 01 - Introducción a POO
 */
public class Mascota {

    // ========== ATRIBUTOS (5 mínimo) ==========
    private String nombre;
    private String especie;        // Perro, Gato, Ave, etc.
    private int edad;              // En años
    private double peso;           // En kilogramos
    private boolean vacunado;

    // ========== CONSTRUCTOR ==========
    /**
     * Constructor para inicializar una mascota
     * @param nombre Nombre de la mascota
     * @param especie Tipo de animal (Perro, Gato, Ave)
     * @param edad Edad en años
     * @param peso Peso en kilogramos
     */
    public Mascota(String nombre, String especie, int edad, double peso) {
        this.nombre = nombre;
        this.especie = especie;
        this.edad = edad;
        this.peso = peso;
        this.vacunado = false; // Por defecto no vacunado
    }

    // ========== MÉTODOS (4 mínimo) ==========

    /**
     * Método void - Imprime la información completa de la mascota
     */
    public void mostrarInformacion() {
        System.out.println("╔════════════════════════════════════╗");
        System.out.println("║      FICHA DE MASCOTA - VETCARE    ║");
        System.out.println("╚════════════════════════════════════╝");
        System.out.println("Nombre    : " + nombre);
        System.out.println("Especie   : " + especie);
        System.out.println("Edad      : " + edad + " año(s)");
        System.out.println("Peso      : " + peso + " kg");
        System.out.println("Estado    : " + (vacunado ? "✓ VACUNADO" : "⚠ SIN VACUNAR"));
        System.out.println("════════════════════════════════════");
    }

    /**
     * Método que retorna valor calculado
     * Calcula el costo de la consulta según el peso de la mascota
     * @return Costo de la consulta en pesos colombianos
     */
    public double calcularCostoConsulta() {
        double costoBase = 80000.0; // Consulta básica

        // Recargo por tamaño
        if (peso > 30) {
            costoBase += 30000; // Animal grande
        } else if (peso > 15) {
            costoBase += 15000; // Animal mediano
        }

        // Descuento si está vacunado (cliente frecuente)
        if (vacunado) {
            costoBase *= 0.9; // 10% descuento
        }

        return costoBase;
    }

    /**
     * Método que determina si la mascota es cachorro/cría
     * @return true si tiene menos de 2 años
     */
    public boolean esCachorro() {
        return edad < 2;
    }

    /**
     * Método que registra la vacunación de la mascota
     */
    public void registrarVacunacion() {
        this.vacunado = true;
        System.out.println("✓ Vacunación registrada para " + nombre);
    }

    /**
     * Método que actualiza el peso de la mascota
     * @param nuevoPeso Nuevo peso en kilogramos
     */
    public void actualizarPeso(double nuevoPeso) {
        double diferencia = nuevoPeso - this.peso;
        this.peso = nuevoPeso;

        if (diferencia > 0) {
            System.out.println(nombre + " ha aumentado " + diferencia + " kg");
        } else if (diferencia < 0) {
            System.out.println(nombre + " ha disminuido " + Math.abs(diferencia) + " kg");
        } else {
            System.out.println(nombre + " mantiene su peso");
        }
    }

    // ========== GETTER (1 mínimo) ==========
    public String getNombre() {
        return nombre;
    }

    public String getEspecie() {
        return especie;
    }

    // ========== SETTER (1 mínimo) ==========
    public void setVacunado(boolean vacunado) {
        this.vacunado = vacunado;
    }
}