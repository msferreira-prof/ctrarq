package br.gov.caixa.ctrarq.domain.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

import java.time.LocalDateTime;

@Entity
public class ClassificacaoArquiteturalEntity {
    @Id
    private Long id;

    @ManyToOne
    private SistemaEntity sistemaEntity;

    @ManyToOne
    private ArquiteturaReferenciaEntity arquiteturaReferenciaEntity;

    // private NivelAderencia nivelAderencia;
    private String justificativa;
    private String responsavelAvaliacao;
    private LocalDateTime dataAvaliacao;

    public ClassificacaoArquiteturalEntity() {}

    public ClassificacaoArquiteturalEntity(Long id, SistemaEntity sistemaEntity,
                                           ArquiteturaReferenciaEntity arquiteturaReferenciaEntity,
                                           // NivelAderencia nivelAderencia,
                                           String justificativa, String responsavelAvaliacao,
                                           LocalDateTime dataAvaliacao) {
            this.sistemaEntity = sistemaEntity;
            this.arquiteturaReferenciaEntity = arquiteturaReferenciaEntity;
            // this.nivelAderencia = nivelAderencia;
            this.justificativa = justificativa;
            this.responsavelAvaliacao = responsavelAvaliacao;
            this.dataAvaliacao = dataAvaliacao;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public SistemaEntity getSistema() {
        return sistemaEntity;
    }

    public void setSistema(SistemaEntity sistemaEntity) {
        this.sistemaEntity = sistemaEntity;
    }

    public ArquiteturaReferenciaEntity getArquiteturaReferencia() {
        return arquiteturaReferenciaEntity;
    }

    public void setArquiteturaReferencia(ArquiteturaReferenciaEntity arquiteturaReferenciaEntity) {
        this.arquiteturaReferenciaEntity = arquiteturaReferenciaEntity;
    }

    public String getJustificativa() {
        return justificativa;
    }

    public void setJustificativa(String justificativa) {
        this.justificativa = justificativa;
    }

    public String getResponsavelAvaliacao() {
        return responsavelAvaliacao;
    }

    public void setResponsavelAvaliacao(String responsavelAvaliacao) {
        this.responsavelAvaliacao = responsavelAvaliacao;
    }

    public LocalDateTime getDataAvaliacao() {
        return dataAvaliacao;
    }

    public void setDataAvaliacao(LocalDateTime dataAvaliacao) {
        this.dataAvaliacao = dataAvaliacao;
    }
}
