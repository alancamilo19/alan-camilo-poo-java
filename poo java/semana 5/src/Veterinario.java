
import java.util.ArrayList;  // Si usas listas

public class Veterinario {
    private String nombre;
    private String especialidad;
    private ArrayList<Mascota> pacientesAtendidos;  // Ahora sí encuentra Mascota

    public Veterinario(String nombre, String especialidad) {
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.pacientesAtendidos = new ArrayList<>();
    }

    // Método para atender una mascota (puedes usarlo o no)
    public void atenderMascota(Mascota mascota) {
        pacientesAtendidos.add(mascota);
        System.out.println("El Dr. " + nombre + " está atendiendo a " + mascota.getNombre());
    }

    // Método para mostrar historial (opcional, queda muy pro)
    public void mostrarHistorial() {
        System.out.println("\nHistorial del Dr. " + nombre + " (" + especialidad + "):");
        if (pacientesAtendidos.isEmpty()) {
            System.out.println("  → Aún no ha atendido pacientes hoy.");
        } else {
            for (Mascota m : pacientesAtendidos) {
                System.out.print("  → " + m.getNombre() + " (" + m.getClass().getSimpleName() + ") - $");
                System.out.printf("%.0f%n", m.calcularCostoConsulta());
            }
        }
    }

    // Getters
    public String getNombre() {
        return nombre;
    }
}