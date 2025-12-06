/**
 * Programa Principal de Demostración
 * Clínica Veterinaria VetCare
 *
 * @author Alan Camilo Romero Giraldo
 * @ficha 3228973B
 * Semana 01 - Introducción a POO
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("╔═══════════════════════════════════════════════╗");
        System.out.println("║   CLÍNICA VETERINARIA VETCARE - SISTEMA       ║");
        System.out.println("║   Localidad de Usaquén - Bogotá               ║");
        System.out.println("╚═══════════════════════════════════════════════╝\n");

        // ========================================
        // PARTE 1: CREAR MASCOTAS (2 objetos)
        // ========================================
        System.out.println("═══ REGISTRO DE MASCOTAS ═══\n");

        Mascota mascota1 = new Mascota("Max", "Perro", 3, 25.5);
        Mascota mascota2 = new Mascota("Luna", "Gato", 1, 4.2);

        // Mostrar información de las mascotas
        mascota1.mostrarInformacion();
        System.out.println();
        mascota2.mostrarInformacion();

        // ========================================
        // PARTE 2: CREAR VETERINARIOS (2 objetos)
        // ========================================
        System.out.println("\n\n═══ EQUIPO VETERINARIO ═══\n");

        Veterinario vet1 = new Veterinario("María González", "Cirugía", "LIC-2018-4532");
        Veterinario vet2 = new Veterinario("Carlos Ramírez", "Medicina General", "LIC-2020-7891");

        // Mostrar información de veterinarios
        vet1.mostrarDatos();
        System.out.println();
        vet2.mostrarDatos();

        // ========================================
        // PARTE 3: DEMOSTRAR MÉTODOS DE MASCOTA
        // ========================================
        System.out.println("\n\n═══ CONSULTAS Y PROCEDIMIENTOS ═══\n");

        // Verificar si es cachorro
        System.out.println("¿" + mascota1.getNombre() + " es cachorro? " +
                (mascota1.esCachorro() ? "Sí" : "No"));
        System.out.println("¿" + mascota2.getNombre() + " es cachorro? " +
                (mascota2.esCachorro() ? "Sí" : "No"));

        // Calcular costo de consulta
        System.out.println("\n--- Costos de Consulta ---");
        System.out.println(mascota1.getNombre() + " (" + mascota1.getEspecie() + "): $" +
                String.format("%,.0f", mascota1.calcularCostoConsulta()));
        System.out.println(mascota2.getNombre() + " (" + mascota2.getEspecie() + "): $" +
                String.format("%,.0f", mascota2.calcularCostoConsulta()));

        // Registrar vacunación
        System.out.println("\n--- Proceso de Vacunación ---");
        mascota1.registrarVacunacion();
        mascota2.registrarVacunacion();

        // Verificar nuevo costo después de vacunar (con descuento)
        System.out.println("\n--- Costos Actualizados (con descuento por vacunación) ---");
        System.out.println(mascota1.getNombre() + ": $" +
                String.format("%,.0f", mascota1.calcularCostoConsulta()));
        System.out.println(mascota2.getNombre() + ": $" +
                String.format("%,.0f", mascota2.calcularCostoConsulta()));

        // Actualizar peso
        System.out.println("\n--- Control de Peso ---");
        mascota1.actualizarPeso(27.0);
        mascota2.actualizarPeso(4.5);

        // ========================================
        // PARTE 4: DEMOSTRAR MÉTODOS DE VETERINARIO
        // ========================================
        System.out.println("\n\n═══ ATENCIÓN VETERINARIA ═══");

        // Veterinarios atienden mascotas
        vet1.atenderMascota(mascota1);
        vet2.atenderMascota(mascota2);
        vet1.atenderMascota(mascota2);
        vet2.atenderMascota(mascota1);

        // Verificar especialidad
        System.out.println("\n--- Verificación de Especialidades ---");
        System.out.println("¿Dr(a). " + vet1.getNombre() + " es cirujano? " +
                (vet1.esCirujano() ? "Sí" : "No"));
        System.out.println("¿Dr(a). " + vet2.getNombre() + " es cirujano? " +
                (vet2.esCirujano() ? "Sí" : "No"));

        // Simular más atenciones para ver bonos
        System.out.println("\n--- Simulación de Jornada Completa ---");
        for (int i = 0; i < 48; i++) {
            vet1.atenderMascota(mascota1);
        }
        System.out.println("Total mascotas atendidas por " + vet1.getNombre() + ": " +
                vet1.getMascotasAtendidas());

        // Calcular salarios
        System.out.println("\n--- Cálculo de Salarios Mensuales ---");
        System.out.println("Dr(a). " + vet1.getNombre() + ": $" +
                String.format("%,.0f", vet1.calcularSalario()));
        System.out.println("Dr(a). " + vet2.getNombre() + ": $" +
                String.format("%,.0f", vet2.calcularSalario()));

        // ========================================
        // RESUMEN FINAL
        // ========================================
        System.out.println("\n\n╔═══════════════════════════════════════════════╗");
        System.out.println("║              RESUMEN DEL DÍA                  ║");
        System.out.println("╚═══════════════════════════════════════════════╝");
        System.out.println("✓ Mascotas registradas: 2");
        System.out.println("✓ Veterinarios activos: 2");
        System.out.println("✓ Vacunaciones realizadas: 2");
        System.out.println("✓ Consultas procesadas: " +
                (vet1.getMascotasAtendidas() + vet2.getMascotasAtendidas()));
        System.out.println("\n¡Sistema VetCare funcionando correctamente! 🐾\n");
    }
}