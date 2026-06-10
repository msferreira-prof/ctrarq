package br.gov.caixa.ctrarq.application.usecase.arquitetura;

import br.gov.caixa.ctrarq.application.dto.request.ArquiteturaReferenciaRequest;
import br.gov.caixa.ctrarq.domain.entity.*;
import br.gov.caixa.ctrarq.infrastructure.handler.exceptions.RegistroEmConflitoException;
import br.gov.caixa.ctrarq.infrastructure.handler.exceptions.RegistroNaoEncontradoException;
import br.gov.caixa.ctrarq.infrastructure.repository.*;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class CadastrarArquiteturaReferenciaUseCase {

    @Inject
    ArquiteturaReferenciaRepository arquiteturaRepository;

    @Inject
    TecnologiaRepository tecnologiaRepository;

    @Inject
    TipoArquiteturaRepository tipoArquiteturaRepository;

    @Inject
    StatusArquiteturaRepository statusArquiteturaRepository;

    @Inject
    ArquiteturaTecnologiaRepository arquiteturaTecnologiaRepository;

    @Transactional
    public void cadastrar(ArquiteturaReferenciaRequest arquiteturaRequest) {

        if (arquiteturaRepository.consultarNomeArquitetura(arquiteturaRequest.nome)) {
            throw new RegistroEmConflitoException("Arquitetura de Referência com nome informado já está cadastrada");
        }

        ArquiteturaReferenciaEntity arquiteturaReferenciaEntity = new ArquiteturaReferenciaEntity();
        arquiteturaReferenciaEntity.setNome(arquiteturaRequest.nome);
        arquiteturaReferenciaEntity.setDescricao(arquiteturaRequest.descricao);

        Optional<TipoArquiteturaEntity> tipoArquitetura = tipoArquiteturaRepository.recuperarPorId(arquiteturaRequest.tipoArquitetura);
        if (tipoArquitetura.isEmpty()) {
            throw new RegistroNaoEncontradoException("Tipo de arquitetura não encontrado");
        } else {
            arquiteturaReferenciaEntity.setTipoArquitetura(tipoArquitetura.get());
        }

        Optional<StatusArquiteturaEntity> statusArquitetura = statusArquiteturaRepository.recuperarPorId(arquiteturaRequest.tipoArquitetura);
        if (statusArquitetura.isEmpty()) {
            throw new RegistroNaoEncontradoException("Status de arquitetura não encontrado");
        } else {
            arquiteturaReferenciaEntity.setStatus(statusArquitetura.get());
        }

        arquiteturaRepository.incluir(arquiteturaReferenciaEntity);

        // registrando as tecnologias
        if (arquiteturaRequest.tecnologias != null && !arquiteturaRequest.tecnologias.isEmpty()) {

            List<TecnologiaEntity> tecnologiasEntity = new ArrayList<>();
            List<Integer> tecnologiasInformadas = arquiteturaRequest.tecnologias;
            for(Integer id: tecnologiasInformadas) {
                Optional<TecnologiaEntity> tecnologia = tecnologiaRepository.recuperarPorId(id);

                if (tecnologia.isEmpty()) {
                    throw new RegistroNaoEncontradoException("Tecnologia não encontrada");
                } else {
                    tecnologiasEntity.add(tecnologia.get());
                }
            }

            for (TecnologiaEntity tecnologia : tecnologiasEntity) {
                ArquiteturaTecnologiaEntity arquiteturaTecnologia = new ArquiteturaTecnologiaEntity();
                arquiteturaTecnologia.setArquitetura(arquiteturaReferenciaEntity);
                arquiteturaTecnologia.setTecnologia(tecnologia);
                arquiteturaTecnologiaRepository.incluir(arquiteturaTecnologia);
            }
        }
    }
}