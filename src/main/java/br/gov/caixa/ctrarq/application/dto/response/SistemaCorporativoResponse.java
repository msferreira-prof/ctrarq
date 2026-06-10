package br.gov.caixa.ctrarq.application.dto.response;

import java.time.LocalDateTime;

public record SistemaCorporativoResponse (
    String nome,
    String sigla,
    String areaResponsavel,
    String criticidade,
    String status,
    LocalDateTime dataCriacao
) {}