package com.vetcare.modelo;

public class Dueno {
    private String nombre;
    private String telefono;

    public Dueno(String nombre, String telefono) {
        this.nombre = (nombre != null && !nombre.trim().isEmpty()) ? nombre.trim() : "Anónimo";
        this.telefono = (telefono != null && telefono.matches("\\d{10}")) ? telefono : "3000000000";
    }

    public String getNombre() { return nombre; }
    public String getTelefono() { return telefono; }

    @Override public String toString() { return nombre + " (" + telefono + ")"; }
}