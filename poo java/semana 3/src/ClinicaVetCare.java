import java.util.ArrayList;

/**
 * Clase Gestora: Sistema de Gestión de la Clínica
 * Clínica Veterinaria VetCare
 *
 * @author Alan Camilo Romero Giraldo
 * @ficha 3228973B
 * Semana 02 - Clases y Objetos con ArrayList
 */
public class ClinicaVetCare {

    // ========== ATRIBUTOS ==========
    private String nombre;
    private String ubicacion;
    private ArrayList<Cita> citas;
    private ArrayList<Mascota> mascotas;
    private ArrayList<Veterinario> veterinarios;
    private ArrayList<Dueno> duenos;

    // ========== CONSTRUCTOR ==========
    /**
     * Constructor de la clínica
     * @param nombre Nombre de la clínica
     * @param ubicacion Ubicación de la clínica
     */
    public ClinicaVetCare(String nombre, String ubicacion) {
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.citas = new ArrayList<>();
        this.mascotas = new ArrayList<>();
        this.veterinarios = new ArrayList<>();
        this.duenos = new ArrayList<>();
    }

    // ========== MÉTODOS PARA AGREGAR ==========

    /**
     * Agrega una nueva cita al sistema
     * @param cita Cita a agregar
     */
    public void agregarCita(Cita cita) {
        citas.add(cita);
        System.out.println("✓ Cita agendada exitosamente");
    }

    /**
     * Registra una nueva mascota
     * @param mascota Mascota a registrar
     */
    public void registrarMascota(Mascota mascota) {
        mascotas.add(mascota);
        System.out.println("✓ Mascota registrada: " + mascota.getNombre());
    }

    /**
     * Agrega un veterinario al equipo
     * @param veterinario Veterinario a agregar
     */
    public void agregarVeterinario(Veterinario veterinario) {
        veterinarios.add(veterinario);
        System.out.println("✓ Veterinario agregado: Dr(a). " + veterinario.getNombre());
    }

    /**
     * Registra un nuevo dueno cliente
     * @param dueno Dueno a registrar
     */
    public void registrarDueno(Dueno dueno) {
        duenos.add(dueno);
        System.out.println("✓ Cliente registrado: " + dueno.getNombre());
    }

    // ========== MÉTODOS PARA MOSTRAR ==========

    /**
     * Muestra todas las citas programadas
     */
    public void mostrarTodasCitas() {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║      LISTADO DE CITAS - " + nombre + "      ║");
        System.out.println("╚════════════════════════════════════════════╝\n");

        if (citas.isEmpty()) {
            System.out.println("No hay citas programadas.");
        } else {
            for (int i = 0; i < citas.size(); i++) {
                System.out.println((i + 1) + ". " + citas.get(i).obtenerResumenCorto());
            }
        }
    }

    /**
     * Muestra el listado de mascotas registradas
     */
    public void mostrarMascotasRegistradas() {
        System.out.println("\n═══ MASCOTAS REGISTRADAS ═══");
        if (mascotas.isEmpty()) {
            System.out.println("No hay mascotas registradas.");
        } else {
            for (Mascota m : mascotas) {
                System.out.println("• " + m.getNombre() + " (" + m.getEspecie() + ")");
            }
        }
    }

    /**
     * Muestra el equipo veterinario
     */
    public void mostrarEquipoVeterinario() {
        System.out.println("\n═══ EQUIPO VETERINARIO ═══");
        if (veterinarios.isEmpty()) {
            System.out.println("No hay veterinarios registrados.");
        } else {
            for (Veterinario v : veterinarios) {
                System.out.println("• Dr(a). " + v.getNombre() + " - " + v.getEspecialidad());
            }
        }
    }

    // ========== MÉTODOS DE CONTEO ==========

    /**
     * Cuenta el total de citas
     * @return Número de citas
     */
    public int contarCitas() {
        return citas.size();
    }

    /**
     * Cuenta las citas pendientes
     * @return Número de citas no realizadas
     */
    public int contarCitasPendientes() {
        int pendientes = 0;
        for (Cita cita : citas) {
            if (!cita.isRealizada()) {
                pendientes++;
            }
        }
        return pendientes;
    }

    /**
     * Cuenta total de mascotas registradas
     * @return Número de mascotas
     */
    public int contarMascotas() {
        return mascotas.size();
    }

    // ========== MÉTODOS DE BÚSQUEDA ==========

    /**
     * Busca una mascota por nombre
     * @param nombre Nombre de la mascota
     * @return Mascota encontrada o null
     */
    public Mascota buscarMascotaPorNombre(String nombre) {
        for (Mascota m : mascotas) {
            if (m.getNombre().equalsIgnoreCase(nombre)) {
                return m;
            }
        }
        return null;
    }

    /**
     * Calcula ingresos totales de todas las citas
     * @return Total de ingresos
     */
    public double calcularIngresosTotales() {
        double total = 0;
        for (Cita cita : citas) {
            total += cita.calcularCostoTotal();
        }
        return total;
    }

    /**
     * Muestra un reporte completo de la clínica
     */
    public void mostrarReporteCompleto() {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║      REPORTE GENERAL - " + nombre + "       ║");
        System.out.println("║      " + ubicacion + "                      ║");
        System.out.println("╚════════════════════════════════════════════╝");
        System.out.println("Total Citas         : " + contarCitas());
        System.out.println("Citas Pendientes    : " + contarCitasPendientes());
        System.out.println("Mascotas Registradas: " + contarMascotas());
        System.out.println("Veterinarios        : " + veterinarios.size());
        System.out.println("Clientes            : " + duenos.size());
        System.out.println("Ingresos Estimados  : $" + String.format("%,.0f", calcularIngresosTotales()));
        System.out.println("════════════════════════════════════════════");
    }

    // ========== GETTERS ==========

    public String getNombre() {
        return nombre;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public ArrayList<Cita> getCitas() {
        return citas;
    }
}