package com.vetcare.servicio;

import com.vetcare.modelo.Animal;
import com.vetcare.excepciones.*;

import java.util.ArrayList;

public class ClinicaService {
    private final ArrayList<Animal> pacientes = new ArrayList<>();
    private final int MAX_CITAS_POR_DIA = 8;
    private int citasHoy = 0;

    public void agendarCita(Animal animal)
            throws CitaNoDisponibleException, TratamientoInvalidoException {

        if (animal == null) {
            throw new IllegalArgumentException("El animal no puede ser null");
        }
        if (citasHoy >= MAX_CITAS_POR_DIA) {
            throw new CitaNoDisponibleException(
                    "No hay cupo disponible hoy. Máximo " + MAX_CITAS_POR_DIA + " citas diarias.");
        }
        if (animal.getPeso() > 200) {
            throw new TratamientoInvalidoException(
                    "No atendemos animales mayores a 200kg por seguridad");
        }

        pacientes.add(animal);
        citasHoy++;
        System.out.println("Cita agendada para: " + animal.obtenerDescripcion());
    }

    public Animal buscarPorNombre(String nombre) throws MascotaNoRegistradaException {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("Nombre no puede estar vacío");
        }
        return pacientes.stream()
                .filter(a -> a.getNombre().equalsIgnoreCase(nombre))
                .findFirst()
                .orElseThrow(() -> new MascotaNoRegistradaException(
                        "No existe mascota registrada con nombre: " + nombre));
    }

    public void mostrarResumenDia() {
        System.out.println("\n=== RESUMEN DEL DÍA - VETCARE ===");
        System.out.println("Citas atendidas hoy: " + citasHoy + "/" + MAX_CITAS_POR_DIA);
        pacientes.forEach(a -> {
            a.mostrarInfoBasica();
            System.out.printf("   Tipo: %s | Costo: $%,.0f%n",
                    a.obtenerTipo(), a.calcularCostoConsulta());
        });
    }
}