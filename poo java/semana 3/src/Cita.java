/**
 * Clase Cita - Clínica Veterinaria VetCare
 * Semana 03: Encapsulación completa + constructores sobrecargados + todos los métodos del Main
 *
 * @author Alan Camilo Romero Giraldo
 * @ficha 3228973B
 */
public class Cita {

    private Mascota mascota;
    private Veterinario veterinario;
    private Dueno dueño;
    private String fecha;      // DD/MM/YYYY
    private String hora;       // HH:MM
    private String motivo;
    private boolean realizada;

    // ===================== CONSTRUCTORES =====================
    public Cita(Mascota mascota, Veterinario veterinario, Dueno dueño,
                String fecha, String hora, String motivo) {
        setMascota(mascota);
        setVeterinario(veterinario);
        setDueño(dueño);
        setFecha(fecha);
        setHora(hora);
        setMotivo(motivo);
        this.realizada = false;
    }

    public Cita(Mascota mascota, Veterinario veterinario, Dueno dueño, String motivo) {
        this(mascota, veterinario, dueño, "POR DEFINIR", "POR DEFINIR", motivo);
    }

    // ===================== VALIDACIONES PRIVADAS =====================
    private void validarFecha(String fecha) {
        if (fecha == null || !fecha.matches("\\d{2}/\\d{2}/\\d{4}")) {
            throw new IllegalArgumentException("Fecha debe tener formato DD/MM/YYYY");
        }
    }

    private void validarHora(String hora) {
        if (hora == null || !hora.matches("\\d{2}:\\d{2}")) {
            throw new IllegalArgumentException("Hora debe tener formato HH:MM");
        }
    }

    // ===================== GETTERS & SETTERS =====================
    public Mascota getMascota() { return mascota; }
    public void setMascota(Mascota mascota) {
        if (mascota == null) throw new IllegalArgumentException("Mascota requerida");
        this.mascota = mascota;
    }

    public Veterinario getVeterinario() { return veterinario; }
    public void setVeterinario(Veterinario veterinario) {
        if (veterinario == null) throw new IllegalArgumentException("Veterinario requerido");
        this.veterinario = veterinario;
    }

    public Dueno getDueño() { return dueño; }
    public void setDueño(Dueno dueño) {
        if (dueño == null) throw new IllegalArgumentException("Dueño requerido");
        this.dueño = dueño;
    }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) {
        validarFecha(fecha);
        this.fecha = fecha;
    }

    public String getHora() { return hora; }
    public void setHora(String hora) {
        validarHora(hora);
        this.hora = hora;
    }

    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) {
        if (motivo == null || motivo.trim().isEmpty())
            throw new IllegalArgumentException("Motivo de la cita obligatorio");
        this.motivo = motivo.trim();
    }

    public boolean isRealizada() { return realizada; }
    public void setRealizada(boolean realizada) { this.realizada = realizada; }

    // ===================== MÉTODOS DE NEGOCIO =====================

    public double calcularCostoTotal() {
        double costoBase = mascota.calcularCostoConsulta();
        if (veterinario.esCirujano()) {
            costoBase += 50000;
        }
        return costoBase;
    }

    /** MÉTODO QUE TE FALTABA - RESUMEN BONITO */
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
        System.out.println("Estado      : " + (realizada ? "REALIZADA" : "PENDIENTE"));
        System.out.println("════════════════════════════════════════════");
    }

    public void marcarRealizada() {
        this.realizada = true;
        veterinario.atenderMascota(mascota);
        System.out.println("Cita marcada como realizada");
    }

    public String obtenerResumenCorto() {
        return fecha + " " + hora + " - " + mascota.getNombre() +
                " con Dr(a). " + veterinario.getNombre();
    }
}