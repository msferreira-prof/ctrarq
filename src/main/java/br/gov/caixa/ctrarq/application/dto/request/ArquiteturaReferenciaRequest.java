package br.gov.caixa.ctrarq.application.dto.request;

import java.util.List;

public class ArquiteturaReferenciaRequest {
    public String nome;
    public String descricao;
    public Integer idTipoArquitetura;
    public Integer idStatus;
    public List<Integer> tecnologias;
}