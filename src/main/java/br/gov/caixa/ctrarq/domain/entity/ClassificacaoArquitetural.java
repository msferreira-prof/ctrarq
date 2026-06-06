package br.gov.caixa.ctrarq.domain.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

import java.time.LocalDateTime;

@Entity
public class ClassificacaoArquitetural {
    @Id
    private Long id;

    @ManyToOne
    private Sistema sistema;

    @ManyToOne
    private ArquiteturaReferenciaEntity arquiteturaReferenciaEntity;

    // private NivelAderencia nivelAderencia;
    private String justificativa;
    private String responsavelAvaliacao;
    private LocalDateTime dataAvaliacao;

    public ClassificacaoArquitetural() {}

    public ClassificacaoArquitetural(Long id, Sistema sistema,
                                     ArquiteturaReferenciaEntity arquiteturaReferenciaEntity,
                                     // NivelAderencia nivelAderencia,
                                     String justificativa, String responsavelAvaliacao,
                                     LocalDateTime dataAvaliacao) {
            this.sistema = sistema;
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

    public Sistema getSistema() {
        return sistema;
    }

    public void setSistema(Sistema sistema) {
        this.sistema = sistema;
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
