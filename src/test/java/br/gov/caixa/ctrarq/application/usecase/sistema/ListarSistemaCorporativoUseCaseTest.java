package br.gov.caixa.ctrarq.application.usecase.sistema;

import br.gov.caixa.ctrarq.domain.entity.ArquiteturaReferenciaEntity;
import br.gov.caixa.ctrarq.domain.entity.SistemaCorporativoEntity;
import br.gov.caixa.ctrarq.infrastructure.handler.exceptions.RegistroNaoEncontradoException;
import br.gov.caixa.ctrarq.infrastructure.repository.ArquiteturaReferenciaRepository;
import br.gov.caixa.ctrarq.infrastructure.repository.SistemaCorporativoRepository;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class ListarSistemaCorporativoUseCaseTest {

    @Test
    void deveListarPorArquiteturaQuandoArquiteturaExistir() {
        ListarSistemaCorporativoUseCase useCase = new ListarSistemaCorporativoUseCase();
        FakeArquiteturaRepository arquiteturaRepository = new FakeArquiteturaRepository();
        FakeSistemaRepository sistemaRepository = new FakeSistemaRepository();
        ArquiteturaReferenciaEntity arquitetura = new ArquiteturaReferenciaEntity();
        arquitetura.setId(1L);
        arquiteturaRepository.value = Optional.of(arquitetura);
        sistemaRepository.lista = List.of(new SistemaCorporativoEntity());

        useCase.arquiteturaRepository = arquiteturaRepository;
        useCase.sistemaRepository = sistemaRepository;

        List<SistemaCorporativoEntity> retorno = useCase.listarPorArquitetura(1L);

        assertEquals(1, retorno.size());
    }

    @Test
    void deveLancarErroAoListarPorArquiteturaInexistente() {
        ListarSistemaCorporativoUseCase useCase = new ListarSistemaCorporativoUseCase();
        useCase.arquiteturaRepository = new FakeArquiteturaRepository();
        useCase.sistemaRepository = new FakeSistemaRepository();

        assertThrows(RegistroNaoEncontradoException.class, () -> useCase.listarPorArquitetura(88L));
    }

    @Test
    void deveListarSemArquitetura() {
        ListarSistemaCorporativoUseCase useCase = new ListarSistemaCorporativoUseCase();
        FakeSistemaRepository sistemaRepository = new FakeSistemaRepository();
        sistemaRepository.semArquitetura = List.of(new SistemaCorporativoEntity(), new SistemaCorporativoEntity());
        useCase.sistemaRepository = sistemaRepository;
        useCase.arquiteturaRepository = new FakeArquiteturaRepository();

        List<SistemaCorporativoEntity> retorno = useCase.listarSemArquitetura();

        assertEquals(2, retorno.size());
    }

    static class FakeSistemaRepository extends SistemaCorporativoRepository {
        List<SistemaCorporativoEntity> lista = List.of();
        List<SistemaCorporativoEntity> semArquitetura = List.of();

        @Override
        public List<SistemaCorporativoEntity> listarPorArquitetura(Long idArquitetura) {
            return lista;
        }

        @Override
        public List<SistemaCorporativoEntity> recuperarSistemasSemArquitetura() {
            return semArquitetura;
        }
    }

    static class FakeArquiteturaRepository extends ArquiteturaReferenciaRepository {
        Optional<ArquiteturaReferenciaEntity> value = Optional.empty();

        @Override
        public Optional<ArquiteturaReferenciaEntity> recuperarPorId(Long id) {
            return value;
        }
    }
}
