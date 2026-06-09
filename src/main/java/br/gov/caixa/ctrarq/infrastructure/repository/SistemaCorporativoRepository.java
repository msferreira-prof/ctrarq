package br.gov.caixa.ctrarq.infrastructure.repository;

import br.gov.caixa.ctrarq.domain.entity.ArquiteturaReferenciaEntity;
import br.gov.caixa.ctrarq.domain.entity.SistemaCorporativoEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class SistemaCorporativoRepository implements PanacheRepository<SistemaCorporativoEntity> {

    @Transactional
    public void incluir(SistemaCorporativoEntity sistemaCorporativo) {
        persist(sistemaCorporativo);
    }

    public List<SistemaCorporativoEntity> listar() {
        return listAll();
    }

    public Optional<SistemaCorporativoEntity> consultarPorId(Long id) {
        return find("id = ?1", id).firstResultOptional();
    }

    public Optional<SistemaCorporativoEntity> consultarAtivaPorId(Long id) {
        return find("id = ?1 AND status = 'ATIVA'", id).firstResultOptional();
    }

    public boolean consultarNomeSistema(String nome) {
        return count("UPPER(nome) = UPPER(?1)", nome) > 0;
    }

    @Transactional
    public void inativar(SistemaCorporativoEntity sistemaCorporativo) {
        persist(sistemaCorporativo);
    }

}
