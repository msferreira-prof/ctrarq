package br.gov.caixa.ctrarq.repository;

import br.gov.caixa.ctrarq.domain.entity.ArquiteturaReferenciaEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
//
//@ApplicationScoped
//public class ArquiteturaReferenciaRepository implements PanacheRepository<ArquiteturaReferenciaEntity> {
//
//    @Transactional
//    public void salvar(ArquiteturaReferenciaDTO arquiteturaReferencia);
//
//    public Optional<ArquiteturaReferenciaDTO> buscarPorId(Long id);
//
//    Optional<ArquiteturaReferencia> buscarAtivaPorNome(String nome);
//
//
//}
//
//@ApplicationScoped
//public class AgenciaRepository implements PanacheRepository<Agencia> {
//    @Transactional
//    public void atualizarNomeProduto(Long id, String novoNome) {
//        update("nome = ?1 WHERE id = ?2", novoNome);
//    }
//}
