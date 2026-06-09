package br.gov.caixa.ctrarq.application.dto.response;

import java.util.List;

public record ArquiteturaReferenciaResponse(String nome,
                                            String descricao,
                                            String tipoArquitetura,
                                            String status,
                                            List<TecnologiaResponse> tecnologias) {}
