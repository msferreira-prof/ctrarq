package br.gov.caixa.ctrarq.application.dto;

import java.time.LocalDateTime;

public record SistemaDTO(Long id, String nome, String sigla, String areaResponsavel, Integer criticidade,
                         Integer status, Long arquiteturaId, LocalDateTime dataCriacao,
                         LocalDateTime dataAtualizacao) {
}
