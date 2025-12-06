package com.vetcare.modelo;

public abstract class Animal {
    protected String nombre;
    protected int edad;
    protected String raza;
    protected double peso;

    public Animal(String nombre, int edad, String raza, double peso) {
        if (nombre == null || nombre.trim().isEmpty())
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        if (edad < 0) throw new IllegalArgumentException("La edad no puede ser negativa");
        if (peso <= 0) throw new IllegalArgumentException("El peso debe ser mayor a 0");

        this.nombre = nombre.trim();
        this.edad = edad;
        this.raza = raza;
        this.peso = peso;
    }

    public abstract double calcularCostoConsulta();
    public abstract String obtenerTipo();
    public abstract String obtenerDescripcion();

    public void mostrarInfoBasica() {
        System.out.printf("Nombre: %s | Edad: %d años | Raza: %s | Peso: %.1fkg%n",
                nombre, edad, raza, peso);
    }

    public String getNombre() { return nombre; }
    public double getPeso() { return peso; }
}