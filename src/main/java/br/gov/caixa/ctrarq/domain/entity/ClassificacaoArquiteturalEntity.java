package br.gov.caixa.ctrarq.domain.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "Classificacao_Arquitetural")
public class ClassificacaoArquiteturalEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_sistema", nullable = false)
    private SistemaCorporativoEntity sistema;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_arquitetura", nullable = false)
    private ArquiteturaReferenciaEntity arquitetura;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_nivel_aderencia", nullable = false)
    private NivelAderenciaEntity nivelAderencia;

    @Column(name = "data_avaliacao", nullable = false)
    private LocalDateTime dataAvaliacao;

    @Column
    private String justificativa;

    @Column(name = "responsavel_avaliacao", nullable = false)
    private String responsavelAvaliacao;

    @Column(name = "data_exclusao")
    private LocalDateTime dataExclusao;


    public ClassificacaoArquiteturalEntity() {}

    public ClassificacaoArquiteturalEntity(SistemaCorporativoEntity sistema,
                                           ArquiteturaReferenciaEntity arquitetura,
                                           NivelAderenciaEntity nivelAderencia,
                                           String justificativa,
                                           String responsavelAvaliacao,
                                           LocalDateTime dataAvaliacao) {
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

    public NivelAderenciaEntity getNivelAderencia() {
        return nivelAderencia;
    }

    public void setNivelAderencia(NivelAderenciaEntity nivelAderencia) {
        this.nivelAderencia = nivelAderencia;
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

    public LocalDateTime getDataExclusao() {
        return dataExclusao;
    }

    public void setDataExclusao(LocalDateTime dataExclusao) {
        this.dataExclusao = dataExclusao;
    }
}
