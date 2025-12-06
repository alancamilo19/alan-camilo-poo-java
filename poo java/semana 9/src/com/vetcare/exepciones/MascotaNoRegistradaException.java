package com.vetcare.excepciones;

public class MascotaNoRegistradaException extends Exception {
    public MascotaNoRegistradaException(String mensaje) {
        super(mensaje);
    }
}