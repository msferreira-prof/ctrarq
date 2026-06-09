package br.gov.caixa.ctrarq.application.dto.request;

import br.gov.caixa.ctrarq.domain.enums.StatusArquitetura;
import br.gov.caixa.ctrarq.domain.enums.TipoArquitetura;

import java.util.List;

public class ArquiteturaReferenciaRequest{
    public String nome;
    public String descricao;
    public Integer tipoArquitetura;
    public Integer status;
    public List<Integer> tecnologias;
}