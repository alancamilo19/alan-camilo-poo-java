/**
 * Programa Principal - Semana 02
 * Clínica Veterinaria VetCare
 * Demuestra: Nuevas clases, Relaciones, ArrayList
 *
 * @author Alan Camilo Romero Giraldo
 * @ficha 3228973B
 * Semana 02 - Clases y Objetos
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("╔═══════════════════════════════════════════════╗");
        System.out.println("║   CLÍNICA VETERINARIA VETCARE - SEMANA 02     ║");
        System.out.println("║   Sistema de Gestión de Citas                 ║");
        System.out.println("╚═══════════════════════════════════════════════╝\n");

        // ========================================
        // CREAR INSTANCIA DE LA CLÍNICA (ArrayList)
        // ========================================
        ClinicaVetCare clinica = new ClinicaVetCare("VetCare", "Usaquén, Bogotá");

        // ========================================
        // CREAR DUEÑOS (Clase Nueva 1)
        // ========================================
        System.out.println("═══ REGISTRANDO CLIENTES ═══\n");

        Dueno dueno1 = new Dueno(
                "María Fernanda López",
                "3201234567",
                "Calle 120 #15-30",
                "maria.lopez@email.com"
        );

        Dueno dueno2 = new Dueno(
                "Carlos Andrés Pérez",
                "3159876543",
                "Carrera 7 #85-40",
                "carlos.perez@email.com"
        );

        Dueno dueno3 = new Dueno(
                "Laura Gómez Castro",
                "3178884455",
                "Avenida 19 #102-28",
                "laura.gomez@email.com"
        );

        // Agregar dueños a la clínica
        clinica.registrarDueno(dueno1);
        clinica.registrarDueno(dueno2);
        clinica.registrarDueno(dueno3);

        // Mostrar información de un dueño
        System.out.println();
        dueno1.mostrarInformacion();
        System.out.println("Código Cliente: " + dueno1.generarCodigoCliente());
        System.out.println("¿Tiene celular? " + (dueno1.tieneCelular() ? "Sí" : "No"));

        // ========================================
        // CREAR MASCOTAS
        // ========================================
        System.out.println("\n\n═══ REGISTRANDO MASCOTAS ═══\n");

        Mascota mascota1 = new Mascota("Max", "Perro", 3, 25.5);
        Mascota mascota2 = new Mascota("Luna", "Gato", 1, 4.2);
        Mascota mascota3 = new Mascota("Rocky", "Perro", 5, 32.0);
        Mascota mascota4 = new Mascota("Misi", "Gato", 2, 3.8);

        clinica.registrarMascota(mascota1);
        clinica.registrarMascota(mascota2);
        clinica.registrarMascota(mascota3);
        clinica.registrarMascota(mascota4);

        // ========================================
        // CREAR VETERINARIOS
        // ========================================
        System.out.println("\n\n═══ EQUIPO VETERINARIO ═══\n");

        Veterinario vet1 = new Veterinario(
                "María González",
                "Cirugía",
                "LIC-2018-4532"
        );

        Veterinario vet2 = new Veterinario(
                "Carlos Ramírez",
                "Medicina General",
                "LIC-2020-7891"
        );

        clinica.agregarVeterinario(vet1);
        clinica.agregarVeterinario(vet2);

        // ========================================
        // CREAR CITAS (Clase Nueva 2 - Con Relaciones)
        // ========================================
        System.out.println("\n\n═══ AGENDANDO CITAS ═══\n");

        // Cita 1: Max con la cirujana
        Cita cita1 = new Cita(
                mascota1,           // Mascota
                vet1,               // Veterinario
                dueno1,             // Dueño
                "05/12/2025",       // Fecha
                "09:00",            // Hora
                "Revisión postoperatoria"
        );

        // Cita 2: Luna con medicina general
        Cita cita2 = new Cita(
                mascota2,
                vet2,
                dueno1,
                "05/12/2025",
                "10:30",
                "Vacunación anual"
        );

        // Cita 3: Rocky con la cirujana
        Cita cita3 = new Cita(
                mascota3,
                vet1,
                dueno2,
                "06/12/2025",
                "14:00",
                "Cirugía de cadera"
        );

        // Cita 4: Misi con medicina general
        Cita cita4 = new Cita(
                mascota4,
                vet2,
                dueno3,
                "06/12/2025",
                "16:00",
                "Consulta general"
        );

        // Agregar citas al ArrayList de la clínica
        clinica.agregarCita(cita1);
        clinica.agregarCita(cita2);
        clinica.agregarCita(cita3);
        clinica.agregarCita(cita4);

        // ========================================
        // MOSTRAR RESUMEN DE CITAS
        // ========================================
        System.out.println("\n\n═══ DETALLES DE CITAS ═══");

        cita1.mostrarResumen();
        cita2.mostrarResumen();

        // ========================================
        // MARCAR ALGUNAS CITAS COMO REALIZADAS
        // ========================================
        System.out.println("\n\n═══ PROCESANDO CITAS ═══\n");

        cita1.marcarRealizada();
        cita2.marcarRealizada();

        // ========================================
        // USAR MÉTODOS DEL ARRAYLIST
        // ========================================
        System.out.println("\n\n═══ GESTIÓN CON ARRAYLIST ═══\n");

        // Mostrar todas las citas
        clinica.mostrarTodasCitas();

        // Mostrar listados
        clinica.mostrarMascotasRegistradas();
        clinica.mostrarEquipoVeterinario();

        // Contadores
        System.out.println("\n═══ ESTADÍSTICAS ═══");
        System.out.println("Total de citas: " + clinica.contarCitas());
        System.out.println("Citas pendientes: " + clinica.contarCitasPendientes());
        System.out.println("Total mascotas: " + clinica.contarMascotas());

        // ========================================
        // BUSCAR MASCOTA
        // ========================================
        System.out.println("\n═══ BÚSQUEDA DE MASCOTA ═══");
        Mascota encontrada = clinica.buscarMascotaPorNombre("Max");
        if (encontrada != null) {
            System.out.println("✓ Mascota encontrada: " + encontrada.getNombre());
            encontrada.mostrarInformacion();
        }

        // ========================================
        // REPORTE FINAL
        // ========================================
        clinica.mostrarReporteCompleto();

        System.out.println("\n╔═══════════════════════════════════════════════╗");
        System.out.println("║     DEMOSTRACIÓN SEMANA 02 COMPLETADA ✓       ║");
        System.out.println("║     ✓ 2 Nuevas Clases (Dueño, Cita)          ║");
        System.out.println("║     ✓ Relaciones entre objetos               ║");
        System.out.println("║     ✓ ArrayList implementado                 ║");
        System.out.println("║     ✓ Main funcional completo                ║");
        System.out.println("╚═══════════════════════════════════════════════╝\n");
    }
}