package br.gov.caixa.ctrarq.infrastructure.repository;

import br.gov.caixa.ctrarq.domain.entity.ClassificacaoArquiteturalEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.util.List;

@ApplicationScoped
public class ClassificacaoArquiteturalRepository implements PanacheRepository<ClassificacaoArquiteturalEntity> {

    @Transactional
    public void registrar(ClassificacaoArquiteturalEntity classificacaoArquitetural) {
        persist(classificacaoArquitetural);
    }

    @Transactional
    public void atualizar(ClassificacaoArquiteturalEntity classificacaoArquitetural) {
        persist(classificacaoArquitetural);
    }

    public boolean recuperarClassificacao(Long sistemaId, Long arquiteturaId) {
        return count("sistema.id = ?1 AND arquitetura.id = ?2", sistemaId, arquiteturaId) > 0;
    }
}
