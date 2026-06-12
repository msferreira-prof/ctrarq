package br.gov.caixa.ctrarq.application.usecase.sistema;

import br.gov.caixa.ctrarq.application.dto.request.ClassificacaoArquiteturalRequest;
import br.gov.caixa.ctrarq.domain.entity.*;
import br.gov.caixa.ctrarq.infrastructure.handler.exceptions.RegistroEmConflitoException;
import br.gov.caixa.ctrarq.infrastructure.handler.exceptions.RegistroNaoEncontradoException;
import br.gov.caixa.ctrarq.infrastructure.repository.ArquiteturaReferenciaRepository;
import br.gov.caixa.ctrarq.infrastructure.repository.ClassificacaoArquiteturalRepository;
import br.gov.caixa.ctrarq.infrastructure.repository.NivelAderenciaRepository;
import br.gov.caixa.ctrarq.infrastructure.repository.SistemaCorporativoRepository;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class ClassificarSistemaUseCaseTest {

    @Test
    void deveClassificarSistemaComSucesso() {
        ClassificarSistemaUseCase useCase = newUseCase();
        FakeSistemaRepository sistemaRepository = new FakeSistemaRepository();
        FakeArquiteturaRepository arquiteturaRepository = new FakeArquiteturaRepository();
        FakeClassificacaoRepository classificacaoRepository = new FakeClassificacaoRepository();
        FakeNivelRepository nivelRepository = new FakeNivelRepository();
        SistemaCorporativoEntity sistema = new SistemaCorporativoEntity();
        sistema.setId(1L);

        ArquiteturaReferenciaEntity arquitetura = new ArquiteturaReferenciaEntity();
        arquitetura.setId(10L);
        NivelAderenciaEntity nivel = new NivelAderenciaEntity();
        nivel.setId(2);

        sistemaRepository.value = Optional.of(sistema);
        arquiteturaRepository.ativa = Optional.of(arquitetura);
        nivelRepository.value = Optional.of(nivel);

        useCase.sistemaRepository = sistemaRepository;
        useCase.arquiteturaRepository = arquiteturaRepository;
        useCase.classificacaoRepository = classificacaoRepository;
        useCase.nivelAderenciaRepository = nivelRepository;

        ClassificacaoArquiteturalRequest request = request(1L, 10L, 2);

        useCase.classificar(request);

        assertNotNull(classificacaoRepository.registrada);
        assertEquals(arquitetura, sistema.getArquitetura());
        assertNotNull(sistema.getDataAtualizacao());
    }

    @Test
    void deveLancarConflitoQuandoClassificacaoJaExistir() {
        ClassificarSistemaUseCase useCase = newUseCase();
        FakeSistemaRepository sistemaRepository = new FakeSistemaRepository();
        FakeArquiteturaRepository arquiteturaRepository = new FakeArquiteturaRepository();
        FakeClassificacaoRepository classificacaoRepository = new FakeClassificacaoRepository();
        FakeNivelRepository nivelRepository = new FakeNivelRepository();

        sistemaRepository.value = Optional.of(new SistemaCorporativoEntity());
        arquiteturaRepository.ativa = Optional.of(new ArquiteturaReferenciaEntity());
        nivelRepository.value = Optional.of(new NivelAderenciaEntity());
        classificacaoRepository.existeAtiva = true;

        useCase.sistemaRepository = sistemaRepository;
        useCase.arquiteturaRepository = arquiteturaRepository;
        useCase.classificacaoRepository = classificacaoRepository;
        useCase.nivelAderenciaRepository = nivelRepository;

        assertThrows(RegistroEmConflitoException.class, () -> useCase.classificar(request(1L, 10L, 2)));
    }

    @Test
    void deveAtualizarClassificacaoComSucesso() {
        ClassificarSistemaUseCase useCase = newUseCase();
        FakeSistemaRepository sistemaRepository = new FakeSistemaRepository();
        FakeArquiteturaRepository arquiteturaRepository = new FakeArquiteturaRepository();
        FakeClassificacaoRepository classificacaoRepository = new FakeClassificacaoRepository();
        FakeNivelRepository nivelRepository = new FakeNivelRepository();
        SistemaCorporativoEntity sistema = new SistemaCorporativoEntity();
        sistema.setId(2L);

        ArquiteturaReferenciaEntity arquitetura = new ArquiteturaReferenciaEntity();
        arquitetura.setId(20L);
        NivelAderenciaEntity nivel = new NivelAderenciaEntity();
        nivel.setId(3);
        ClassificacaoArquiteturalEntity classificacaoAtual = new ClassificacaoArquiteturalEntity();

        sistemaRepository.value = Optional.of(sistema);
        arquiteturaRepository.value = Optional.of(arquitetura);
        nivelRepository.value = Optional.of(nivel);
        classificacaoRepository.atual = Optional.of(classificacaoAtual);

        useCase.sistemaRepository = sistemaRepository;
        useCase.arquiteturaRepository = arquiteturaRepository;
        useCase.classificacaoRepository = classificacaoRepository;
        useCase.nivelAderenciaRepository = nivelRepository;

        useCase.atualizarClassificacao(request(2L, 20L, 3));

        assertEquals(classificacaoAtual, classificacaoRepository.desativada);
        assertNotNull(classificacaoRepository.registrada);
        assertEquals(arquitetura, sistema.getArquitetura());
        assertNotNull(sistema.getDataAtualizacao());
    }

    @Test
    void deveLancarErroAoAtualizarSemClassificacaoAtiva() {
        ClassificarSistemaUseCase useCase = newUseCase();
        FakeSistemaRepository sistemaRepository = new FakeSistemaRepository();
        FakeArquiteturaRepository arquiteturaRepository = new FakeArquiteturaRepository();
        FakeClassificacaoRepository classificacaoRepository = new FakeClassificacaoRepository();
        FakeNivelRepository nivelRepository = new FakeNivelRepository();

        sistemaRepository.value = Optional.of(new SistemaCorporativoEntity());
        arquiteturaRepository.value = Optional.of(new ArquiteturaReferenciaEntity());
        nivelRepository.value = Optional.of(new NivelAderenciaEntity());
        classificacaoRepository.atual = Optional.empty();

        useCase.sistemaRepository = sistemaRepository;
        useCase.arquiteturaRepository = arquiteturaRepository;
        useCase.classificacaoRepository = classificacaoRepository;
        useCase.nivelAderenciaRepository = nivelRepository;

        assertThrows(RegistroNaoEncontradoException.class, () -> useCase.atualizarClassificacao(request(1L, 1L, 1)));
    }

    @Test
    void deveLancarErroQuandoSistemaNaoExistir() {
        ClassificarSistemaUseCase useCase = newUseCase();
        FakeSistemaRepository sistemaRepository = new FakeSistemaRepository();
        useCase.sistemaRepository = sistemaRepository;
        useCase.arquiteturaRepository = new FakeArquiteturaRepository();
        useCase.classificacaoRepository = new FakeClassificacaoRepository();
        useCase.nivelAderenciaRepository = new FakeNivelRepository();

        assertThrows(RegistroNaoEncontradoException.class, () -> useCase.classificar(request(99L, 1L, 1)));
    }

    private static ClassificarSistemaUseCase newUseCase() {
        return new ClassificarSistemaUseCase();
    }

    private static ClassificacaoArquiteturalRequest request(Long idSistema, Long idArquitetura, Integer nivel) {
        ClassificacaoArquiteturalRequest request = new ClassificacaoArquiteturalRequest();
        request.idSistema = idSistema;
        request.idArquitetura = idArquitetura;
        request.idNivelAderencia = nivel;
        request.responsavelAvaliacao = "tester";
        return request;
    }

    static class FakeSistemaRepository extends SistemaCorporativoRepository {
        Optional<SistemaCorporativoEntity> value = Optional.empty();

        @Override
        public Optional<SistemaCorporativoEntity> findByIdOptional(Long id) {
            return value;
        }
    }

    static class FakeArquiteturaRepository extends ArquiteturaReferenciaRepository {
        Optional<ArquiteturaReferenciaEntity> ativa = Optional.empty();
        Optional<ArquiteturaReferenciaEntity> value = Optional.empty();

        @Override
        public Optional<ArquiteturaReferenciaEntity> recuperarAtivaPorId(Long id) {
            return ativa;
        }

        @Override
        public Optional<ArquiteturaReferenciaEntity> recuperarPorId(Long id) {
            return value;
        }
    }

    static class FakeClassificacaoRepository extends ClassificacaoArquiteturalRepository {
        boolean existeAtiva;
        ClassificacaoArquiteturalEntity registrada;
        ClassificacaoArquiteturalEntity desativada;
        Optional<ClassificacaoArquiteturalEntity> atual = Optional.empty();

        @Override
        public boolean existeClassificacaoArquiteturalAtiva(Long idSistema, Long idArquitetura) {
            return existeAtiva;
        }

        @Override
        public void registrar(ClassificacaoArquiteturalEntity classificacaoArquitetural) {
            this.registrada = classificacaoArquitetural;
        }

        @Override
        public void desativar(ClassificacaoArquiteturalEntity classificacaoArquitetural, java.time.LocalDateTime dataExclusao) {
            this.desativada = classificacaoArquitetural;
        }

        @Override
        public Optional<ClassificacaoArquiteturalEntity> recuperarClassificacaoAtual(Long idSistema) {
            return atual;
        }
    }

    static class FakeNivelRepository extends NivelAderenciaRepository {
        Optional<NivelAderenciaEntity> value = Optional.empty();

        @Override
        public Optional<NivelAderenciaEntity> recuperarPorId(Integer id) {
            return value;
        }
    }
}
