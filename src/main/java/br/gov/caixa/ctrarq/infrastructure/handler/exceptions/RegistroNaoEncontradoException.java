package br.gov.caixa.ctrarq.infrastructure.handler.exceptions;

/*
 * Representa um registro pesquisado e encontrado
 */
public class RegistroNaoEncontradoException extends RuntimeException {
    public RegistroNaoEncontradoException(String message) {
        super(message);
    }
}
