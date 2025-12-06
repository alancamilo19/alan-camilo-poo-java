package com.vetcare.excepciones;

public class TratamientoInvalidoException extends Exception {
    public TratamientoInvalidoException(String mensaje) {
        super(mensaje);
    }
}