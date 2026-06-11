package br.gov.caixa.ctrarq.infrastructure.mapper;

import br.gov.caixa.ctrarq.application.dto.response.TecnologiaResponse;
import br.gov.caixa.ctrarq.domain.entity.TecnologiaEntity;

public class TecnologiaMapper {

    public static TecnologiaResponse toResponse(TecnologiaEntity tecnologiaEntity) {

        return new TecnologiaResponse(
                tecnologiaEntity.getId().longValue(),
                tecnologiaEntity.getNome(),
                tecnologiaEntity.getCategoria() != null ? tecnologiaEntity.getCategoria().getDescricao() : null,
                tecnologiaEntity.getVersao(),
                tecnologiaEntity.getSituacaoUso() != null ? tecnologiaEntity.getSituacaoUso().getDescricao() : null,
                tecnologiaEntity.getObservacoes()
        );
    }
}
