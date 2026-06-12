package br.gov.caixa.ctrarq.application.usecase.sistema;

import br.gov.caixa.ctrarq.application.dto.request.ClassificacaoArquiteturalRequest;
import br.gov.caixa.ctrarq.domain.entity.ArquiteturaReferenciaEntity;
import br.gov.caixa.ctrarq.domain.entity.ClassificacaoArquiteturalEntity;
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

import java.time.LocalDateTime;
import java.util.List;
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

        Optional<SistemaCorporativoEntity> sistema = sistemaRepository.findByIdOptional(classificacaoRequest.idSistema);
        if (!sistema.isPresent()) {
            throw new RegistroNaoEncontradoException("Sistema corporativo informado não foi encontrado");
        }

        Optional<ArquiteturaReferenciaEntity> arquitetura = arquiteturaRepository.recuperarAtivaPorId(classificacaoRequest.idArquitetura);
        if (! arquitetura.isPresent()) {
            throw new RegistroNaoEncontradoException("Arquitetura de referência informada não foi encontrada ou está inativa");
        }

        Optional<NivelAderenciaEntity> nivelAderencia = nivelAderenciaRepository.recuperarPorId(classificacaoRequest.idNivelAderencia);
        if (!nivelAderencia.isPresent()) {
            throw new RegistroNaoEncontradoException("Nível de aderência informado não foi encontrado");
        }

        if (classificacaoRequest.responsavelAvaliacao.isEmpty()) {
            throw new RegistroEmConflitoException("Responsável pela avaliação não pode ser vazio (igual a espaços)");
        }

        if (classificacaoRepository.existeClassificacaoArquiteturalAtiva(classificacaoRequest.idSistema, classificacaoRequest.idArquitetura)) {
            throw new RegistroEmConflitoException("Sistema corporativo já está classificado para a arquitetura de referência informada");
        }

        classificacaoRepository.registrar(
                ClassificacaoArquiteturalMapper.toEntity(classificacaoRequest, sistema.get(), arquitetura.get(), nivelAderencia.get()));

        sistema.get().setArquitetura(arquitetura.get());
        sistema.get().setDataAtualizacao(LocalDateTime.now());
    }

    @Transactional
    public void atualizarClassificacao(ClassificacaoArquiteturalRequest classificacaoRequest) {

        Optional<SistemaCorporativoEntity> sistema = sistemaRepository.findByIdOptional(classificacaoRequest.idSistema);
        if (!sistema.isPresent()) {
            throw new RegistroNaoEncontradoException("Sistema corporativo informado não foi encontrado");
        }

        Optional<ArquiteturaReferenciaEntity> arquitetura = arquiteturaRepository.recuperarPorId(classificacaoRequest.idArquitetura);
        if (!arquitetura.isPresent()) {
            throw new RegistroNaoEncontradoException("Arquitetura de referência informada não foi encontrada ou inativa");
        }

        Optional<NivelAderenciaEntity> nivelAderencia = nivelAderenciaRepository.recuperarPorId(classificacaoRequest.idNivelAderencia);
        if (!nivelAderencia.isPresent()) {
            throw new RegistroNaoEncontradoException("Nível de aderência informado não foi encontrado");
        }

        if (classificacaoRequest.responsavelAvaliacao.isEmpty()) {
            throw new RegistroEmConflitoException("Responsável pela avalição informado não pode ser vazio (igual a espaços)");
        }

        Optional<ClassificacaoArquiteturalEntity> classificacaoAtual = classificacaoRepository.recuperarClassificacaoAtual(classificacaoRequest.idSistema);
        if (! classificacaoAtual.isPresent()) {
            throw new RegistroNaoEncontradoException("Este sistema não possui classificação ativa");
        }

        classificacaoRepository.desativar(classificacaoAtual.get(), null);
        classificacaoRepository.registrar(
                ClassificacaoArquiteturalMapper.toEntity(classificacaoRequest, sistema.get(), arquitetura.get(), nivelAderencia.get()));

        sistema.get().setArquitetura(arquitetura.get());
        sistema.get().setDataAtualizacao(LocalDateTime.now());
    }
}