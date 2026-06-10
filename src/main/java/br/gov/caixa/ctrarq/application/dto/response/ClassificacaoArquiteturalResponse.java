package br.gov.caixa.ctrarq.application.dto.response;

import java.time.LocalDateTime;

public record ClassificacaoArquiteturalResponse (
    Long sistemaId,
    Long arquiteturaId,
    Integer nivelAderencia,
    String justificativa,
    LocalDateTime dataClassificacao
) {}
