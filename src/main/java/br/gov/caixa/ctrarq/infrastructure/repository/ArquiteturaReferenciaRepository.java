package br.gov.caixa.ctrarq.infrastructure.repository;

import br.gov.caixa.ctrarq.domain.entity.ArquiteturaReferenciaEntity;
import br.gov.caixa.ctrarq.domain.entity.TecnologiaEntity;
import br.gov.caixa.ctrarq.infrastructure.handler.exceptions.RegistroNaoEncontradoException;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class ArquiteturaReferenciaRepository implements PanacheRepository<ArquiteturaReferenciaEntity> {

    @Transactional
    public void incluir(ArquiteturaReferenciaEntity arquiteturaReferencia) {
        persist(arquiteturaReferencia);
    }

    public List<ArquiteturaReferenciaEntity> listar() {
        return listAll();
    }

    public Optional<ArquiteturaReferenciaEntity> consultarPorId(Long id) {
        return find("id = ?1", id).firstResultOptional();
    }

    public Optional<ArquiteturaReferenciaEntity> consultarAtivaPorId(Long id) {
        return find("id = ?1 AND status = 'ATIVA'", id).firstResultOptional();
    }

    public boolean consultarNomeArquitetura(String nome) {
        return count("UPPER(nome) = UPPER(?1)", nome) > 0;
    }

    @Transactional
    public void inativar(ArquiteturaReferenciaEntity arquiteturaReferencia) {
        persist(arquiteturaReferencia);
    }
}
