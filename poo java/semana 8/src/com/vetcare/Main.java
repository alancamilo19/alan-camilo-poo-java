package com.vetcare;

import com.vetcare.modelo.*;
import com.vetcare.servicio.ClinicaService;
import java.util.Scanner;

public class Main {
    private static final ClinicaService clinica = new ClinicaService();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== VETCARE - SEMANA 08: COLECCIONES AVANZADAS ===\n");

        int op;
        do {
            menu();
            op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1 -> agendarCita();
                case 2 -> buscarPorNombre();
                case 3 -> listarTodos();
                case 4 -> filtrarPorCosto();
                case 5 -> filtrarPorTipo();
                case 6 -> mostrarEstadisticas();
                case 0 -> System.out.println("¡Gracias por usar VetCare!");
                default -> System.out.println("Opción inválida");
            }
        } while (op != 0);
    }

    private static void menu() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("           MENÚ VETCARE");
        System.out.println("=".repeat(50));
        System.out.println("1. Agendar cita");
        System.out.println("2. Buscar paciente por nombre");
        System.out.println("3. Listar todos los pacientes");
        System.out.println("4. Filtrar por rango de costo");
        System.out.println("5. Filtrar por tipo de animal");
        System.out.println("6. Ver estadísticas");
        System.out.println("0. Salir");
        System.out.print("→ Opción: ");
    }

    private static void agendarCita() {
        System.out.println("\n--- NUEVA CITA ---");
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();
        System.out.print("Edad: ");
        int edad = sc.nextInt();
        sc.nextLine();
        System.out.print("Raza: ");
        String raza = sc.nextLine();
        System.out.print("Peso (kg): ");
        double peso = sc.nextDouble();
        sc.nextLine();
        System.out.print("Tipo (1=Perro, 2=Gato, 3=Ave): ");
        int tipo = sc.nextInt();
        sc.nextLine();

        Animal a = switch (tipo) {
            case 1 -> new Perro(nombre, edad, raza, peso);
            case 2 -> {
                System.out.print("¿Esterilizado? (s/n): ");
                boolean est = sc.nextLine().toLowerCase().startsWith("s");
                yield new Gato(nombre, edad, raza, peso, est);
            }
            case 3 -> new Ave(nombre, edad, raza);
            default -> null;
        };
        if (a != null) clinica.agendar(a);
    }

    private static void buscarPorNombre() {
        System.out.print("Nombre a buscar: ");
        String nombre = sc.nextLine();
        Animal a = clinica.buscarPorNombre(nombre);
        System.out.println(a != null ? "Encontrado → " + a : "No existe paciente con ese nombre");
    }

    private static void listarTodos() {
        System.out.println("\n--- TODOS LOS PACIENTES ---");
        clinica.getHistorial().forEach(System.out::println);
    }

    private static void filtrarPorCosto() {
        System.out.print("Costo mínimo: ");
        double min = sc.nextDouble();
        System.out.print("Costo máximo: ");
        double max = sc.nextDouble();
        System.out.println("\n--- ENTRE $" + String.format("%,.0f", min) + " y $" + String.format("%,.0f", max) + " ---");
        clinica.filtrarPorCosto(min, max).forEach(System.out::println);
    }

    private static void filtrarPorTipo() {
        System.out.print("Tipo (ej: Perro Grande, Gato, Ave exótica): ");
        String tipo = sc.nextLine();
        System.out.println("\n--- " + tipo.toUpperCase() + " ---");
        clinica.filtrarPorTipo(tipo).forEach(System.out::println);
    }

    private static void mostrarEstadisticas() {
        System.out.println("\n=== ESTADÍSTICAS DEL DÍA ===");
        System.out.printf("Total pacientes    : %d%n", clinica.totalPacientes());
        System.out.printf("Total recaudado    : $%,.0f%n", clinica.totalRecaudado());
        System.out.printf("Promedio por consulta : $%,.0f%n", clinica.promedioCosto());

        Animal cara = clinica.consultaMasCara();
        if (cara != null) System.out.println("Consulta más cara  : " + cara);

        System.out.println("\nConteo por tipo:");
        clinica.conteoPorTipo().forEach((k, v) -> System.out.println("  " + k + ": " + v));
    }
}