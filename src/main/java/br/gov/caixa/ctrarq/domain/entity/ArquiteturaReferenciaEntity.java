package br.gov.caixa.ctrarq.domain.entity;

import br.gov.caixa.ctrarq.domain.enums.StatusArquitetura;
import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "ArquiteturaReferencia")
public class ArquiteturaReferenciaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nome;

    private String descricao;

    @Column(name="tipoArquitetura")
    private String tipoArquitetura;

    @Enumerated(EnumType.ORDINAL)
    private StatusArquitetura status;

    @ManyToMany
    @JoinTable(
            name="ArquiteturaTecnologia",
            joinColumns = @JoinColumns(name )
    )
    private List<> tecnologiasRecomendadas;
    private Date dataCriacao;
    private Date dataAtualizacao;

    public ArquiteturaReferenciaEntity() {}

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getTipoArquitetura() {
        return tipoArquitetura;
    }

    public void setTipoArquitetura(String tipoArquitetura) {
        this.tipoArquitetura = tipoArquitetura;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(Date dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public Date getDataAtualizacao() {
        return dataAtualizacao;
    }

    public void setDataAtualizacao(Date dataAtualizacao) {
        this.dataAtualizacao = dataAtualizacao;
    }
}
