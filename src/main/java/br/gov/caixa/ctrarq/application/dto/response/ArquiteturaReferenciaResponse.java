package br.gov.caixa.ctrarq.application.dto.response;

import java.util.List;

public record ArquiteturaReferenciaResponse(Long id,
                                            String nome,
                                            String descricao,
                                            String tipoArquitetura,
                                            String status,
                                            java.time.LocalDateTime dataCriacao,
                                            List<TecnologiaResponse> tecnologias) {}
