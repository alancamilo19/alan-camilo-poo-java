import java.util.ArrayList;

public class ClinicaVetCare {
    private String nombreClinica;
    private ArrayList<Cita> citasDelDia;

    public ClinicaVetCare(String nombreClinica) {
        this.nombreClinica = nombreClinica;
        this.citasDelDia = new ArrayList<>();
    }

    public void agregarCita(Cita cita) {
        citasDelDia.add(cita);
        System.out.println("Cita agendada para " + cita.getMascota().getNombre());
    }

    public void mostrarResumenDia() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("         CLÍNICA VETERINARIA " + nombreClinica.toUpperCase());
        System.out.println("=".repeat(60));

        if (citasDelDia.isEmpty()) {
            System.out.println("No hay citas programadas hoy.");
        } else {
            double total = 0;
            for (Cita c : citasDelDia) {
                c.mostrarDetalleCita();
                total += c.getMascota().calcularCostoConsulta();
            }
            System.out.printf("%nTOTAL RECAUDADO HOY: $%,.0f pesos%n", total);
        }
        System.out.println("=".repeat(60));
    }
}