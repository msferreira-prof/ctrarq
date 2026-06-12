package br.gov.caixa.ctrarq.application.usecase.arquitetura;

import br.gov.caixa.ctrarq.domain.entity.ArquiteturaReferenciaEntity;
import br.gov.caixa.ctrarq.infrastructure.handler.exceptions.RegistroNaoEncontradoException;
import br.gov.caixa.ctrarq.infrastructure.repository.ArquiteturaReferenciaRepository;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ListarArquiteturaReferenciaUseCaseTest {

    @Test
    void deveListarTodasAsArquiteturas() {
        ListarArquiteturaReferenciaUseCase useCase = new ListarArquiteturaReferenciaUseCase();
        FakeArquiteturaRepository repository = new FakeArquiteturaRepository();
        repository.lista = List.of(new ArquiteturaReferenciaEntity(), new ArquiteturaReferenciaEntity());
        useCase.arquiteturaRepository = repository;

        List<ArquiteturaReferenciaEntity> retorno = useCase.listarTodas();

        assertEquals(2, retorno.size());
    }

    @Test
    void deveLancarErroQuandoRepositorioRetornarNulo() {
        ListarArquiteturaReferenciaUseCase useCase = new ListarArquiteturaReferenciaUseCase();
        FakeArquiteturaRepository repository = new FakeArquiteturaRepository();
        repository.lista = null;
        useCase.arquiteturaRepository = repository;

        assertThrows(RegistroNaoEncontradoException.class, useCase::listarTodas);
    }

    static class FakeArquiteturaRepository extends ArquiteturaReferenciaRepository {
        List<ArquiteturaReferenciaEntity> lista;

        @Override
        public List<ArquiteturaReferenciaEntity> listar() {
            return lista;
        }
    }
}
