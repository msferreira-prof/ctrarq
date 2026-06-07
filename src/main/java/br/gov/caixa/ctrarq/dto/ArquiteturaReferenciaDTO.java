package br.gov.caixa.ctrarq.dto;
import java.time.LocalDateTime;
import java.util.List;

public record ArquiteturaReferenciaDTO(Long id, String nome, String descricao, String tipoArquitetura,
                                       Integer status, List<TecnologiaDTO> tecnologias, LocalDateTime dataCriacao,
                                       LocalDateTime dataAtualizacao) {
}
