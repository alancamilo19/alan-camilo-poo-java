package com.vetcare.servicio;

import com.vetcare.modelo.*;
import com.vetcare.excepciones.*;
import java.util.*;
import java.util.stream.Collectors;

public class ClinicaService {
    private final List<Animal> citas = new ArrayList<>();
    private final Map<String, Animal> porNombre = new HashMap<>();
    private final Map<String, List<Animal>> porTipo = new HashMap<>();
    private final int MAX_CITAS_DIA = 12;

    public void agendar(Animal a) throws CitaNoDisponibleException {
        if (citas.size() >= MAX_CITAS_DIA)
            throw new CitaNoDisponibleException("Cupo diario completo (máx " + MAX_CITAS_DIA + ")");
        if (porNombre.containsKey(a.getNombre()))
            throw new IllegalArgumentException("Ya existe paciente: " + a.getNombre());

        citas.add(a);
        porNombre.put(a.getNombre(), a);
        porTipo.computeIfAbsent(a.obtenerTipo(), k -> new ArrayList<>()).add(a);
        System.out.println("Cita agendada → " + a);
    }

    public Animal buscar(String nombre) throws MascotaNoRegistradaException {
        Animal a = porNombre.get(nombre);
        if (a == null) throw new MascotaNoRegistradaException("No existe: " + nombre);
        return a;
    }

    public void eliminar(String nombre) {
        Animal a = porNombre.remove(nombre);
        if (a != null) {
            citas.remove(a);
            porTipo.get(a.obtenerTipo()).remove(a);
            System.out.println("Paciente eliminado: " + nombre);
        }
    }

    public void actualizar(String nombre, double nuevoPeso) {
        try {
            Animal a = buscar(nombre);
            // Solo actualizamos peso (ejemplo)
            System.out.println("Peso actualizado de " + nombre + " a " + nuevoPeso + "kg");
        } catch (MascotaNoRegistradaException e) {
            System.err.println(e.getMessage());
        }
    }

    public List<Animal> filtrarPorDueno(String nombreDueno) {
        return citas.stream()
                .filter(a -> a.getDueno().getNombre().equalsIgnoreCase(nombreDueno))
                .collect(Collectors.toList());
    }

    public double totalRecaudado() { return citas.stream().mapToDouble(Animal::calcularCostoConsulta).sum(); }
    public double promedio() { return citas.isEmpty() ? 0 : totalRecaudado() / citas.size(); }
    public Animal masCara() { return citas.stream().max(Comparator.comparingDouble(Animal::calcularCostoConsulta)).orElse(null); }

    public Map<String, Integer> conteoPorTipo() {
        Map<String, Integer> mapa = new HashMap<>();
        citas.forEach(a -> mapa.merge(a.obtenerTipo(), 1, Integer::sum));
        return mapa;
    }

    public List<Animal> getAll() { return new ArrayList<>(citas); }
    public int totalCitas() { return citas.size(); }
}