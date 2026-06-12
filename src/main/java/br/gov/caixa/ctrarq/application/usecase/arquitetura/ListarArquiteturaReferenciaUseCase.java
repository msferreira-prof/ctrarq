package br.gov.caixa.ctrarq.application.usecase.arquitetura;

import br.gov.caixa.ctrarq.domain.entity.ArquiteturaReferenciaEntity;
import br.gov.caixa.ctrarq.infrastructure.handler.exceptions.RegistroNaoEncontradoException;
import br.gov.caixa.ctrarq.infrastructure.repository.ArquiteturaReferenciaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;

@ApplicationScoped
public class ListarArquiteturaReferenciaUseCase {

    @Inject
    ArquiteturaReferenciaRepository arquiteturaRepository;

    public List<ArquiteturaReferenciaEntity> listarTodas() {
        var arquiteturas = arquiteturaRepository.listar();

        if (arquiteturas.isEmpty()) {
            throw new RegistroNaoEncontradoException("Não foram encontradas arquiteturas de referência cadastradas");
        } else {
            return arquiteturas;
        }

    }
}
