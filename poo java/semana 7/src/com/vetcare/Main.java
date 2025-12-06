package com.vetcare;

import com.vetcare.modelo.*;
import com.vetcare.servicio.ClinicaService;
import com.vetcare.excepciones.*;

public class Main {
    public static void main(String[] args) {
        ClinicaService clinica = new ClinicaService();

        System.out.println("=== VETCARE - SEMANA 07: EXCEPCIONES ===\n");

        // Caso 1: Cita exitosa
        demoExitoso(clinica);

        // Caso 2: Nombre vacío
        demoNombreVacio(clinica);

        // Caso 3: Sin cupo (llenamos 8 citas)
        llenarCitasParaPrueba(clinica);

        // Caso 4: Mascota muy pesada
        demoAnimalPesado(clinica);

        // Caso 5: Buscar mascota inexistente
        demoBusquedaFallida(clinica);

        // Caso 6: Recuperación exitosa después de error
        demoRecuperacion(clinica);
    }

    private static void demoExitoso(ClinicaService c) {
        System.out.println("--- Caso 1: Cita Exitosa ---");
        try {
            c.agendarCita(new Perro("Rex", 5, "Pastor Alemán", 32));
            System.out.println("Todo bien!");
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private static void demoNombreVacio(ClinicaService c) {
        System.out.println("\n--- Caso 2: Nombre vacío ---");
        try {
            new Perro("", 3, "Callejero", 15);
        } catch (IllegalArgumentException e) {
            System.err.println("Capturado: " + e.getMessage());
        }
    }

    private static void llenarCitasParaPrueba(ClinicaService c) {
        System.out.println("\n--- Llenando cupo para probar excepción ---");
        for (int i = 1; i <= 8; i++) {
            try {
                c.agendarCita(new Gato("Gato" + i, 2, "Persa", 4, false));
            } catch (Exception ignored) {}
        }
        try {
            c.agendarCita(new Perro("Max", 4, "Labrador", 30));
        } catch (CitaNoDisponibleException e) {
            System.err.println("Capturado: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error inesperado: " + e.getMessage());
        }
    }

    private static void demoAnimalPesado(ClinicaService c) {
        System.out.println("\n--- Caso 4: Animal muy pesado ---");
        try {
            c.agendarCita(new Perro("Titan", 8, "San Bernardo", 250));
        } catch (TratamientoInvalidoException e) {
            System.err.println("Capturado: " + e.getMessage());
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    private static void demoBusquedaFallida(ClinicaService c) {
        System.out.println("\n--- Caso 5: Búsqueda fallida ---");
        try {
            c.buscarPorNombre("Firulais");
        } catch (MascotaNoRegistradaException e) {
            System.err.println("Capturado: " + e.getMessage());
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    private static void demoRecuperacion(ClinicaService c) {
        System.out.println("\n--- Caso 6: Recuperación exitosa ---");
        try {
            c.agendarCita(new Ave("Piolín", 1, "Canario"));
            System.out.println("Cita de emergencia agendada con éxito!");
        } catch (Exception e) {
            System.err.println("No se pudo: " + e.getMessage());
        } finally {
            c.mostrarResumenDia();
        }
    }
}