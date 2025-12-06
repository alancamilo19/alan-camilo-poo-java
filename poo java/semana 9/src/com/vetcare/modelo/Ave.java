package com.vetcare.modelo;

public class Ave extends Animal {
    public Ave(String nombre, int edad, String raza, Dueno dueno) {
        super(nombre, edad, raza, 0.5, dueno);
    }

    @Override public double calcularCostoConsulta() { return 80000; }
    @Override public String obtenerTipo() { return "Ave exótica"; }
}