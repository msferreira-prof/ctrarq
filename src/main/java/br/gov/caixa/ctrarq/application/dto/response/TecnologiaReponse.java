package br.gov.caixa.ctrarq.application.dto.response;

public record TecnologiaResponse(Long id, String nome, String categoria, String versao, Integer situacao,
                            String observacoes) {}
