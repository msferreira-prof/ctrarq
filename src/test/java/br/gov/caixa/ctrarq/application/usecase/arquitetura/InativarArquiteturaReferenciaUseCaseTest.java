package br.gov.caixa.ctrarq.application.usecase.arquitetura;

import br.gov.caixa.ctrarq.domain.entity.ArquiteturaReferenciaEntity;
import br.gov.caixa.ctrarq.domain.entity.StatusArquiteturaEntity;
import br.gov.caixa.ctrarq.domain.enums.StatusArquiteturaEnum;
import br.gov.caixa.ctrarq.infrastructure.handler.exceptions.RegistroEmConflitoException;
import br.gov.caixa.ctrarq.infrastructure.handler.exceptions.RegistroNaoEncontradoException;
import br.gov.caixa.ctrarq.infrastructure.repository.ArquiteturaReferenciaRepository;
import br.gov.caixa.ctrarq.infrastructure.repository.StatusArquiteturaRepository;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class InativarArquiteturaReferenciaUseCaseTest {

    @Test
    void deveInativarArquiteturaComSucesso() {
        InativarArquiteturaReferenciaUseCase useCase = new InativarArquiteturaReferenciaUseCase();
        FakeArquiteturaRepository arquiteturaRepository = new FakeArquiteturaRepository();
        FakeStatusRepository statusRepository = new FakeStatusRepository();

        StatusArquiteturaEntity ativa = new StatusArquiteturaEntity();
        ativa.setId(StatusArquiteturaEnum.ATIVA.getCodigo());
        ArquiteturaReferenciaEntity arquitetura = new ArquiteturaReferenciaEntity();
        arquitetura.setStatus(ativa);
        arquiteturaRepository.value = Optional.of(arquitetura);

        StatusArquiteturaEntity inativa = new StatusArquiteturaEntity();
        inativa.setId(StatusArquiteturaEnum.INATIVA.getCodigo());
        statusRepository.value = Optional.of(inativa);

        useCase.arquiteturaRepository = arquiteturaRepository;
        useCase.statusRepository = statusRepository;

        useCase.inativar(1L);

        assertEquals(inativa, arquiteturaRepository.inativada.getStatus());
        assertNotNull(arquiteturaRepository.inativada.getDataCriacao());
    }

    @Test
    void deveLancarConflitoQuandoJaEstiverInativa() {
        InativarArquiteturaReferenciaUseCase useCase = new InativarArquiteturaReferenciaUseCase();
        FakeArquiteturaRepository arquiteturaRepository = new FakeArquiteturaRepository();

        StatusArquiteturaEntity inativa = new StatusArquiteturaEntity();
        inativa.setId(StatusArquiteturaEnum.INATIVA.getCodigo());
        ArquiteturaReferenciaEntity arquitetura = new ArquiteturaReferenciaEntity();
        arquitetura.setStatus(inativa);
        arquiteturaRepository.value = Optional.of(arquitetura);

        useCase.arquiteturaRepository = arquiteturaRepository;
        useCase.statusRepository = new FakeStatusRepository();

        assertThrows(RegistroEmConflitoException.class, () -> useCase.inativar(1L));
    }

    @Test
    void deveLancarErroQuandoArquiteturaNaoExistir() {
        InativarArquiteturaReferenciaUseCase useCase = new InativarArquiteturaReferenciaUseCase();
        useCase.arquiteturaRepository = new FakeArquiteturaRepository();
        useCase.statusRepository = new FakeStatusRepository();

        assertThrows(RegistroNaoEncontradoException.class, () -> useCase.inativar(1L));
    }

    @Test
    void deveLancarErroQuandoStatusInativoNaoExistir() {
        InativarArquiteturaReferenciaUseCase useCase = new InativarArquiteturaReferenciaUseCase();
        FakeArquiteturaRepository arquiteturaRepository = new FakeArquiteturaRepository();
        FakeStatusRepository statusRepository = new FakeStatusRepository();

        StatusArquiteturaEntity ativa = new StatusArquiteturaEntity();
        ativa.setId(StatusArquiteturaEnum.ATIVA.getCodigo());
        ArquiteturaReferenciaEntity arquitetura = new ArquiteturaReferenciaEntity();
        arquitetura.setStatus(ativa);
        arquiteturaRepository.value = Optional.of(arquitetura);
        statusRepository.value = Optional.empty();

        useCase.arquiteturaRepository = arquiteturaRepository;
        useCase.statusRepository = statusRepository;

        assertThrows(RegistroNaoEncontradoException.class, () -> useCase.inativar(1L));
    }

    static class FakeArquiteturaRepository extends ArquiteturaReferenciaRepository {
        Optional<ArquiteturaReferenciaEntity> value = Optional.empty();
        ArquiteturaReferenciaEntity inativada;

        @Override
        public Optional<ArquiteturaReferenciaEntity> recuperarPorId(Long id) {
            return value;
        }

        @Override
        public void inativar(ArquiteturaReferenciaEntity arquiteturaReferencia) {
            this.inativada = arquiteturaReferencia;
        }
    }

    static class FakeStatusRepository extends StatusArquiteturaRepository {
        Optional<StatusArquiteturaEntity> value = Optional.empty();

        @Override
        public Optional<StatusArquiteturaEntity> recuperarPorId(Integer id) {
            return value;
        }
    }
}
