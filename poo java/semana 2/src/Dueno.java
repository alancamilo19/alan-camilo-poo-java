/**
 * Clase Nueva 1: Dueno de Mascota
 * Clínica Veterinaria VetCare
 *
 * @author Alan Camilo Romero Giraldo
 * @ficha 3228973B
 * Semana 02 - Clases y Objetos
 */
public class Dueno {

    // ========== ATRIBUTOS ==========
    private String nombre;
    private String telefono;
    private String direccion;
    private String email;

    // ========== CONSTRUCTOR ==========
    /**
     * Constructor completo para inicializar un dueño
     * @param nombre Nombre completo del dueño
     * @param telefono Número de contacto
     * @param direccion Dirección de residencia
     * @param email Correo electrónico
     */
    public Dueno(String nombre, String telefono, String direccion, String email) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.direccion = direccion;
        this.email = email;
    }

    // ========== MÉTODOS DE NEGOCIO ==========

    /**
     * Muestra la información completa del dueño
     */
    public void mostrarInformacion() {
        System.out.println("╔════════════════════════════════════╗");
        System.out.println("║     INFORMACIÓN DEL DUEÑO          ║");
        System.out.println("╚════════════════════════════════════╝");
        System.out.println("Nombre     : " + nombre);
        System.out.println("Teléfono   : " + telefono);
        System.out.println("Dirección  : " + direccion);
        System.out.println("Email      : " + email);
        System.out.println("════════════════════════════════════");
    }

    /**
     * Verifica si el teléfono es celular (inicia con 3)
     * @return true si es celular
     */
    public boolean tieneCelular() {
        return telefono != null && telefono.startsWith("3");
    }

    /**
     * Genera un código único de cliente
     * @return Código basado en las iniciales y teléfono
     */
    public String generarCodigoCliente() {
        String iniciales = "";
        if (nombre != null && !nombre.isEmpty()) {
            String[] partes = nombre.split(" ");
            for (String parte : partes) {
                if (!parte.isEmpty()) {
                    iniciales += parte.charAt(0);
                }
            }
        }
        String ultimos4 = telefono.length() >= 4 ?
                telefono.substring(telefono.length() - 4) : telefono;
        return iniciales.toUpperCase() + "-" + ultimos4;
    }

    // ========== GETTERS ==========

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public String getEmail() {
        return email;
    }

    // ========== SETTERS ==========

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}