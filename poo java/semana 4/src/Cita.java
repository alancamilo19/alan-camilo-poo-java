public class Cita {
    private String fecha;
    private String veterinario;
    private Mascota mascota;

    public Cita(String fecha, String veterinario, Mascota mascota) {
        this.fecha = fecha;
        this.veterinario = veterinario;
        this.mascota = mascota;
    }

    public void mostrarDetalleCita() {
        System.out.println("\n=== CITA ===");
        System.out.println("Fecha       : " + fecha);
        System.out.println("Veterinario : " + veterinario);
        mascota.mostrarInfo();
        System.out.printf("Costo       : $%,.0f%n", mascota.calcularCostoConsulta());
        System.out.println("============");
    }

    // Este getter es el que necesitaba ClinicaVetCare
    public Mascota getMascota() {
        return mascota;
    }
}