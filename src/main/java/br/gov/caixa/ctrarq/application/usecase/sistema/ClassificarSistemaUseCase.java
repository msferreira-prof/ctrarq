package br.gov.caixa.ctrarq.application.usecase.sistema;

import br.gov.caixa.ctrarq.application.dto.request.ClassificacaoArquiteturalRequest;
import br.gov.caixa.ctrarq.domain.entity.ArquiteturaReferenciaEntity;
import br.gov.caixa.ctrarq.domain.entity.NivelAderenciaEntity;
import br.gov.caixa.ctrarq.domain.entity.SistemaCorporativoEntity;
import br.gov.caixa.ctrarq.infrastructure.handler.exceptions.RegistroEmConflitoException;
import br.gov.caixa.ctrarq.infrastructure.handler.exceptions.RegistroNaoEncontradoException;
import br.gov.caixa.ctrarq.infrastructure.mapper.ClassificacaoArquiteturalMapper;
import br.gov.caixa.ctrarq.infrastructure.repository.ArquiteturaReferenciaRepository;
import br.gov.caixa.ctrarq.infrastructure.repository.ClassificacaoArquiteturalRepository;
import br.gov.caixa.ctrarq.infrastructure.repository.NivelAderenciaRepository;
import br.gov.caixa.ctrarq.infrastructure.repository.SistemaCorporativoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.Optional;

@ApplicationScoped
public class ClassificarSistemaUseCase {

    @Inject
    SistemaCorporativoRepository sistemaRepository;

    @Inject
    ArquiteturaReferenciaRepository arquiteturaRepository;

    @Inject
    ClassificacaoArquiteturalRepository classificacaoRepository;

    @Inject
    NivelAderenciaRepository nivelAderenciaRepository;

    @Transactional
    public void classificar(ClassificacaoArquiteturalRequest classificacaoRequest) {

        Optional<SistemaCorporativoEntity> sistema = sistemaRepository.findByIdOptional(classificacaoRequest.sistema);
        if (!sistema.isPresent()) {
            throw new RegistroNaoEncontradoException("Sistema corporativo informado não foi encontrado");
        }

        Optional<ArquiteturaReferenciaEntity> arquitetura = arquiteturaRepository.recuperarPorId(classificacaoRequest.arquitetura);
        if (!arquitetura.isPresent()) {
        }

        Optional<NivelAderenciaEntity> nivelAderencia = nivelAderenciaRepository.recuperarPorId(classificacaoRequest.nivelAderencia);
        if (!nivelAderencia.isPresent()) {
            throw new RegistroNaoEncontradoException("Nível de aderência informado não foi encontrado");
        }

        if (classificacaoRepository.recuperarClassificacao(classificacaoRequest.sistema, classificacaoRequest.arquitetura)) {
            throw new RegistroEmConflitoException("Sistema corporativo já está classificado para a arquitetura de referência informada");
        }

        classificacaoRepository.registrar(
                ClassificacaoArquiteturalMapper.toEntity(classificacaoRequest, sistema.get(), arquitetura.get(), nivelAderencia.get()));
    }

    @Transactional
    public void atualizarClassificacao(ClassificacaoArquiteturalRequest classificacaoRequest) {

        Optional<SistemaCorporativoEntity> sistema = sistemaRepository.findByIdOptional(classificacaoRequest.sistema);
        if (!sistema.isPresent()) {
            throw new RegistroNaoEncontradoException("Sistema corporativo informado não foi encontrado");
        }

        Optional<ArquiteturaReferenciaEntity> arquitetura = arquiteturaRepository.recuperarPorId(classificacaoRequest.arquitetura);
        if (!arquitetura.isPresent()) {
        }

        Optional<NivelAderenciaEntity> nivelAderencia = nivelAderenciaRepository.recuperarPorId(classificacaoRequest.nivelAderencia);
        if (!nivelAderencia.isPresent()) {
            throw new RegistroNaoEncontradoException("Nível de aderência informado não foi encontrado");
        }

        if (classificacaoRepository.recuperarClassificacao(classificacaoRequest.sistema, classificacaoRequest.arquitetura)) {
            throw new RegistroEmConflitoException("Sistema corporativo já está classificado para a arquitetura de referência informada");
        }

        classificacaoRepository.registrar(
                ClassificacaoArquiteturalMapper.toEntity(classificacaoRequest, sistema.get(), arquitetura.get(), nivelAderencia.get()));
    }
}