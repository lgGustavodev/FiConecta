package br.com.ficonecta.infrastructure.exception;

public class JaCandidatouException extends RuntimeException {
    public JaCandidatouException() {
        super("Você já se candidatou a esta vaga");
    }
}