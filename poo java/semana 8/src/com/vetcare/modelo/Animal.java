package com.vetcare.modelo;

public abstract class Animal {
    protected String nombre;
    protected int edad;
    protected String raza;
    protected double peso;

    public Animal(String nombre, int edad, String raza, double peso) {
        if (nombre == null || nombre.trim().isEmpty()) throw new IllegalArgumentException("Nombre obligatorio");
        if (edad < 0 || peso <= 0) throw new IllegalArgumentException("Edad y peso deben ser positivos");
        this.nombre = nombre.trim();
        this.edad = edad;
        this.raza = raza;
        this.peso = peso;
    }

    public abstract double calcularCostoConsulta();
    public abstract String obtenerTipo();

    @Override
    public String toString() {
        return String.format("%s | %s | %d años | %.1fkg | $%,.0f",
                obtenerTipo(), nombre, edad, peso, calcularCostoConsulta());
    }

    public String getNombre() { return nombre; }
    public double getPeso() { return peso; }
}