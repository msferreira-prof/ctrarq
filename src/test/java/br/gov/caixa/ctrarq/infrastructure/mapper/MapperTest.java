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
    void tecnologiaMapperDeveMapearTodosCampos() {
        TecnologiaEntity tecnologia = new TecnologiaEntity();
        tecnologia.setId(7);
        tecnologia.setNome("Java");
        tecnologia.setVersao("21");
        tecnologia.setObservacoes("LTS");

        CategoriaTecnologiaEntity categoria = new CategoriaTecnologiaEntity();
        categoria.setDescricao("Linguagem");
        tecnologia.setCategoria(categoria);

        SituacaoUsoTecnologiaEntity situacao = new SituacaoUsoTecnologiaEntity();
        situacao.setDescricao("Recomendada");
        tecnologia.setSituacaoUso(situacao);

        TecnologiaResponse response = TecnologiaMapper.toResponse(tecnologia);

        assertEquals(7L, response.id());
        assertEquals("Java", response.nome());
        assertEquals("Linguagem", response.categoria());
        assertEquals("21", response.versao());
        assertEquals("Recomendada", response.situacao());
        assertEquals("LTS", response.observacoes());
    }

    @Test
    void arquiteturaReferenciaMapperDeveMapearComTecnologias() {
        TipoArquiteturaEntity tipo = new TipoArquiteturaEntity();
        tipo.setDescricao("Microsserviços");
        StatusArquiteturaEntity status = new StatusArquiteturaEntity();
        status.setDescricao("Ativa");

        TecnologiaEntity tecnologia = new TecnologiaEntity();
        tecnologia.setId(1);
        tecnologia.setNome("Quarkus");
        ArquiteturaTecnologiaEntity arquiteturaTecnologia = new ArquiteturaTecnologiaEntity();
        arquiteturaTecnologia.setTecnologia(tecnologia);

        ArquiteturaReferenciaEntity arquitetura = new ArquiteturaReferenciaEntity();
        arquitetura.setId(10L);
        arquitetura.setNome("ARQ-10");
        arquitetura.setDescricao("descricao");
        arquitetura.setTipoArquitetura(tipo);
        arquitetura.setStatus(status);
        arquitetura.setDataCriacao(LocalDateTime.now());
        arquitetura.setTecnologiasRecomendadas(List.of(arquiteturaTecnologia));

        ArquiteturaReferenciaResponse response = ArquiteturaReferenciaMapper.toResponse(arquitetura);

        assertEquals(10L, response.id());
        assertEquals("Microsserviços", response.tipoArquitetura());
        assertEquals("Ativa", response.status());
        assertEquals(1, response.tecnologias().size());
        assertEquals("Quarkus", response.tecnologias().get(0).nome());
    }

    @Test
    void sistemaMapperDeveConverterRequestParaEntityEResponse() {
        SistemaCorporativoRequest request = new SistemaCorporativoRequest();
        request.nome = "Sistema A";
        request.sigla = "SISA";
        request.areaResponsavel = "AREA";

        CriticidadeEntity criticidade = new CriticidadeEntity();
        criticidade.setDescricao("Alta");
        StatusSistemaEntity status = new StatusSistemaEntity();
        status.setDescricao("Ativo");

        SistemaCorporativoEntity entity = SistemaCorporativoMapper.toEntity(request, criticidade, status);
        SistemaCorporativoResponse response = SistemaCorporativoMapper.toResponse(entity);

        assertEquals("Sistema A", entity.getNome());
        assertEquals("SISA", response.sigla());
        assertEquals("Alta", response.criticidade());
        assertEquals("Ativo", response.status());
        assertNotNull(response.dataCriacao());
    }

    @Test
    void classificacaoMapperDeveMapearEntityERequest() {
        SistemaCorporativoEntity sistema = new SistemaCorporativoEntity();
        sistema.setId(5L);
        ArquiteturaReferenciaEntity arquitetura = new ArquiteturaReferenciaEntity();
        arquitetura.setId(8L);
        NivelAderenciaEntity nivel = new NivelAderenciaEntity();
        nivel.setId(2);

        ClassificacaoArquiteturalRequest request = new ClassificacaoArquiteturalRequest();
        request.justificativa = "ok";
        request.responsavelAvaliacao = null;

        ClassificacaoArquiteturalEntity entity = ClassificacaoArquiteturalMapper.toEntity(request, sistema, arquitetura, nivel);
        ClassificacaoArquiteturalResponse response = ClassificacaoArquiteturalMapper.toResponse(entity);

        assertEquals("Não informado", entity.getResponsavelAvaliacao());
        assertEquals(5L, response.sistemaId());
        assertEquals(8L, response.arquiteturaId());
        assertEquals(2, response.nivelAderencia());
    }
}
