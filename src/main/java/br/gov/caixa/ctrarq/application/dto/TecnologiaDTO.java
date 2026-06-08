package br.gov.caixa.ctrarq.application.dto;

public record TecnologiaDTO(Long id, String nome, String categoria, String versao, Integer situacao,
                            String observacoes) {
}
