package org.acme.exception;

public class ClienteDuplicadoException extends RuntimeException {
    private final String campo;

    public ClienteDuplicadoException(String campo, String mensagem) {
        super(mensagem);
        this.campo = campo;
    }
}