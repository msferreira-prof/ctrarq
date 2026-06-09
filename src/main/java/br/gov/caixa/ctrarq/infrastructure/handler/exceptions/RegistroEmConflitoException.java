package br.gov.caixa.ctrarq.infrastructure.handler.exceptions;

/*
 * Representa um conflito encontrado em relacoes do bd
 */
public class RegistroEmConflitoException extends RuntimeException {
    public RegistroEmConflitoException(String message) {
        super(message);
    }
}
