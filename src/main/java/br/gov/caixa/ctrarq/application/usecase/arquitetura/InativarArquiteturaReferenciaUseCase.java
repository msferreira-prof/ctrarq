package br.gov.caixa.ctrarq.application.usecase.arquitetura;

import br.gov.caixa.ctrarq.domain.entity.ArquiteturaReferenciaEntity;
import br.gov.caixa.ctrarq.domain.entity.StatusArquiteturaEntity;
import br.gov.caixa.ctrarq.domain.enums.StatusArquiteturaEnum;
import br.gov.caixa.ctrarq.infrastructure.handler.exceptions.RegistroEmConflitoException;
import br.gov.caixa.ctrarq.infrastructure.handler.exceptions.RegistroNaoEncontradoException;
import br.gov.caixa.ctrarq.infrastructure.repository.ArquiteturaReferenciaRepository;
import br.gov.caixa.ctrarq.infrastructure.repository.StatusArquiteturaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@ApplicationScoped
public class InativarArquiteturaReferenciaUseCase {

    @Inject
    ArquiteturaReferenciaRepository arquiteturaRepository;

    @Inject
    StatusArquiteturaRepository statusRepository;

    @Transactional
    public void inativar(Long id) {

        Optional<ArquiteturaReferenciaEntity> arquiteturaEntity = arquiteturaRepository.recuperarPorId(id);
        if (arquiteturaEntity.isPresent()) {

            ArquiteturaReferenciaEntity arquitetura = arquiteturaEntity.get();
            if (arquitetura.getStatus().getId().equals(StatusArquiteturaEnum.INATIVA.getCodigo())) {
                throw new RegistroEmConflitoException("Arquitetura de referência informada já se encontra inativa");
            }

            Optional<StatusArquiteturaEntity> statusEntity = statusRepository.recuperarPorId(StatusArquiteturaEnum.INATIVA.getCodigo());
            if (statusEntity.isPresent()) {
                arquitetura.setStatus(statusEntity.get());
                arquitetura.setDataCriacao(LocalDateTime.now());
                arquiteturaRepository.inativar(arquitetura);

            } else {
                throw new RegistroNaoEncontradoException("Status de arquitetura informado não foi encontrado");
            }

        } else {
            throw new RegistroNaoEncontradoException("Arquitetura de referência informada não foi encontrada");
        }
    }
}
