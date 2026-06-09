package br.gov.caixa.ctrarq.domain.enums;

public enum TipoArquiteturaEnum {
    MONOLITICA(1, "Monolítica"),
    EM_CAMADAS(2, "Em Camadas"),
    MICROSSERVICO(3, "Micorsserviços"),
    ORIENTADA_A_EVENTOS(4, "Orientada a Eventos");


    private final int codigo;
    private final String descricao;

    TipoArquiteturaEnum(Integer codigo, String descricao) {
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
