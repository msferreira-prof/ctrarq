package br.gov.caixa.ctrarq.application.usecase.arquitetura;

import br.gov.caixa.ctrarq.domain.entity.ArquiteturaReferenciaEntity;
import br.gov.caixa.ctrarq.infrastructure.handler.exceptions.RegistroNaoEncontradoException;
import br.gov.caixa.ctrarq.infrastructure.repository.ArquiteturaReferenciaRepository;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class ConsultarArquiteturaReferenciaUseCaseTest {

    @Test
    void deveConsultarArquiteturaComSucesso() {
        ConsultarArquiteturaReferenciaUseCase useCase = new ConsultarArquiteturaReferenciaUseCase();
        FakeArquiteturaRepository repository = new FakeArquiteturaRepository();
        ArquiteturaReferenciaEntity arquitetura = new ArquiteturaReferenciaEntity();
        arquitetura.setId(10L);
        repository.value = Optional.of(arquitetura);
        useCase.arquiteturaRepository = repository;

        ArquiteturaReferenciaEntity retorno = useCase.consultarPorId(10L);

        assertEquals(10L, retorno.getId());
    }

    @Test
    void deveLancarNaoEncontradoQuandoNaoExistirArquitetura() {
        ConsultarArquiteturaReferenciaUseCase useCase = new ConsultarArquiteturaReferenciaUseCase();
        useCase.arquiteturaRepository = new FakeArquiteturaRepository();

        assertThrows(RegistroNaoEncontradoException.class, () -> useCase.consultarPorId(99L));
    }

    static class FakeArquiteturaRepository extends ArquiteturaReferenciaRepository {
        Optional<ArquiteturaReferenciaEntity> value = Optional.empty();

        @Override
        public Optional<ArquiteturaReferenciaEntity> recuperarPorId(Long id) {
            return value;
        }
    }
}
