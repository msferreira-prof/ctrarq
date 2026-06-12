package br.gov.caixa.ctrarq.domain.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Situacao_Uso_Tecnologia")
public class SituacaoUsoTecnologiaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    public Integer id;

    @Column(name="descricao", nullable = false, unique = true)
    public String descricao;

    public SituacaoUsoTecnologiaEntity() {}

    public SituacaoUsoTecnologiaEntity(Integer id, String descricao) {
        this.descricao = descricao;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
