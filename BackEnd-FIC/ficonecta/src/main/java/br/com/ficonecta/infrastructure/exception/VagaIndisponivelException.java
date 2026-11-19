package br.com.ficonecta.infrastructure.exception;

public class VagaIndisponivelException extends RuntimeException {

    public VagaIndisponivelException() {
        super("A vaga não está disponível para candidaturas");
    }
}
