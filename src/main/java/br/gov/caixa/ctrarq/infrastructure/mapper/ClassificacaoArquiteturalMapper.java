package br.gov.caixa.ctrarq.infrastructure.mapper;

import br.gov.caixa.ctrarq.application.dto.request.ClassificacaoArquiteturalRequest;
import br.gov.caixa.ctrarq.application.dto.response.ClassificacaoArquiteturalResponse;
import br.gov.caixa.ctrarq.domain.entity.ArquiteturaReferenciaEntity;
import br.gov.caixa.ctrarq.domain.entity.ClassificacaoArquiteturalEntity;
import br.gov.caixa.ctrarq.domain.entity.NivelAderenciaEntity;
import br.gov.caixa.ctrarq.domain.entity.SistemaCorporativoEntity;

import java.time.LocalDateTime;
import java.util.Objects;

public class ClassificacaoArquiteturalMapper {

    public static ClassificacaoArquiteturalResponse toResponse(ClassificacaoArquiteturalEntity entity) {

        return new ClassificacaoArquiteturalResponse(
                entity.getSistema().getId(),
                entity.getArquitetura().getId(),
                entity.getNivelAderencia().getId(),
                entity.getJustificativa(),
                entity.getDataAvaliacao()
        );
    }

    public static ClassificacaoArquiteturalEntity toEntity(
            ClassificacaoArquiteturalRequest classificacaoArquiteturalRequest,
            SistemaCorporativoEntity sistema,
            ArquiteturaReferenciaEntity arquitetura,
            NivelAderenciaEntity nivelAderencia
    ) {
        ClassificacaoArquiteturalEntity classificacaoEntity = new ClassificacaoArquiteturalEntity();

        classificacaoEntity.setSistema(sistema);
        classificacaoEntity.setArquitetura(arquitetura);
        classificacaoEntity.setNivelAderencia(nivelAderencia);
        classificacaoEntity.setJustificativa(classificacaoArquiteturalRequest.justificativa);
        classificacaoEntity.setResponsavelAvaliacao(
                Objects.requireNonNullElse(classificacaoArquiteturalRequest.responsavelAvaliacao, "Não informado")
        );
        classificacaoEntity.setDataAvaliacao(LocalDateTime.now());

        return classificacaoEntity;
    }

}
