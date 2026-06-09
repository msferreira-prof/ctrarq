package br.gov.caixa.ctrarq.domain.enums;

public enum NivelAderenciaEnum {
    ADERENTE(1, "Aderente"),
    PARCILAMENTE_ADERENTE(2, "Parcilamente Aderente"),
    NAO_ADERENTE(3, "Não Aderente"),
    NAO_AVALIDAO(4, "Não Avaliado");

    private final int codigo;
    private final String descricao;

    NivelAderenciaEnum(Integer codigo, String descricao) {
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
