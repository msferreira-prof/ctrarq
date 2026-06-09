package br.gov.caixa.ctrarq.application.usecase.arquitetura;

import br.gov.caixa.ctrarq.domain.entity.ArquiteturaReferenciaEntity;
import br.gov.caixa.ctrarq.infrastructure.repository.ArquiteturaReferenciaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.WebApplicationException;

import java.util.Optional;

@ApplicationScoped
public class ConsultarArquiteturaReferenciaUseCase {

    @Inject
    ArquiteturaReferenciaRepository arquiteturaRepository;

    public ArquiteturaReferenciaEntity consultarPorId(Long id) {
        Optional<ArquiteturaReferenciaEntity> arquiteturaReferenciaEntity = arquiteturaRepository.consultarPorId(id);
        if (! arquiteturaReferenciaEntity.isPresent()) {
            throw new WebApplicationException("Arquitetura solicitada não encontrada", 404);
        }

        return arquiteturaReferenciaEntity.get();
    }
}
