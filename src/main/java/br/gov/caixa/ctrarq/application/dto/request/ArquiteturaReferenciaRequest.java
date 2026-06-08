package br.gov.caixa.ctrarq.application.dto.request;
import br.gov.caixa.ctrarq.application.dto.TecnologiaDTO;

import java.time.LocalDateTime;
import java.util.List;

public class ArquiteturaReferenciaRequest{
    public String nome;
    public String descricao;
    public String tipoArquitetura;
    public String status;
    public List<Long> tecnologias;
}