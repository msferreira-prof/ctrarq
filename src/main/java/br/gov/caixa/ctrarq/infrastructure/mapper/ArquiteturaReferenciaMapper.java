package br.gov.caixa.ctrarq.infrastructure.mapper;

import br.gov.caixa.ctrarq.application.dto.response.ArquiteturaReferenciaResponse;
import br.gov.caixa.ctrarq.application.dto.response.TecnologiaResponse;
import br.gov.caixa.ctrarq.domain.entity.ArquiteturaReferenciaEntity;
import br.gov.caixa.ctrarq.domain.entity.ArquiteturaTecnologiaEntity;

import java.util.List;

public class ArquiteturaReferenciaMapper {

    public static ArquiteturaReferenciaResponse toResponse(ArquiteturaReferenciaEntity arquiteturaReferenciaEntity) {

        List<TecnologiaResponse> tecnologias = arquiteturaReferenciaEntity.getTecnologiasRecomendadas()
                    .stream()
                    .map(ArquiteturaReferenciaMapper::recuperarArquiteturaTecnologia)
                    .toList();

            return new ArquiteturaReferenciaResponse(
                    arquiteturaReferenciaEntity.getId(),
                    arquiteturaReferenciaEntity.getNome(),
                    arquiteturaReferenciaEntity.getDescricao(),
                    arquiteturaReferenciaEntity.getTipoArquitetura().getDescricao(),
                    arquiteturaReferenciaEntity.getStatus().getDescricao(),
                    arquiteturaReferenciaEntity.getDataCriacao(),
                    tecnologias
        );
    }

    public static TecnologiaResponse recuperarArquiteturaTecnologia(ArquiteturaTecnologiaEntity arquiteturaTecnologiaEntity) {
        return TecnologiaMapper.toResponse(arquiteturaTecnologiaEntity.getTecnologia());
    }

}
