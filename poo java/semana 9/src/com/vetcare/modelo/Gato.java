package com.vetcare.modelo;

public class Gato extends Animal {
    private boolean esterilizado;

    public Gato(String nombre, int edad, String raza, double peso, boolean esterilizado, Dueno dueno) {
        super(nombre, edad, raza, peso, dueno);
        this.esterilizado = esterilizado;
    }

    @Override public double calcularCostoConsulta() { return esterilizado ? 42500 : 52000; }
    @Override public String obtenerTipo() { return "Gato"; }
}