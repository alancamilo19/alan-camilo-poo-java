/**
 * Clase Secundaria del Dominio: Clínica Veterinaria VetCare
 * Representa un veterinario que trabaja en la clínica
 *
 * @author Alan Camilo Romero Giraldo
 * @ficha 3228973B
 * Semana 01 - Introducción a POO
 */
public class Veterinario {

    // ========== ATRIBUTOS (4 mínimo) ==========
    private String nombre;
    private String especialidad;     // Cirugía, Medicina General, Dermatología
    private String licenciaProfesional;
    private int mascotasAtendidas;

    // ========== CONSTRUCTOR ==========
    /**
     * Constructor para inicializar un veterinario
     * @param nombre Nombre completo del veterinario
     * @param especialidad Área de especialización
     * @param licenciaProfesional Número de licencia profesional
     */
    public Veterinario(String nombre, String especialidad, String licenciaProfesional) {
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.licenciaProfesional = licenciaProfesional;
        this.mascotasAtendidas = 0;
    }

    // ========== MÉTODOS (3 mínimo) ==========

    /**
     * Método void - Muestra la información del veterinario
     */
    public void mostrarDatos() {
        System.out.println("╔════════════════════════════════════╗");
        System.out.println("║    VETERINARIO - VETCARE           ║");
        System.out.println("╚════════════════════════════════════╝");
        System.out.println("Nombre        : Dr(a). " + nombre);
        System.out.println("Especialidad  : " + especialidad);
        System.out.println("Licencia Prof.: " + licenciaProfesional);
        System.out.println("Mascotas      : " + mascotasAtendidas + " atendidas");
        System.out.println("════════════════════════════════════");
    }

    /**
     * Registra la atención de una mascota
     * @param mascota Mascota que fue atendida
     */
    public void atenderMascota(Mascota mascota) {
        mascotasAtendidas++;
        System.out.println("\n► Dr(a). " + nombre + " está atendiendo a: " + mascota.getNombre());
        System.out.println("  Especialidad: " + especialidad);
        System.out.println("  Total atendidas hoy: " + mascotasAtendidas);
    }

    /**
     * Verifica si el veterinario es especialista en cirugía
     * @return true si la especialidad es Cirugía
     */
    public boolean esCirujano() {
        return especialidad.equalsIgnoreCase("Cirugía") ||
                especialidad.equalsIgnoreCase("Cirugia");
    }

    /**
     * Calcula el salario mensual del veterinario
     * @return Salario en pesos colombianos
     */
    public double calcularSalario() {
        double salarioBase = 4500000.0; // Salario base

        // Bonificación por especialidad
        if (esCirujano()) {
            salarioBase += 1500000; // Bonificación cirujano
        } else if (especialidad.equalsIgnoreCase("Medicina General")) {
            salarioBase += 500000;
        }

        // Bonificación por productividad (por cada 50 mascotas)
        int bono = (mascotasAtendidas / 50) * 200000;

        return salarioBase + bono;
    }

    // ========== GETTERS ==========
    public String getNombre() {
        return nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public int getMascotasAtendidas() {
        return mascotasAtendidas;
    }
}
