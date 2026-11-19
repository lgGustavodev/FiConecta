package br.com.ficonecta.infrastructure.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EmailJaCadastradoException.class)
    public ResponseEntity<ErrorResponse> handleEmailJaCadastrado(EmailJaCadastradoException ex) {
        log.warn("Cadastro recusado: e-mail já cadastrado");
        return montarResposta(HttpStatus.CONFLICT, ex.getMessage());
    }

    @ExceptionHandler(CpfJaCadastradoException.class)
    public ResponseEntity<ErrorResponse> handleCpfJaCadastrado(CpfJaCadastradoException ex) {
        log.warn("Cadastro recusado: CPF já cadastrado");
        return montarResposta(HttpStatus.CONFLICT, ex.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidacao(MethodArgumentNotValidException ex) {
        String mensagens = ex.getBindingResult().getFieldErrors().stream()
                .map(erro -> erro.getField() + ": " + erro.getDefaultMessage())
                .collect(Collectors.joining("; "));
        return montarResposta(HttpStatus.BAD_REQUEST, mensagens);
    }

    private ResponseEntity<ErrorResponse> montarResposta(HttpStatus status, String mensagem) {
        ErrorResponse erro = new ErrorResponse(
                LocalDateTime.now(),
                status.value(),
                status.getReasonPhrase(),
                mensagem
        );
        return ResponseEntity.status(status).body(erro);
    }

    @ExceptionHandler(DocumentoJaCadastradoException.class)
    public ResponseEntity<ErrorResponse> handleDocumentoJaCadastrado(DocumentoJaCadastradoException ex) {
        log.warn("Cadastro recusado: documento já cadastrado");
        return montarResposta(HttpStatus.CONFLICT, ex.getMessage());
    }

    @ExceptionHandler(CredenciaisInvalidasException.class)
    public ResponseEntity<ErrorResponse> handleCredenciaisInvalidas(CredenciaisInvalidasException ex) {
        return montarResposta(HttpStatus.UNAUTHORIZED, ex.getMessage());
    }

    @ExceptionHandler(PerfilNaoEncontradoException.class)
    public ResponseEntity<ErrorResponse> handlePerfilNaoEncontrado(PerfilNaoEncontradoException ex) {
        log.warn("Perfil não encontrado para usuário autenticado");
        return montarResposta(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    @ExceptionHandler(VagaNaoEncontradaException.class)
    public ResponseEntity<ErrorResponse> handleVagaNaoEncontrada(VagaNaoEncontradaException ex) {
        return montarResposta(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    @ExceptionHandler(VagaStatusInvalidoException.class)
    public ResponseEntity<ErrorResponse> handleVagaStatusInvalido(VagaStatusInvalidoException ex) {
        return montarResposta(HttpStatus.CONFLICT, ex.getMessage());
    }

    @ExceptionHandler(VagaIndisponivelException.class)
    public ResponseEntity<ErrorResponse> handleVagaIndisponivel(VagaIndisponivelException ex) {
        return montarResposta(HttpStatus.CONFLICT, ex.getMessage());
    }

    @ExceptionHandler(JaCandidatouException.class)
    public ResponseEntity<ErrorResponse> handleJaCandidatou(JaCandidatouException ex) {
        return montarResposta(HttpStatus.CONFLICT, ex.getMessage());
    }

}
