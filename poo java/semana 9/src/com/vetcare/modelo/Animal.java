package com.vetcare.modelo;

public abstract class Animal {
    protected String nombre;
    protected int edad;
    protected String raza;
    protected double peso;
    protected Dueno dueno;

    public Animal(String nombre, int edad, String raza, double peso, Dueno dueno) {
        if (nombre == null || nombre.trim().isEmpty()) throw new IllegalArgumentException("Nombre requerido");
        if (edad < 0 || peso <= 0) throw new IllegalArgumentException("Edad y peso positivos");
        this.nombre = nombre.trim();
        this.edad = edad;
        this.raza = raza;
        this.peso = peso;
        this.dueno = dueno != null ? dueno : new Dueno("Anónimo", "3000000000");
    }

    public abstract double calcularCostoConsulta();
    public abstract String obtenerTipo();

    @Override
    public String toString() {
        return String.format("%s │ %s │ %d años │ %.1fkg │ $%,.0f │ %s",
                obtenerTipo(), nombre, edad, peso, calcularCostoConsulta(), dueno.getNombre());
    }

    public String getNombre() { return nombre; }
    public Dueno getDueno() { return dueno; }
}