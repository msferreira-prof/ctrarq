package br.gov.caixa.ctrarq.infrastructure.repository;

import br.gov.caixa.ctrarq.domain.entity.ArquiteturaReferenciaEntity;
import br.gov.caixa.ctrarq.domain.entity.ArquiteturaTecnologiaEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class ArquiteturaTecnologiaRepository implements PanacheRepository<ArquiteturaTecnologiaEntity> {

    @Transactional
    public void incluir(ArquiteturaTecnologiaEntity arquiteturaTecnologia) {
        persist(arquiteturaTecnologia);
    }

}
