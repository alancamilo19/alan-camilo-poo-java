/**
 * Clase Mascota - Clínica Veterinaria VetCare
 * Semana 03: Encapsulación completa + constructores sobrecargados
 *
 * @author Alan Camilo Romero Giraldo
 * @ficha 3228973B
 */
public class Mascota {

    // ========== ATRIBUTOS (todos private) ==========
    private String nombre;
    private String especie;
    private int edad;
    private double peso;
    private boolean vacunado;

    // ========== CONSTRUCTORES SOBRECARGADOS ==========

    /** Constructor completo */
    public Mascota(String nombre, String especie, int edad, double peso, boolean vacunado) {
        setNombre(nombre);
        setEspecie(especie);
        setEdad(edad);
        setPeso(peso);
        this.vacunado = vacunado;
    }

    /** Constructor sin estado de vacunación (por defecto false) */
    public Mascota(String nombre, String especie, int edad, double peso) {
        this(nombre, especie, edad, peso, false);
    }

    /** Constructor mínimo (solo nombre y especie) */
    public Mascota(String nombre, String especie) {
        this(nombre, especie, 0, 0.0, false);
    }

    // ========== MÉTODOS PRIVADOS AUXILIARES ==========
    private void validarNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la mascota no puede ser nulo ni vacío");
        }
    }

    private void validarEspecie(String especie) {
        if (especie == null || especie.trim().isEmpty()) {
            throw new IllegalArgumentException("La especie no puede ser nula ni vacía");
        }
    }

    // ========== GETTERS ==========
    public String getNombre() {
        return nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public int getEdad() {
        return edad;
    }

    public double getPeso() {
        return peso;
    }

    public boolean isVacunado() {
        return vacunado;
    }

    // ========== SETTERS CON VALIDACIÓN ==========
    public void setNombre(String nombre) {
        validarNombre(nombre);
        this.nombre = nombre.trim();
    }

    public void setEspecie(String especie) {
        validarEspecie(especie);
        this.especie = especie.trim();
    }

    public void setEdad(int edad) {
        if (edad < 0 || edad > 30) {
            throw new IllegalArgumentException("La edad debe estar entre 0 y 30 años");
        }
        this.edad = edad;
    }

    public void setPeso(double peso) {
        if (peso <= 0 || peso > 200) {
            throw new IllegalArgumentException("El peso debe ser mayor a 0 y razonable (máx 200 kg)");
        }
        this.peso = peso;
    }

    public void setVacunado(boolean vacunado) {
        this.vacunado = vacunado;
    }

    // ========== MÉTODOS DE NEGOCIO (sin cambios funcionales) ==========
    public void mostrarInformacion() {
        System.out.println("╔════════════════════════════════════╗");
        System.out.println("║      FICHA DE MASCOTA - VETCARE    ║");
        System.out.println("╚════════════════════════════════════╝");
        System.out.println("Nombre    : " + nombre);
        System.out.println("Especie   : " + especie);
        System.out.println("Edad      : " + edad + " año(s)");
        System.out.println("Peso      : " + String.format("%.1f", peso) + " kg");
        System.out.println("Estado    : " + (vacunado ? "VACUNADO" : "SIN VACUNAR"));
        System.out.println("════════════════════════════════════");
    }

    public double calcularCostoConsulta() {
        double costoBase = 80000.0;
        if (peso > 30) costoBase += 30000;
        else if (peso > 15) costoBase += 15000;
        if (vacunado) costoBase *= 0.9;
        return costoBase;
    }

    public boolean esCachorro() {
        return edad < 2;
    }

    public void registrarVacunacion() {
        this.vacunado = true;
        System.out.println("Vacunación registrada para " + nombre);
    }

    public void actualizarPeso(double nuevoPeso) {
        setPeso(nuevoPeso); // reutiliza validación
        double diferencia = nuevoPeso - this.peso;
        if (diferencia > 0) {
            System.out.println(nombre + " ha aumentado " + diferencia + " kg");
        } else if (diferencia < 0) {
            System.out.println(nombre + " ha bajado " + Math.abs(diferencia) + " kg");
        } else {
            System.out.println(nombre + " mantiene su peso");
        }
    }
}