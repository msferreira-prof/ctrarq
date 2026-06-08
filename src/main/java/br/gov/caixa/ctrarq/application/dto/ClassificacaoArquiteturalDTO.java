package br.gov.caixa.ctrarq.application.dto;

import br.gov.caixa.ctrarq.domain.enums.NivelAderencia;

import java.time.LocalDateTime;

public record ClassificacaoArquiteturalDTO (Long id, Long sistemaId, Long arquiteturaReferenciaId,
                                            Integer nivelAderencia, String justificativa,
                                            String responsavelAvaliacao, LocalDateTime dataAvaliacao) {
}
