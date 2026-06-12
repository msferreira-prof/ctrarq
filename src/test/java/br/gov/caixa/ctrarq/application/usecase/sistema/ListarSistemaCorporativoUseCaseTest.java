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
        ArquiteturaRepositoryMock arquiteturaRepository = new ArquiteturaRepositoryMock();
        SistemaRepositoryMock sistemaRepository = new SistemaRepositoryMock();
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
        useCase.arquiteturaRepository = new ArquiteturaRepositoryMock();
        useCase.sistemaRepository = new SistemaRepositoryMock();

        assertThrows(RegistroNaoEncontradoException.class, () -> useCase.listarPorArquitetura(1L));
    }

    @Test
    void deveRecuperarSistemasClassificacaoArquitetural() {
        ListarSistemaCorporativoUseCase useCase = new ListarSistemaCorporativoUseCase();
        SistemaRepositoryMock sistemaRepository = new SistemaRepositoryMock();
        sistemaRepository.listaSemArquitetura = List.of(new SistemaCorporativoEntity(), new SistemaCorporativoEntity());
        useCase.sistemaRepository = sistemaRepository;
        useCase.arquiteturaRepository = new ArquiteturaRepositoryMock();

        List<SistemaCorporativoEntity> listaSistemas = useCase.listarSemClassificacaoArquitetural();

        assertEquals(2, listaSistemas.size());
    }

    static class SistemaRepositoryMock extends SistemaCorporativoRepository {
        List<SistemaCorporativoEntity> lista = List.of();
        List<SistemaCorporativoEntity> listaSemArquitetura = List.of();

        @Override
        public List<SistemaCorporativoEntity> listarPorArquitetura(Long idArquitetura) {
            return lista;
        }

        @Override
        public List<SistemaCorporativoEntity> recuperarSistemasClassificacaoArquitetural() {
            return listaSemArquitetura;
        }
    }

    static class ArquiteturaRepositoryMock extends ArquiteturaReferenciaRepository {
        Optional<ArquiteturaReferenciaEntity> value = Optional.empty();

        @Override
        public Optional<ArquiteturaReferenciaEntity> recuperarPorId(Long id) {
            return value;
        }
    }
}