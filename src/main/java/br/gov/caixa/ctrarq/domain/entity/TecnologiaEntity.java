package br.gov.caixa.ctrarq.domain.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "Tecnologia")
public class TecnologiaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true)
    private String nome;

    @ManyToOne
    @JoinColumn(name = "categoria", nullable = false)
    private CategoriaTecnologiaEntity categoria;

    private String versao;

    @ManyToOne
    @JoinColumn(name = "situacao_uso", nullable = false)
    private SituacaoUsoTecnologiaEntity situacaoUso;

    @Column(length = 400)
    private String observacoes;

    @OneToMany(mappedBy = "tecnologia")
    private List<ArquiteturaTecnologiaEntity> arquiteturas;


    public TecnologiaEntity() {
    }

    public TecnologiaEntity(String nome, CategoriaTecnologiaEntity categoriaa, String versao, SituacaoUsoTecnologiaEntity situacaoUso, String observacoes, List<ArquiteturaTecnologiaEntity> arquiteturas) {
        this.nome = nome;
        this.categoria = categoriaa;
        this.versao = versao;
        this.situacaoUso = situacaoUso;
        this.observacoes = observacoes;
        this.arquiteturas = arquiteturas;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public CategoriaTecnologiaEntity getCategoriaa() {
        return categoria;
    }

    public void setCategoriaa(CategoriaTecnologiaEntity categoriaa) {
        this.categoria = categoriaa;
    }

    public String getVersao() {
        return versao;
    }

    public void setVersao(String versao) {
        this.versao = versao;
    }

    public SituacaoUsoTecnologiaEntity getSituacaoUso() {
        return situacaoUso;
    }

    public void setSituacaoUso(SituacaoUsoTecnologiaEntity situacaoUso) {
        this.situacaoUso = situacaoUso;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public CategoriaTecnologiaEntity getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaTecnologiaEntity categoria) {
        this.categoria = categoria;
    }

    public List<ArquiteturaTecnologiaEntity> getArquiteturas() {
        return arquiteturas;
    }

    public void setArquiteturas(List<ArquiteturaTecnologiaEntity> arquiteturas) {
        this.arquiteturas = arquiteturas;
    }
}
