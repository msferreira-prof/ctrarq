package br.gov.caixa.ctrarq.infrastructure.mapper;

import br.gov.caixa.ctrarq.application.dto.response.ArquiteturaReferenciaResponse;
import br.gov.caixa.ctrarq.application.dto.response.TecnologiaResponse;
import br.gov.caixa.ctrarq.domain.entity.ArquiteturaReferenciaEntity;

import java.util.List;

public class ArquiteturaReferenciaMapper {

    public static ArquiteturaReferenciaResponse toResponse(ArquiteturaReferenciaEntity entity) {

        List<TecnologiaResponse> tecnologias = entity.getTecnologiasRecomendadas()
                    .stream()
                    .map(t -> new TecnologiaResponse(t.getId(), t.getNome()))
                    .toList();

            return new ArquiteturaReferenciaResponse(
                    entity.getId(),
                    entity.getNome(),
                    entity.getDescricao(),
                    entity.getTipoArquitetura().id,
                    entity.getStatus(),
                    tecnologias
            );
        }
    }
}
