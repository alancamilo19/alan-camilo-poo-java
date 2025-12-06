import java.util.ArrayList;

public class ClinicaVetCare {
    private String nombre;
    private ArrayList<Mascota> pacientes;

    public ClinicaVetCare(String nombre) {
        this.nombre = nombre;
        this.pacientes = new ArrayList<>();
    }

    // SOBRECARGA (3 versiones)
    public Mascota buscarMascota(String nombre) {
        for (Mascota m : pacientes) {
            if (m.getNombre().equalsIgnoreCase(nombre)) return m;
        }
        return null;
    }

    public ArrayList<Mascota> buscarMascota(Class<?> tipo) {
        ArrayList<Mascota> resultado = new ArrayList<>();
        for (Mascota m : pacientes) {
            if (tipo.isInstance(m)) resultado.add(m);
        }
        return resultado;
    }

    public ArrayList<Mascota> buscarMascota(double pesoMinimo) {
        ArrayList<Mascota> resultado = new ArrayList<>();
        for (Mascota m : pacientes) {
            if (m.getPeso() >= pesoMinimo) resultado.add(m);
        }
        return resultado;
    }

    // MÉTODOS POLIMÓRFICOS
    public void atenderMascota(Mascota mascota) {
        pacientes.add(mascota);
        System.out.println("Atendiendo a: " + mascota.obtenerDescripcion());
    }

    public void mostrarTodosLosPacientes() {
        System.out.println("\n=== PACIENTES DE " + nombre.toUpperCase() + " ===");
        for (Mascota m : pacientes) {
            System.out.println(m.obtenerDescripcion());
            System.out.printf("   → Costo consulta: $%,.0f%n", m.calcularCostoConsulta());
            double desc = m.aplicarDescuentoFrecuente();
            if (desc > 0) System.out.printf("   → Descuento frecuente: $%,.0f%n", desc);
            System.out.println();
        }
    }

    public double calcularRecaudacionTotal() {
        double total = 0;
        for (Mascota m : pacientes) total += m.calcularCostoConsulta();
        return total;
    }
}