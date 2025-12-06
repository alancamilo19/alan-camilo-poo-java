package com.vetcare;

import com.vetcare.modelo.*;
import com.vetcare.servicio.ClinicaService;
import com.vetcare.excepciones.*;
import java.util.Scanner;

public class Main {
    private static final ClinicaService clinica = new ClinicaService();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("""
            ╔══════════════════════════════════════════════════╗
            ║        CLÍNICA VETERINARIA VETCARE PRO           ║
            ║            Proyecto Final - Bootcamp POO          ║
            ╚══════════════════════════════════════════════════╝
            """);

        int op;
        do {
            menu();
            op = leerEntero("→ Seleccione opción: ");
            ejecutar(op);
        } while (op != 0);
        System.out.println("¡Gracias por usar VetCare Pro!");
    }

    private static void menu() {
        System.out.println("\n" + "═".repeat(60));
        System.out.println("                     MENÚ PRINCIPAL");
        System.out.println("═".repeat(60));
        System.out.println("1. Agendar nueva cita");
        System.out.println("2. Buscar paciente por nombre");
        System.out.println("3. Listar todos los pacientes");
        System.out.println("4. Actualizar peso de paciente");
        System.out.println("5. Eliminar paciente");
        System.out.println("6. Filtrar por dueño");
        System.out.println("7. Ver estadísticas del día");
        System.out.println("8. Reporte por tipo de animal");
        System.out.println("9. Consulta más costosa");
        System.out.println("0. Salir");
    }

    private static void ejecutar(int op) {
        switch (op) {
            case 1 -> agendar();
            case 2 -> buscar();
            case 3 -> listar();
            case 4 -> actualizar();
            case 5 -> eliminar();
            case 6 -> filtrarDueno();
            case 7 -> estadisticas();
            case 8 -> reporteTipo();
            case 9 -> masCara();
            case 0 -> {}
            default -> System.out.println("Opción inválida");
        }
    }

    private static void agendar() {
        System.out.println("\n--- NUEVA CITA ---");
        System.out.print("Nombre mascota: "); String n = sc.nextLine();
        System.out.print("Edad: "); int e = leerEntero("Edad: ");
        System.out.print("Raza: "); String r = sc.nextLine();
        System.out.print("Peso (kg): "); double p = leerDouble("Peso (kg): ");
        System.out.print("Nombre dueño: "); String nd = sc.nextLine();
        System.out.print("Teléfono dueño: "); String t = sc.nextLine();
        System.out.print("Tipo (1=Perro, 2=Gato, 3=Ave): "); int tipo = leerEntero("Tipo: ");

        Dueno dueno = new Dueno(nd.isEmpty() ? "Anónimo" : nd, t.isEmpty() ? "3000000000" : t);

        Animal a = null;
        switch (tipo) {
            case 1 -> a = new Perro(n, e, r, p, dueno);
            case 2 -> {
                System.out.print("¿Esterilizado? (s/n): ");
                boolean est = sc.nextLine().trim().toLowerCase().startsWith("s");
                a = new Gato(n, e, r, p, est, dueno);
            }
            case 3 -> a = new Ave(n, e, r, dueno);
            default -> {
                System.out.println("Tipo inválido. Operación cancelada.");
                return;
            }
        }

        try {
            clinica.agendar(a);
        } catch (CitaNoDisponibleException ex) {
            System.err.println("Error: " + ex.getMessage());
        } catch (Exception ex) {
            System.err.println("Error inesperado: " + ex.getMessage());
        }
    }

    private static void buscar() {
        System.out.print("Nombre a buscar: "); String n = sc.nextLine();
        try {
            System.out.println("Encontrado → " + clinica.buscar(n));
        } catch (MascotaNoRegistradaException ex) {
            System.err.println(ex.getMessage());
        }
    }

    private static void listar() {
        System.out.println("\n=== TODOS LOS PACIENTES ===");
        clinica.getAll().forEach(System.out::println);
    }

    private static void actualizar() {
        System.out.print("Nombre paciente: "); String n = sc.nextLine();
        System.out.print("Nuevo peso: "); double p = leerDouble("Nuevo peso: ");
        clinica.actualizar(n, p);
    }

    private static void eliminar() {
        System.out.print("Nombre a eliminar: "); String n = sc.nextLine();
        System.out.print("¿Confirmar eliminación? (s/n): ");
        if (sc.nextLine().toLowerCase().startsWith("s")) {
            clinica.eliminar(n);
        } else {
            System.out.println("Eliminación cancelada");
        }
    }

    private static void filtrarDueno() {
        System.out.print("Nombre del dueño: "); String d = sc.nextLine();
        System.out.println("\n--- PACIENTES DE " + d.toUpperCase() + " ---");
        clinica.filtrarPorDueno(d).forEach(System.out::println);
    }

    private static void estadisticas() {
        System.out.println("\n=== ESTADÍSTICAS DEL DÍA ===");
        System.out.printf("Total citas        : %d/12%n", clinica.totalCitas());
        System.out.printf("Total recaudado    : $%,.0f%n", clinica.totalRecaudado());
        System.out.printf("Promedio consulta  : $%,.0f%n", clinica.promedio());
    }

    private static void reporteTipo() {
        System.out.println("\n=== REPORTE POR TIPO ===");
        clinica.conteoPorTipo().forEach((tipo, cant) ->
                System.out.printf("%s: %d paciente%s%n", tipo, cant, cant == 1 ? "" : "s"));
    }

    private static void masCara() {
        Animal a = clinica.masCara();
        if (a != null) System.out.println("Consulta más costosa → " + a);
        else System.out.println("No hay citas registradas");
    }

    // MÉTODOS AUXILIARES PARA LEER ENTEROS Y DOUBLE SIN ERRORES
    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor ingrese un número entero válido.");
            }
        }
    }

    private static double leerDouble(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Double.parseDouble(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor ingrese un número decimal válido.");
            }
        }
    }
}