package br.gov.caixa.ctrarq.infrastructure.repository;

import br.gov.caixa.ctrarq.domain.entity.ArquiteturaReferenciaEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class ArquiteturaReferenciaRepository implements PanacheRepository<ArquiteturaReferenciaEntity> {

    @Transactional
    public void incluir(ArquiteturaReferenciaEntity arquiteturaReferencia) {
        persist(arquiteturaReferencia);
    }

    @Transactional
    public void inativar(ArquiteturaReferenciaEntity arquiteturaReferencia) {
        persist(arquiteturaReferencia);
    }

    public List<ArquiteturaReferenciaEntity> listar() {
        return listAll();
    }

    public Optional<ArquiteturaReferenciaEntity> recuperarPorId(Long id) {
        return find("id = ?1", id).firstResultOptional();
    }

    public Optional<ArquiteturaReferenciaEntity> recuperarAtivaPorId(Long id) {
        return find("id = ?1 AND status.id = 1", id).firstResultOptional();
    }

    public boolean consultarNomeArquitetura(String nome) {
        return count("UPPER(nome) = UPPER(?1)", nome) > 0;
    }

}
