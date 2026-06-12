package br.gov.caixa.ctrarq.application.usecase.sistema;

import br.gov.caixa.ctrarq.application.dto.request.SistemaCorporativoRequest;
import br.gov.caixa.ctrarq.domain.entity.CriticidadeEntity;
import br.gov.caixa.ctrarq.domain.entity.SistemaCorporativoEntity;
import br.gov.caixa.ctrarq.domain.entity.StatusSistemaEntity;
import br.gov.caixa.ctrarq.infrastructure.handler.exceptions.RegistroEmConflitoException;
import br.gov.caixa.ctrarq.infrastructure.handler.exceptions.RegistroNaoEncontradoException;
import br.gov.caixa.ctrarq.infrastructure.mapper.SistemaCorporativoMapper;
import br.gov.caixa.ctrarq.infrastructure.repository.CriticidadeRepository;
import br.gov.caixa.ctrarq.infrastructure.repository.SistemaCorporativoRepository;
import br.gov.caixa.ctrarq.infrastructure.repository.StatusSistemaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.Optional;

@ApplicationScoped
public class CadastrarSistemaCorporativoUseCase {

    @Inject
    SistemaCorporativoRepository sistemaRepository;

    @Inject
    CriticidadeRepository criticidadeRepository;

    @Inject
    StatusSistemaRepository statusSistemaRepository;

    @Transactional
    public void cadastrar(SistemaCorporativoRequest sistemaRequest) {

        if (sistemaRepository.existeSistemaPorSigla(sistemaRequest.sigla)) {
            throw new RegistroEmConflitoException("Sistema Corporativo com sigla informada já está cadastrada");
        }

        Optional<CriticidadeEntity> criticidade = criticidadeRepository.recuperarPorId(sistemaRequest.idCriticidade);
        if (criticidade.isEmpty()) {
            throw new RegistroNaoEncontradoException("Criticidade não foi encontrada");
        }

        Optional<StatusSistemaEntity> status = statusSistemaRepository.recuperarPorId(sistemaRequest.idStatus);
        if (status.isEmpty()) {
            throw new RegistroNaoEncontradoException("Status de sistama informado não foi encontrado");
        }

        SistemaCorporativoEntity sistemaCorporativoEntity =
                SistemaCorporativoMapper.toEntity(sistemaRequest, criticidade.get(), status.get());

        sistemaRepository.incluir(sistemaCorporativoEntity);
    }
}
