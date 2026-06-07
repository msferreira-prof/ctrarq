package br.gov.caixa.ctrarq.domain.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDateTime;

@Entity
public class SistemaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String sigla;
    private String areaResponsavel;
    private String criticidade;

    // criticidade (ALTA, MEDIA, BAIXA)
    private String status;
    private String codigoArquitetura;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataAtualizacao;

    public SistemaEntity() {
    }

    public SistemaEntity(String nome, String sigla, String areaResponsavel, String criticidade, String codigoArquitetura, Long id) {
        this.nome = nome;
        this.sigla = sigla;
        this.areaResponsavel = areaResponsavel;
        this.criticidade = criticidade;
        this.codigoArquitetura = codigoArquitetura;
        this.id = id;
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

    public String getCriticidade() {
        return criticidade;
    }

    public void setCriticidade(String criticidade) {
        this.criticidade = criticidade;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCodigoArquitetura() {
        return codigoArquitetura;
    }

    public void setCodigoArquitetura(String codigoArquitetura) {
        this.codigoArquitetura = codigoArquitetura;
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
