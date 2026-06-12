package br.gov.caixa.ctrarq.application.usecase.arquitetura;

import br.gov.caixa.ctrarq.domain.entity.ArquiteturaReferenciaEntity;
import br.gov.caixa.ctrarq.infrastructure.handler.exceptions.RegistroNaoEncontradoException;
import br.gov.caixa.ctrarq.infrastructure.repository.ArquiteturaReferenciaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.Optional;

@ApplicationScoped
public class ConsultarArquiteturaReferenciaUseCase {

    @Inject
    ArquiteturaReferenciaRepository arquiteturaRepository;

    public ArquiteturaReferenciaEntity consultarPorId(Long id) {
        Optional<ArquiteturaReferenciaEntity> arquiteturaReferenciaEntity = arquiteturaRepository.recuperarPorId(id);

        if (arquiteturaReferenciaEntity.isPresent()) {
            return arquiteturaReferenciaEntity.get();

        } else {
            throw new RegistroNaoEncontradoException("Arquitetura de referência solicitada não foi encontrada");
        }
    }
}
