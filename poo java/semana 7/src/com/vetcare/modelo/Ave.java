package com.vetcare.modelo;

public class Ave extends Animal {
    public Ave(String nombre, int edad, String raza) {
        super(nombre, edad, raza, 0.5);
    }

    @Override public double calcularCostoConsulta() { return 80000; }
    @Override public String obtenerTipo() { return "Ave exótica"; }
    @Override public String obtenerDescripcion() { return "Ave: " + nombre + " (" + raza + ")"; }
}