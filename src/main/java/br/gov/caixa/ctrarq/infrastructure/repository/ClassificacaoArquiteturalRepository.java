package br.gov.caixa.ctrarq.infrastructure.repository;

import br.gov.caixa.ctrarq.domain.entity.ClassificacaoArquiteturalEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@ApplicationScoped
public class ClassificacaoArquiteturalRepository implements PanacheRepository<ClassificacaoArquiteturalEntity> {

    @Transactional
    public void registrar(ClassificacaoArquiteturalEntity classificacaoArquitetural) {
        persist(classificacaoArquitetural);
    }

    @Transactional
    public void desativar(ClassificacaoArquiteturalEntity classificacaoArquitetural, LocalDateTime dataExclusao) {
        if (classificacaoArquitetural.getDataExclusao() == null) {
            classificacaoArquitetural.setDataExclusao(Objects.requireNonNullElseGet(dataExclusao, LocalDateTime::now));
        }
        persist(classificacaoArquitetural);
    }

    public Optional<ClassificacaoArquiteturalEntity> recuperarClassificacaoAtual(Long idSistema) {
        return find("sistema.id = ?1 AND dataExclusao IS NULL", idSistema).firstResultOptional();
    }

    public boolean existeClassificacaoArquiteturalAtiva(Long idSistema, Long idArquitetura) {
        return find("sistema.id = ?1 AND arquitetura.id = ?2 AND dataExclusao IS NULL", idSistema, idArquitetura).count() > 0;
    }

}
