package com.example.warspoils.exception;

public class DadosInvalidosException extends Exception {

    private final String campo;

    public DadosInvalidosException(String message) {
        this(message, null);
    }

    public DadosInvalidosException(String message, String campo) {
        super(message);
        this.campo = campo;
    }

    public String getCampo() {
        return campo;
    }
}
