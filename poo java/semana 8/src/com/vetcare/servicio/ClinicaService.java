package com.vetcare.servicio;

import com.vetcare.modelo.Animal;
import java.util.*;
import java.util.stream.Collectors;

public class ClinicaService {
    // 1. ArrayList con Generics
    private final List<Animal> historial = new ArrayList<>();

    // 2. HashMap para búsqueda O(1) por nombre
    private final Map<String, Animal> pacientesPorNombre = new HashMap<>();

    // 3. HashMap para agrupar por tipo
    private final Map<String, List<Animal>> porTipo = new HashMap<>();

    public void agendar(Animal a) {
        if (pacientesPorNombre.containsKey(a.getNombre())) {
            System.out.println("Ya existe paciente con nombre: " + a.getNombre());
            return;
        }
        historial.add(a);
        pacientesPorNombre.put(a.getNombre(), a);

        porTipo.computeIfAbsent(a.obtenerTipo(), k -> new ArrayList<>()).add(a);
        System.out.println("Cita agendada → " + a);
    }

    public Animal buscarPorNombre(String nombre) {
        return pacientesPorNombre.get(nombre); // O(1)
    }

    public List<Animal> filtrarPorCosto(double min, double max) {
        return historial.stream()
                .filter(a -> a.calcularCostoConsulta() >= min && a.calcularCostoConsulta() <= max)
                .collect(Collectors.toList());
    }

    public List<Animal> filtrarPorTipo(String tipo) {
        return porTipo.getOrDefault(tipo, new ArrayList<>());
    }

    public double totalRecaudado() {
        return historial.stream().mapToDouble(Animal::calcularCostoConsulta).sum();
    }

    public double promedioCosto() {
        return historial.isEmpty() ? 0 : totalRecaudado() / historial.size();
    }

    public Animal consultaMasCara() {
        return historial.stream()
                .max(Comparator.comparingDouble(Animal::calcularCostoConsulta))
                .orElse(null);
    }

    public Map<String, Integer> conteoPorTipo() {
        Map<String, Integer> conteo = new HashMap<>();
        for (Animal a : historial) {
            conteo.merge(a.obtenerTipo(), 1, Integer::sum);
        }
        return conteo;
    }

    public int totalPacientes() { return historial.size(); }
    public List<Animal> getHistorial() { return new ArrayList<>(historial); }
}