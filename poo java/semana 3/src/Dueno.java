/**
 * Clase Dueño - Clínica Veterinaria VetCare
 * Semana 03: Encapsulación + constructores sobrecargados
 *
 * @author Alan Camilo Romero Giraldo
 * @ficha 3228973B
 */
public class Dueno {

    private String nombre;
    private String telefono;
    private String direccion;
    private String email;

    // ===================== CONSTRUCTORES =====================
    public Dueno(String nombre, String telefono, String direccion, String email) {
        setNombre(nombre);
        setTelefono(telefono);
        setDireccion(direccion);
        setEmail(email);
    }

    public Dueno(String nombre, String telefono) {
        this(nombre, telefono, "Sin dirección registrada", "sin-email@vetcare.com");
    }

    public Dueno(String nombre) {
        this(nombre, "3000000000");
    }

    // ===================== VALIDACIONES PRIVADAS =====================
    private void validarNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del dueño es obligatorio");
        }
    }

    private void validarTelefono(String telefono) {
        if (telefono == null || !telefono.matches("\\d{10}")) {
            throw new IllegalArgumentException("Teléfono debe tener 10 dígitos numéricos");
        }
    }

    private void validarEmail(String email) {
        if (email == null || !email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$")) {
            throw new IllegalArgumentException("Formato de email inválido");
        }
    }

    // ===================== GETTERS =====================
    public String getNombre() { return nombre; }
    public String getTelefono() { return telefono; }
    public String getDireccion() { return direccion; }
    public String getEmail() { return email; }

    // ===================== SETTERS CON VALIDACIÓN =====================
    public void setNombre(String nombre) {
        validarNombre(nombre);
        this.nombre = nombre.trim();
    }

    public void setTelefono(String telefono) {
        validarTelefono(telefono);
        this.telefono = telefono;
    }

    public void setDireccion(String direccion) {
        this.direccion = (direccion == null || direccion.trim().isEmpty())
                ? "Sin dirección registrada"
                : direccion.trim();
    }

    public void setEmail(String email) {
        validarEmail(email);
        this.email = email.toLowerCase().trim();
    }

    // ===================== MÉTODOS DE NEGOCIO =====================
    public void mostrarInformacion() {
        System.out.println("╔════════════════════════════════════╗");
        System.out.println("║        INFORMACIÓN DEL DUEÑO       ║");
        System.out.println("╚════════════════════════════════════╝");
        System.out.println("Nombre     : " + nombre);
        System.out.println("Teléfono   : " + telefono);
        System.out.println("Dirección  : " + direccion);
        System.out.println("Email      : " + email);
        System.out.println("════════════════════════════════════");
    }

    public boolean tieneCelular() {
        return telefono.startsWith("3");
    }

    public String generarCodigoCliente() {
        String iniciales = "";
        String[] partes = nombre.split(" ");
        for (String p : partes) {
            if (!p.isEmpty()) iniciales += p.charAt(0);
        }
        String ultimos4 = telefono.substring(telefono.length() - 4);
        return iniciales.toUpperCase() + "-" + ultimos4;
    }
}