package org.acme.exception;

public class EmprestimoNaoEncontradoException extends RuntimeException {
    private final String campo;

    public EmprestimoNaoEncontradoException(String campo, String message) {
        super(message);
        this.campo = campo;
    }
}
