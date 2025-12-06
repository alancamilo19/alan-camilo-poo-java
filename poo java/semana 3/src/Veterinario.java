/**
 * Clase Veterinario - Semana 03
 */
public class Veterinario {

    private String nombre;
    private String especialidad;
    private String licenciaProfesional;
    private int mascotasAtendidas;

    // Constructores
    public Veterinario(String nombre, String especialidad, String licenciaProfesional) {
        setNombre(nombre);
        setEspecialidad(especialidad);
        setLicenciaProfesional(licenciaProfesional);
        this.mascotasAtendidas = 0;
    }

    public Veterinario(String nombre, String especialidad) {
        this(nombre, especialidad, "LIC-PENDIENTE");
    }

    // Validaciones privadas
    private void validarLicencia(String licencia) {
        if (licencia == null || licencia.trim().isEmpty()) {
            throw new IllegalArgumentException("Licencia profesional requerida");
        }
    }

    // Getters
    public String getNombre() { return nombre; }
    public String getEspecialidad() { return especialidad; }
    public String getLicenciaProfesional() { return licenciaProfesional; }
    public int getMascotasAtendidas() { return mascotasAtendidas; }

    // Setters
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) throw new IllegalArgumentException("Nombre obligatorio");
        this.nombre = nombre.trim();
    }

    public void setEspecialidad(String especialidad) {
        if (especialidad == null || especialidad.trim().isEmpty()) throw new IllegalArgumentException("Especialidad requerida");
        this.especialidad = especialidad.trim();
    }

    public void setLicenciaProfesional(String licenciaProfesional) {
        validarLicencia(licenciaProfesional);
        this.licenciaProfesional = licenciaProfesional.trim();
    }

    // Métodos de negocio
    public void atenderMascota(Mascota mascota) {
        mascotasAtendidas++;
        System.out.println("\n► Dr(a). " + nombre + " está atendiendo a: " + mascota.getNombre());
        System.out.println("  Total atendidas: " + mascotasAtendidas);
    }

    public boolean esCirujano() {
        return especialidad.equalsIgnoreCase("Cirugía") || especialidad.equalsIgnoreCase("Cirugia");
    }

    public void mostrarDatos() {
        System.out.println("╔════════════════════════════════════╗");
        System.out.println("║         VETERINARIO - VETCARE      ║");
        System.out.println("╚════════════════════════════════════╝");
        System.out.println("Nombre        : Dr(a). " + nombre);
        System.out.println("Especialidad  : " + especialidad);
        System.out.println("Licencia      : " + licenciaProfesional);
        System.out.println("Atendidas     : " + mascotasAtendidas);
        System.out.println("════════════════════════════════════");
    }

    public double calcularSalario() {
        double base = 4500000.0;
        if (esCirujano()) base += 1500000;
        else if (especialidad.equalsIgnoreCase("Medicina General")) base += 500000;
        return base + (mascotasAtendidas / 50) * 200000;
    }
}