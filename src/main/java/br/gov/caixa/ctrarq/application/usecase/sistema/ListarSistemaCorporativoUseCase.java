package br.gov.caixa.ctrarq.application.usecase.sistema;

import br.gov.caixa.ctrarq.domain.entity.ArquiteturaReferenciaEntity;
import br.gov.caixa.ctrarq.domain.entity.SistemaCorporativoEntity;
import br.gov.caixa.ctrarq.infrastructure.handler.exceptions.RegistroNaoEncontradoException;
import br.gov.caixa.ctrarq.infrastructure.repository.ArquiteturaReferenciaRepository;
import br.gov.caixa.ctrarq.infrastructure.repository.SistemaCorporativoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class ListarSistemaCorporativoUseCase {

    @Inject
    SistemaCorporativoRepository sistemaRepository;

    @Inject
    ArquiteturaReferenciaRepository arquiteturaRepository;

    public List<SistemaCorporativoEntity> listarPorArquitetura(Long idArquitetura) {

        Optional<ArquiteturaReferenciaEntity> arquiteturaReferenciaEntity = arquiteturaRepository.recuperarPorId(idArquitetura);
        if (arquiteturaReferenciaEntity.isEmpty()) {
            throw new RegistroNaoEncontradoException("Arquitetura de referência informada não encontrada");
        } else {
            return sistemaRepository.listarPorArquitetura(idArquitetura);
        }
    }

    public List<SistemaCorporativoEntity> listarSemClassificacaoArquitetural() {
        var sistemas = sistemaRepository.recuperarSistemasClassificacaoArquitetural();

        if (sistemas.isEmpty()) {
            throw new RegistroNaoEncontradoException("Não foram encontrados sistemas corporativos sem classificação arquitetural");
        } else {
            return sistemas;
        }
    }
}
