package br.gov.caixa.ctrarq.domain.enums;

public enum Criticidade {

    ALTA (1, "ALTA"),
    MEDIA(2, "MEDIA"),
    BAIXA(3, "BAIXA");

    private final int codigo;
    private final String descricao;

    Criticidade(Integer codigo, String descricao) {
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
