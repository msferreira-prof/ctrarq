package br.gov.caixa.ctrarq.domain.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "Arquitetura_Referencia")
public class ArquiteturaReferenciaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nome;

    private String descricao;

    @ManyToOne
    @JoinColumn(name = "tipo_arquitetura", nullable = false)
    private TipoArquiteturaEntity tipoArquitetura;

    @ManyToOne
    @JoinColumn(name = "status", nullable = false)
    private StatusArquiteturaEntity status;

    @Column(name = "data_criacao", nullable = false)
    private LocalDateTime dataCriacao;

    @Column(name = "data_atualizacao")
    private LocalDateTime dataAtualizacao;

    @OneToMany(mappedBy = "arquitetura")
    private List<ArquiteturaTecnologiaEntity> tecnologiasRecomendadas;

    public ArquiteturaReferenciaEntity() {}

    public ArquiteturaReferenciaEntity(String nome, String descricao, TipoArquiteturaEntity tipoArquitetura, StatusArquiteturaEntity status, LocalDateTime dataCriacao, LocalDateTime dataAtualizacao, List<ArquiteturaTecnologiaEntity> arquiteturasRecomendadas) {
        this.nome = nome;
        this.descricao = descricao;
        this.tipoArquitetura = tipoArquitetura;
        this.status = status;
        this.dataCriacao = dataCriacao;
        this.dataAtualizacao = dataAtualizacao;
        this.tecnologiasRecomendadas = arquiteturasRecomendadas;
    }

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

    public TipoArquiteturaEntity getTipoArquitetura() {
        return tipoArquitetura;
    }

    public void setTipoArquitetura(TipoArquiteturaEntity tipoArquitetura) {
        this.tipoArquitetura = tipoArquitetura;
    }

    public StatusArquiteturaEntity getStatus() {
        return status;
    }

    public void setStatus(StatusArquiteturaEntity status) {
        this.status = status;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public LocalDateTime getDataAtualizacao() {
        return dataAtualizacao;
    }

    public void setDataAtualizacao(LocalDateTime dataAtualizacao) {
        this.dataAtualizacao = dataAtualizacao;
    }

    public List<ArquiteturaTecnologiaEntity> getTecnologiasRecomendadas() {
        return tecnologiasRecomendadas;
    }

    public void setTecnologiasRecomendadas(List<ArquiteturaTecnologiaEntity> tecnologiasRecomendadas) {
        this.tecnologiasRecomendadas = tecnologiasRecomendadas;
    }
}
