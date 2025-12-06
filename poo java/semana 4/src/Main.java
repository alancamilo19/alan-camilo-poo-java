

public class Main {
    public static void main(String[] args) {
        Mascota[] pacientes = new Mascota[4];

        pacientes[0] = new Perro("Rex", 5, "Pastor Alemán", 32.0, 60000);
        pacientes[1] = new Gato("Luna", 3, "Persa", 4.2, 50000, true);
        pacientes[2] = new Perro("Canelo", 2, "Chihuahua", 3.5, 55000);
        pacientes[3] = new Gato("Garfield", 7, "Atigrado", 6.0, 52000, false);

        System.out.println("CLÍNICA VETERINARIA VETCARE - CITAS DEL DÍA\n");

        for (Mascota m : pacientes) {
            Cita cita = new Cita("2025-12-05", "Dr. Erik López", m);
            cita.mostrarDetalleCita();
        }
    }
}