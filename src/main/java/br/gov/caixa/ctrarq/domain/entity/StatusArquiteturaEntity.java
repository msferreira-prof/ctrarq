package br.gov.caixa.ctrarq.domain.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Status_Arquitetura")
public class StatusArquiteturaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    public Integer id;

    @Column(name="descricao", nullable = false, unique = true)
    public String descricao;

    public StatusArquiteturaEntity() {}

    public StatusArquiteturaEntity(String descricao) {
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
