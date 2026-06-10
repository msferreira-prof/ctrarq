package br.gov.caixa.ctrarq.infrastructure.mapper;

import br.gov.caixa.ctrarq.application.dto.request.SistemaCorporativoRequest;
import br.gov.caixa.ctrarq.application.dto.response.ArquiteturaReferenciaResponse;
import br.gov.caixa.ctrarq.application.dto.response.SistemaCorporativoResponse;
import br.gov.caixa.ctrarq.application.dto.response.TecnologiaResponse;
import br.gov.caixa.ctrarq.domain.entity.*;

import java.time.LocalDateTime;
import java.util.List;

public class SistemaCorporativoMapper {

    public static SistemaCorporativoResponse toResponse(SistemaCorporativoEntity sistemaCorporativoEntity) {
        return new SistemaCorporativoResponse(
                sistemaCorporativoEntity.getNome(),
                sistemaCorporativoEntity.getSigla(),
                sistemaCorporativoEntity.getAreaResponsavel(),
                sistemaCorporativoEntity.getCriticidade().getDescricao(),
                sistemaCorporativoEntity.getStatus().getDescricao(),
                sistemaCorporativoEntity.getDataCriacao()
        );
    }

    public static SistemaCorporativoEntity toEntity(
            SistemaCorporativoRequest sistemaCorporativoRequest,
            CriticidadeEntity criticidade,
            StatusSistemaEntity status
    ) {
        SistemaCorporativoEntity sistemaCorporativoEntity = new SistemaCorporativoEntity();

        sistemaCorporativoEntity.setNome(sistemaCorporativoRequest.nome);
        sistemaCorporativoEntity.setSigla(sistemaCorporativoRequest.sigla);
        sistemaCorporativoEntity.setAreaResponsavel(sistemaCorporativoRequest.areaResponsavel);
        sistemaCorporativoEntity.setCriticidade(criticidade);
        sistemaCorporativoEntity.setStatus(status);
        sistemaCorporativoEntity.setDataCriacao(LocalDateTime.now());
        sistemaCorporativoEntity.setDataAtualizacao(null);

        return sistemaCorporativoEntity;
    }
}
