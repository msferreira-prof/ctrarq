package br.gov.caixa.ctrarq.infrastructure.repository;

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

    public Optional<SistemaCorporativoEntity> recuperarPorId(Long id) {
        return find("id = ?1", id).firstResultOptional();
    }

    public boolean consultarPorSigla(String sigla) {
        return count("UPPER(sigla) = UPPER(?1)", sigla) > 0;
    }

    public List<SistemaCorporativoEntity> listarPorArquitetura(Long idArquitetura) {
        return list("arquitetura.id = ?1", idArquitetura);
    }

    public List<SistemaCorporativoEntity> recuperarSistemasSemArquitetura() {
        return list("arquitetura IS NULL");
    }

    @Transactional
    public void inativar(SistemaCorporativoEntity sistemaCorporativo) {
        persist(sistemaCorporativo);
    }

}
