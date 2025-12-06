public class Main {
    public static void main(String[] args) {
        ClinicaVetCare vetcare = new ClinicaVetCare("VetCare Premium");

        Mascota p1 = new Perro("Rex", 5, "Pastor Alemán", 32.0, 60000);
        Mascota g1 = new Gato("Luna", 3, "Persa", 4.2, 50000, true);
        Mascota p2 = new Perro("Canelo", 2, "Chihuahua", 3.5, 55000);
        Mascota g2 = new Gato("Garfield", 7, "Atigrado", 6.0, 52000, false);

        vetcare.atenderMascota(p1);
        vetcare.atenderMascota(g1);
        vetcare.atenderMascota(p2);
        vetcare.atenderMascota(g2);

        vetcare.mostrarTodosLosPacientes();

        System.out.printf("TOTAL RECAUDADO HOY: $%,.0f pesos%n%n", vetcare.calcularRecaudacionTotal());

        // DEMOSTRACIÓN DE SOBRECARGA
        System.out.println("=== DEMOSTRACIÓN DE SOBRECARGA ===");
        System.out.println("Buscar 'Luna': " + (vetcare.buscarMascota("Luna") != null ? "Encontrada" : "No"));
        System.out.println("Cantidad de perros: " + vetcare.buscarMascota(Perro.class).size());
        System.out.println("Mascotas > 10kg: " + vetcare.buscarMascota(10.0).size());
    }
}