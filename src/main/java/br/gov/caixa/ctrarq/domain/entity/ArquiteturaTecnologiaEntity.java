package br.gov.caixa.ctrarq.domain.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "Arquitetura_Tecnologia",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "ctrarq_uc_arquit_tecnol",
                        columnNames = { "id_arquitetura", "id_tecnologia" }
                )
        }
)
public class ArquiteturaTecnologiaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_arquitetura", nullable = false)
    private ArquiteturaReferenciaEntity arquitetura;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_tecnologia", nullable = false)
    private TecnologiaEntity tecnologia;

    @Column(name = "data_exclusao")
    private LocalDateTime dataExclusao;

    public ArquiteturaTecnologiaEntity() {
    }

    public ArquiteturaTecnologiaEntity(ArquiteturaReferenciaEntity arquitetura, TecnologiaEntity tecnologia, LocalDateTime dataExclusao) {
        this.arquitetura = arquitetura;
        this.tecnologia = tecnologia;
        this.dataExclusao = dataExclusao;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ArquiteturaReferenciaEntity getArquitetura() {
        return arquitetura;
    }

    public void setArquitetura(ArquiteturaReferenciaEntity arquitetura) {
        this.arquitetura = arquitetura;
    }

    public TecnologiaEntity getTecnologia() {
        return tecnologia;
    }

    public void setTecnologia(TecnologiaEntity tecnologia) {
        this.tecnologia = tecnologia;
    }

    public LocalDateTime getDataExclusao() {
        return dataExclusao;
    }

    public void setDataExclusao(LocalDateTime dataExclusao) {
        this.dataExclusao = dataExclusao;
    }
}
