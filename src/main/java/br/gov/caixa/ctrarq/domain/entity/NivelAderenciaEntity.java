package br.gov.caixa.ctrarq.domain.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "NivelAderencia")
public class NivelAderenciaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name="id")
    public Long id;

    @Column(name="descricao", nullable = false, unique = true)
    public String descricao;

    public NivelAderenciaEntity() {}

    public NivelAderenciaEntity(String descricao) {
        this.descricao = descricao;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
