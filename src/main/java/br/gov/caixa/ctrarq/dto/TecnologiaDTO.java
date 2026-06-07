package br.gov.caixa.ctrarq.dto;

public record TecnologiaDTO(Long id, String nome, String categoria, String versao, Integer situacao,
                            String observacoes) {
}
