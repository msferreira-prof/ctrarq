package br.gov.caixa.ctrarq.application.usecase.arquitetura;

import br.gov.caixa.ctrarq.application.dto.request.ArquiteturaReferenciaRequest;
import br.gov.caixa.ctrarq.domain.entity.*;
import br.gov.caixa.ctrarq.infrastructure.repository.*;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.WebApplicationException;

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
    public void cadastrar(ArquiteturaReferenciaRequest request) {

        if (arquiteturaRepository.consultarNomeArquitetura(request.nome)) {
            throw new WebApplicationException("Arquitetura com nome informado já está cadastrada", 409);
        }

        ArquiteturaReferenciaEntity arquiteturaReferenciaEntity = new ArquiteturaReferenciaEntity();
        arquiteturaReferenciaEntity.setNome(request.nome);
        arquiteturaReferenciaEntity.setDescricao(request.descricao);

        Optional<TipoArquiteturaEntity> tipoArquitetura = tipoArquiteturaRepository.buscarPorId(request.tipoArquitetura);
        if (tipoArquitetura.isEmpty()) {
            throw new WebApplicationException("Tipo de arquitetura não encontrado", 404);
        } else {
            arquiteturaReferenciaEntity.setTipoArquitetura(tipoArquitetura.get());
        }

        Optional<StatusArquiteturaEntity> statusArquitetura = statusArquiteturaRepository.buscarPorId(request.tipoArquitetura);
        if (statusArquitetura.isEmpty()) {
            throw new WebApplicationException("Status de arquitetura não encontrado", 404);
        } else {
            arquiteturaReferenciaEntity.setStatus(statusArquitetura.get());
        }

        arquiteturaRepository.incluir(arquiteturaReferenciaEntity);

        // registrando as tecnologias
        if (request.tecnologias != null && !request.tecnologias.isEmpty()) {

            List<TecnologiaEntity> tecnologiasEntity = new ArrayList<>();
            List<Integer> tecnologiasInformadas = request.tecnologias;
            for(Integer id: tecnologiasInformadas) {
                Optional<TecnologiaEntity> tecnologia = tecnologiaRepository.buscarPorId(id);

                if (tecnologia.isEmpty()) {
                    throw new WebApplicationException("Tecnologia não encontrada", 404);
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