package br.com.banking.exceptions;

public class AgenciaDisabled extends RuntimeException {
    public AgenciaDisabled(String message) {
        super(message);
    }
}
