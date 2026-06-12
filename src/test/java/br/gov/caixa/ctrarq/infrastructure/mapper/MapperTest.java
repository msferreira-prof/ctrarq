
package br.gov.caixa.ctrarq.infrastructure.mapper;

import br.gov.caixa.ctrarq.application.dto.request.ClassificacaoArquiteturalRequest;
import br.gov.caixa.ctrarq.application.dto.request.SistemaCorporativoRequest;
import br.gov.caixa.ctrarq.application.dto.response.ArquiteturaReferenciaResponse;
import br.gov.caixa.ctrarq.application.dto.response.ClassificacaoArquiteturalResponse;
import br.gov.caixa.ctrarq.application.dto.response.SistemaCorporativoResponse;
import br.gov.caixa.ctrarq.application.dto.response.TecnologiaResponse;
import br.gov.caixa.ctrarq.domain.entity.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MapperTest {

    @Test
    void tecnologiaMapperTodosCampos() {

        TecnologiaEntity tecnologia = new TecnologiaEntity();
        tecnologia.setId(2);
        tecnologia.setNome("Java");
        tecnologia.setVersao("25");
        tecnologia.setObservacoes("Versão da Oracle");

        tecnologia.setCategoria(new CategoriaTecnologiaEntity(1, "Linguagem"));
        tecnologia.setSituacaoUso(new  SituacaoUsoTecnologiaEntity(1, "Ativa"));

        TecnologiaResponse tecnologiaResponse = TecnologiaMapper.toResponse(tecnologia);

        assertEquals(2L, tecnologiaResponse.id());
        assertEquals("Java", tecnologiaResponse.nome());
        assertEquals("Linguagem", tecnologiaResponse.categoria());
        assertEquals("25", tecnologiaResponse.versao());
        assertEquals("Ativa", tecnologiaResponse.situacao());
        assertEquals("Versão da Oracle", tecnologiaResponse.observacoes());
    }

    @Test
    void arquiteturaReferenciaMapperTecnologias() {
        TipoArquiteturaEntity tipo = new TipoArquiteturaEntity("Microsservicos");
        StatusArquiteturaEntity status = new StatusArquiteturaEntity("Ativa");

        TecnologiaEntity tecnologia = new TecnologiaEntity();
        tecnologia.setId(2);
        tecnologia.setNome("Java");
        ArquiteturaTecnologiaEntity arquiteturaTecnologia = new ArquiteturaTecnologiaEntity();
        arquiteturaTecnologia.setTecnologia(tecnologia);

        ArquiteturaReferenciaEntity arquitetura = new ArquiteturaReferenciaEntity();
        arquitetura.setId(1L);
        arquitetura.setNome("Microsservicos");
        arquitetura.setDescricao("Sobre Microsservicos");
        arquitetura.setTipoArquitetura(tipo);
        arquitetura.setStatus(status);
        arquitetura.setDataCriacao(LocalDateTime.now());
        arquitetura.setTecnologiasRecomendadas(List.of(arquiteturaTecnologia));

        ArquiteturaReferenciaResponse arquiteturaResponse = ArquiteturaReferenciaMapper.toResponse(arquitetura);

        assertEquals(1L, arquiteturaResponse.id());
        assertEquals("Microsservicos", arquiteturaResponse.tipoArquitetura());
        assertEquals("Ativa", arquiteturaResponse.status());
        assertEquals(1, arquiteturaResponse.tecnologias().size());
        assertEquals("Java", arquiteturaResponse.tecnologias().get(0).nome());
    }

    @Test
    void sistemaMapperRequestToEntity() {
        SistemaCorporativoRequest sistemaRequest = new SistemaCorporativoRequest();
        sistemaRequest.nome = "Sistema de Pagamento";
        sistemaRequest.sigla = "SISPG";
        sistemaRequest.areaResponsavel = "CEPAG";

        CriticidadeEntity criticidade = new CriticidadeEntity("Alta");
        StatusSistemaEntity status = new StatusSistemaEntity("Ativo");

        SistemaCorporativoEntity sistemaEntity = SistemaCorporativoMapper.toEntity(sistemaRequest, criticidade, status);
        SistemaCorporativoResponse sistemaResponse = SistemaCorporativoMapper.toResponse(sistemaEntity);

        assertEquals("Sistema de Pagamento", sistemaEntity.getNome());
        assertEquals("SISPG", sistemaResponse.sigla());
        assertEquals("Alta", sistemaResponse.criticidade());
        assertEquals("Ativo", sistemaResponse.status());
        assertNotNull(sistemaResponse.dataCriacao());
    }

    @Test
    void classificacaoMapperRequest() {
        SistemaCorporativoEntity sistema = new SistemaCorporativoEntity();
        sistema.setId(1L);
        ArquiteturaReferenciaEntity arquitetura = new ArquiteturaReferenciaEntity();
        arquitetura.setId(1L);
        NivelAderenciaEntity nivel = new NivelAderenciaEntity();
        nivel.setId(1);

        ClassificacaoArquiteturalRequest classificacaoRequest = new ClassificacaoArquiteturalRequest();
        classificacaoRequest.justificativa = "ok";
        classificacaoRequest.responsavelAvaliacao = "Jonas";

        ClassificacaoArquiteturalEntity classificacaoEntity = ClassificacaoArquiteturalMapper.toEntity(classificacaoRequest, sistema, arquitetura, nivel);
        ClassificacaoArquiteturalResponse classificacaoResponse = ClassificacaoArquiteturalMapper.toResponse(classificacaoEntity);

        assertEquals("Jonas", classificacaoEntity.getResponsavelAvaliacao());
        assertEquals(1L, classificacaoResponse.sistemaId());
        assertEquals(1L, classificacaoResponse.arquiteturaId());
        assertEquals(1, classificacaoResponse.nivelAderencia());
    }
}