package br.gov.caixa.ctrarq.domain.enums;

public enum StatusArquitetura {

    ATIVA (1, "ATIVA"),
    INATIVA(2, "INATIVA"),
    REVISAO(3, "EM REVISÃO");

    private final int codigo;
    private final String descricao;

    StatusArquitetura(Integer codigo, String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getDescricao() {
        return descricao;
    }
}
