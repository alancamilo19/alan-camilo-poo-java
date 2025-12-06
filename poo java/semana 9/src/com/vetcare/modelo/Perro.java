package com.vetcare.modelo;

public class Perro extends Animal {
    private final boolean esGrande;

    public Perro(String nombre, int edad, String raza, double peso, Dueno dueno) {
        super(nombre, edad, raza, peso, dueno);
        this.esGrande = peso > 10;
    }

    @Override public double calcularCostoConsulta() { return esGrande ? 72000 : 60500; }
    @Override public String obtenerTipo() { return esGrande ? "Perro Grande" : "Perro Pequeño"; }
}