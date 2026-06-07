package br.gov.caixa.ctrarq.domain.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "Classificacao_Arquitetura")
public class ClassificacaoArquiteturalEntity {
    @Id
    private Long id;

    @ManyToOne
    @JoinColumn(name = "sistema", nullable = false)
    private SistemaCorporativoEntity sistema;

    @ManyToOne
    @JoinColumn(name = "arquitetura")
    private ArquiteturaReferenciaEntity arquitetura;

    // private NivelAderencia nivelAderencia;
    private String justificativa;

    @Column(name = "responsavel_avaliacao", nullable = false)
    private String responsavelAvaliacao;

    @Column(name = "data_avaliacao", nullable = false)
    private LocalDateTime dataAvaliacao;

    @ManyToOne
    @JoinColumn(name = "nivel_aderencia", nullable = false)
    private NivelAderenciaEntity nivelAderencia;

    public ClassificacaoArquiteturalEntity() {}

    public ClassificacaoArquiteturalEntity(SistemaCorporativoEntity sistema, ArquiteturaReferenciaEntity arquitetura, String justificativa, String responsavelAvaliacao, LocalDateTime dataAvaliacao, NivelAderenciaEntity nivelAderencia) {
        this.sistema = sistema;
        this.arquitetura = arquitetura;
        this.justificativa = justificativa;
        this.responsavelAvaliacao = responsavelAvaliacao;
        this.dataAvaliacao = dataAvaliacao;
        this.nivelAderencia = nivelAderencia;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public SistemaCorporativoEntity getSistema() {
        return sistema;
    }

    public void setSistema(SistemaCorporativoEntity sistema) {
        this.sistema = sistema;
    }

    public ArquiteturaReferenciaEntity getArquitetura() {
        return arquitetura;
    }

    public void setArquitetura(ArquiteturaReferenciaEntity arquitetura) {
        this.arquitetura = arquitetura;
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

    public NivelAderenciaEntity getNivelAderencia() {
        return nivelAderencia;
    }

    public void setNivelAderencia(NivelAderenciaEntity nivelAderencia) {
        this.nivelAderencia = nivelAderencia;
    }
}
