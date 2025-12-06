/**
 * Clase Nueva 2: Cita Veterinaria (con relaciones)
 * Clínica Veterinaria VetCare
 *
 * @author Alan Camilo Romero Giraldo
 * @ficha 3228973B
 * Semana 02 - Clases y Objetos
 */
public class Cita {

    // ========== ATRIBUTOS ==========
    private Mascota mascota;        // Relación con Mascota
    private Veterinario veterinario; // Relación con Veterinario
    private Dueno dueño;            // Relación con Dueño
    private String fecha;           // Formato: "DD/MM/YYYY"
    private String hora;            // Formato: "HH:MM"
    private String motivo;
    private boolean realizada;

    // ========== CONSTRUCTOR ==========
    /**
     * Constructor completo para crear una cita
     * @param mascota Mascota que será atendida
     * @param veterinario Veterinario que atenderá
     * @param dueno Dueño de la mascota
     * @param fecha Fecha de la cita
     * @param hora Hora de la cita
     * @param motivo Razón de la consulta
     */
    public Cita(Mascota mascota, Veterinario veterinario, Dueno dueno,
                String fecha, String hora, String motivo) {
        this.mascota = mascota;
        this.veterinario = veterinario;
        this.dueño = dueno;
        this.fecha = fecha;
        this.hora = hora;
        this.motivo = motivo;
        this.realizada = false;
    }

    // ========== MÉTODOS DE NEGOCIO ==========

    /**
     * Calcula el costo total de la cita
     * @return Costo incluyendo consulta y posibles recargos
     */
    public double calcularCostoTotal() {
        double costoBase = mascota.calcularCostoConsulta();

        // Recargo si es cirujano
        if (veterinario.esCirujano()) {
            costoBase += 50000;
        }

        return costoBase;
    }

    /**
     * Muestra el resumen de la cita
     */
    public void mostrarResumen() {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║           RESUMEN DE CITA - VETCARE        ║");
        System.out.println("╚════════════════════════════════════════════╝");
        System.out.println("Fecha/Hora  : " + fecha + " a las " + hora);
        System.out.println("Mascota     : " + mascota.getNombre() + " (" + mascota.getEspecie() + ")");
        System.out.println("Dueño       : " + dueño.getNombre());
        System.out.println("Teléfono    : " + dueño.getTelefono());
        System.out.println("Veterinario : Dr(a). " + veterinario.getNombre());
        System.out.println("Especialidad: " + veterinario.getEspecialidad());
        System.out.println("Motivo      : " + motivo);
        System.out.println("Costo Total : $" + String.format("%,.0f", calcularCostoTotal()));
        System.out.println("Estado      : " + (realizada ? "✓ REALIZADA" : "⏱ PENDIENTE"));
        System.out.println("════════════════════════════════════════════");
    }

    /**
     * Marca la cita como realizada
     */
    public void marcarRealizada() {
        this.realizada = true;
        veterinario.atenderMascota(mascota);
        System.out.println("✓ Cita marcada como realizada");
    }

    /**
     * Obtiene un resumen corto de la cita
     * @return String con información resumida
     */
    public String obtenerResumenCorto() {
        return fecha + " " + hora + " - " + mascota.getNombre() +
                " con Dr(a). " + veterinario.getNombre();
    }

    // ========== GETTERS ==========

    public Mascota getMascota() {
        return mascota;
    }

    public Veterinario getVeterinario() {
        return veterinario;
    }

    public Dueno getDueño() {
        return dueño;
    }

    public String getFecha() {
        return fecha;
    }

    public String getHora() {
        return hora;
    }

    public String getMotivo() {
        return motivo;
    }

    public boolean isRealizada() {
        return realizada;
    }

    // ========== SETTERS ==========

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }

    public void setRealizada(boolean realizada) {
        this.realizada = realizada;
    }
}