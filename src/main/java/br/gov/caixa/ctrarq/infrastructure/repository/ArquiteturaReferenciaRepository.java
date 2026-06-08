package br.gov.caixa.ctrarq.infrastructure.repository;

import br.gov.caixa.ctrarq.domain.entity.ArquiteturaReferenciaEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class ArquiteturaReferenciaRepository implements PanacheRepository<ArquiteturaReferenciaEntity> {

    /**
     * Cadastrar Arquitetura de Referência
     *
     * @param arquiteturaReferencia
     * @return
     */
    @Transactional
    public ArquiteturaReferenciaEntity cadastrar(ArquiteturaReferenciaEntity arquiteturaReferencia) {
        persist(arquiteturaReferencia);
        return arquiteturaReferencia;
    }

    ;

    /**
     * Listar todas as arquiteturas de referencia cadastradas
     *
     * @return
     */
    public List<ArquiteturaReferenciaEntity> listar() {
        return listAll();
    }

    /**
     * Consultar Arquitetura de Referência por Id
     *
     * @param id
     * @return
     */
    public Optional<ArquiteturaReferenciaEntity> consultarPorId(Long id) {
        return find("id = ?1", id).firstResultOptional();
    }

    /**
     * Consulta arquitetura ativa por ID (somente ativa).
     */
    public Optional<ArquiteturaReferenciaEntity> ConsultarAtivaPorId(Long id) {
        return find("id = ?1 AND status = 'ATIVA'", id).firstResultOptional();
    }
}
