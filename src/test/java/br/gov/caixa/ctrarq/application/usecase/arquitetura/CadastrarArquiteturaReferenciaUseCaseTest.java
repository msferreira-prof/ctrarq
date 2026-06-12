package br.gov.caixa.ctrarq.application.usecase.arquitetura;

import br.gov.caixa.ctrarq.application.dto.request.ArquiteturaReferenciaRequest;
import br.gov.caixa.ctrarq.domain.entity.*;
import br.gov.caixa.ctrarq.infrastructure.handler.exceptions.RegistroEmConflitoException;
import br.gov.caixa.ctrarq.infrastructure.handler.exceptions.RegistroNaoEncontradoException;
import br.gov.caixa.ctrarq.infrastructure.repository.*;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class CadastrarArquiteturaReferenciaUseCaseTest {
    @Test
    void deveCadastrarArquiteturaSemTecnologias() {
        CadastrarArquiteturaReferenciaUseCase useCase = new CadastrarArquiteturaReferenciaUseCase();
        FakeArquiteturaRepository arquiteturaRepository = new FakeArquiteturaRepository();
        FakeTipoRepository tipoRepository = new FakeTipoRepository();
        FakeStatusRepository statusRepository = new FakeStatusRepository();

        TipoArquiteturaEntity tipo = new TipoArquiteturaEntity();
        tipo.setId(1);
        tipoRepository.value = Optional.of(tipo);

        StatusArquiteturaEntity status = new StatusArquiteturaEntity();
        status.setId(1);
        statusRepository.value = Optional.of(status);

        useCase.arquiteturaRepository = arquiteturaRepository;
        useCase.tipoArquiteturaRepository = tipoRepository;
        useCase.statusArquiteturaRepository = statusRepository;
        useCase.tecnologiaRepository = new FakeTecnologiaRepository();
        useCase.arquiteturaTecnologiaRepository = new FakeArquiteturaTecnologiaRepository();

        ArquiteturaReferenciaRequest request = arquiteturaRequest("Hexagonal", null);
        useCase.cadastrar(request);

        assertNotNull(arquiteturaRepository.incluida);
        assertEquals("Hexagonal", arquiteturaRepository.incluida.getNome());
        assertEquals(1, arquiteturaRepository.incluida.getTipoArquitetura().getId());
    }

    @Test
    void deveCadastrarArquiteturaComTecnologias() {
        CadastrarArquiteturaReferenciaUseCase useCase = new CadastrarArquiteturaReferenciaUseCase();
        FakeArquiteturaRepository arquiteturaRepository = new FakeArquiteturaRepository();
        FakeTipoRepository tipoRepository = new FakeTipoRepository();
        FakeStatusRepository statusRepository = new FakeStatusRepository();
        FakeTecnologiaRepository tecnologiaRepository = new FakeTecnologiaRepository();
        FakeArquiteturaTecnologiaRepository arquiteturaTecnologiaRepository = new FakeArquiteturaTecnologiaRepository();

        TipoArquiteturaEntity tipo = new TipoArquiteturaEntity();
        tipo.setId(1);
        StatusArquiteturaEntity status = new StatusArquiteturaEntity();
        status.setId(1);
        tipoRepository.value = Optional.of(tipo);
        statusRepository.value = Optional.of(status);

        TecnologiaEntity java = new TecnologiaEntity();
        java.setId(10);
        TecnologiaEntity quarkus = new TecnologiaEntity();
        quarkus.setId(11);
        tecnologiaRepository.valuesById.put(10, Optional.of(java));
        tecnologiaRepository.valuesById.put(11, Optional.of(quarkus));

        useCase.arquiteturaRepository = arquiteturaRepository;
        useCase.tipoArquiteturaRepository = tipoRepository;
        useCase.statusArquiteturaRepository = statusRepository;
        useCase.tecnologiaRepository = tecnologiaRepository;
        useCase.arquiteturaTecnologiaRepository = arquiteturaTecnologiaRepository;

        ArquiteturaReferenciaRequest request = arquiteturaRequest("Microsserviços", List.of(10, 11));
        useCase.cadastrar(request);

        assertNotNull(arquiteturaRepository.incluida);
        assertEquals(2, arquiteturaTecnologiaRepository.incluidas);
    }

    @Test
    void deveLancarConflitoQuandoNomeJaExistir() {
        CadastrarArquiteturaReferenciaUseCase useCase = new CadastrarArquiteturaReferenciaUseCase();
        FakeArquiteturaRepository arquiteturaRepository = new FakeArquiteturaRepository();
        arquiteturaRepository.nomeExiste = true;
        useCase.arquiteturaRepository = arquiteturaRepository;
        useCase.tipoArquiteturaRepository = new FakeTipoRepository();
        useCase.statusArquiteturaRepository = new FakeStatusRepository();
        useCase.tecnologiaRepository = new FakeTecnologiaRepository();
        useCase.arquiteturaTecnologiaRepository = new FakeArquiteturaTecnologiaRepository();

        assertThrows(RegistroEmConflitoException.class, () -> useCase.cadastrar(arquiteturaRequest("Duplicada", null)));
    }

    @Test
    void deveLancarErroQuandoTipoNaoExistir() {
        CadastrarArquiteturaReferenciaUseCase useCase = new CadastrarArquiteturaReferenciaUseCase();
        useCase.arquiteturaRepository = new FakeArquiteturaRepository();
        useCase.tipoArquiteturaRepository = new FakeTipoRepository();
        useCase.statusArquiteturaRepository = new FakeStatusRepository();
        useCase.tecnologiaRepository = new FakeTecnologiaRepository();
        useCase.arquiteturaTecnologiaRepository = new FakeArquiteturaTecnologiaRepository();

        assertThrows(RegistroNaoEncontradoException.class, () -> useCase.cadastrar(arquiteturaRequest("SemTipo", null)));
    }

    @Test
    void deveLancarErroQuandoTecnologiaNaoExistir() {
        CadastrarArquiteturaReferenciaUseCase useCase = new CadastrarArquiteturaReferenciaUseCase();
        FakeArquiteturaRepository arquiteturaRepository = new FakeArquiteturaRepository();
        FakeTipoRepository tipoRepository = new FakeTipoRepository();
        FakeStatusRepository statusRepository = new FakeStatusRepository();
        FakeTecnologiaRepository tecnologiaRepository = new FakeTecnologiaRepository();

        TipoArquiteturaEntity tipo = new TipoArquiteturaEntity();
        tipo.setId(1);
        StatusArquiteturaEntity status = new StatusArquiteturaEntity();
        status.setId(1);
        tipoRepository.value = Optional.of(tipo);
        statusRepository.value = Optional.of(status);
        tecnologiaRepository.valuesById.put(999, Optional.empty());

        useCase.arquiteturaRepository = arquiteturaRepository;
        useCase.tipoArquiteturaRepository = tipoRepository;
        useCase.statusArquiteturaRepository = statusRepository;
        useCase.tecnologiaRepository = tecnologiaRepository;
        useCase.arquiteturaTecnologiaRepository = new FakeArquiteturaTecnologiaRepository();

        assertThrows(RegistroNaoEncontradoException.class, () -> useCase.cadastrar(arquiteturaRequest("SemTech", List.of(999))));
    }

    private static ArquiteturaReferenciaRequest arquiteturaRequest(String nome, List<Integer> tecnologias) {
        ArquiteturaReferenciaRequest request = new ArquiteturaReferenciaRequest();
        request.nome = nome;
        request.descricao = "Arquitetura de teste";
        request.idTipoArquitetura = 1;
        request.idStatus = 1;
        request.tecnologias = tecnologias;
        return request;
    }

    static class FakeArquiteturaRepository extends ArquiteturaReferenciaRepository {
        boolean nomeExiste;
        ArquiteturaReferenciaEntity incluida;

        @Override
        public boolean consultarNomeArquitetura(String nome) {
            return nomeExiste;
        }

        @Override
        public void incluir(ArquiteturaReferenciaEntity arquiteturaReferencia) {
            this.incluida = arquiteturaReferencia;
        }
    }

    static class FakeTipoRepository extends TipoArquiteturaRepository {
        Optional<TipoArquiteturaEntity> value = Optional.empty();

        @Override
        public Optional<TipoArquiteturaEntity> recuperarPorId(Integer id) {
            return value;
        }
    }

    static class FakeStatusRepository extends StatusArquiteturaRepository {
        Optional<StatusArquiteturaEntity> value = Optional.empty();

        @Override
        public Optional<StatusArquiteturaEntity> recuperarPorId(Integer id) {
            return value;
        }
    }

    static class FakeTecnologiaRepository extends TecnologiaRepository {
        java.util.Map<Integer, Optional<TecnologiaEntity>> valuesById = new java.util.HashMap<>();

        @Override
        public Optional<TecnologiaEntity> recuperarPorId(Integer id) {
            return valuesById.getOrDefault(id, Optional.empty());
        }
    }

    static class FakeArquiteturaTecnologiaRepository extends ArquiteturaTecnologiaRepository {
        int incluidas;

        @Override
        public void incluir(ArquiteturaTecnologiaEntity arquiteturaTecnologia) {
            incluidas++;
        }
    }
}
