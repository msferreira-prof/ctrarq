package br.gov.caixa.ctrarq.domain.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "Sistema_Corporativo")
public class SistemaCorporativoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nome;

    @Column(nullable = false, unique = true)
    private String sigla;

    @Column(name = "area_responsavel" )
    private String areaResponsavel;

    @ManyToOne
    @JoinColumn(name = "criticidade", nullable = false)
    private CriticidadeEntity criticidade;

    @ManyToOne
    @JoinColumn(name = "status", nullable = false)
    private StatusSistemaEntity status;

    @ManyToOne
    @JoinColumn(name = "arquitetura_atual", nullable = false)
    private ArquiteturaReferenciaEntity arquitetura;

    @Column(name = "data_criacao", nullable = false)
    private LocalDateTime dataCriacao;

    @Column(name = "data_atualizacao")
    private LocalDateTime dataAtualizacao;


    public SistemaCorporativoEntity() {
    }

    public SistemaCorporativoEntity(String nome, String sigla, String areaResponsavel, CriticidadeEntity criticidade, StatusSistemaEntity status, ArquiteturaReferenciaEntity arquitetura) {
        this.nome = nome;
        this.sigla = sigla;
        this.areaResponsavel = areaResponsavel;
        this.criticidade = criticidade;
        this.status = status;
        this.arquitetura = arquitetura;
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

    public String getSigla() {
        return sigla;
    }

    public void setSigla(String sigla) {
        this.sigla = sigla;
    }

    public String getAreaResponsavel() {
        return areaResponsavel;
    }

    public void setAreaResponsavel(String areaResponsavel) {
        this.areaResponsavel = areaResponsavel;
    }

    public CriticidadeEntity getCriticidade() {
        return criticidade;
    }

    public void setCriticidade(CriticidadeEntity criticidade) {
        this.criticidade = criticidade;
    }

    public StatusSistemaEntity getStatus() {
        return status;
    }

    public void setStatus(StatusSistemaEntity status) {
        this.status = status;
    }

    public ArquiteturaReferenciaEntity getArquitetura() {
        return arquitetura;
    }

    public void setCodigoArquitetura(ArquiteturaReferenciaEntity arquitetura) {
        this.arquitetura = arquitetura;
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
}
