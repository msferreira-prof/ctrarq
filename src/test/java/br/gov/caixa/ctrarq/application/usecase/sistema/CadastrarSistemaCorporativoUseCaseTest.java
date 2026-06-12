package br.gov.caixa.ctrarq.application.usecase.sistema;

import br.gov.caixa.ctrarq.application.dto.request.SistemaCorporativoRequest;
import br.gov.caixa.ctrarq.domain.entity.CriticidadeEntity;
import br.gov.caixa.ctrarq.domain.entity.SistemaCorporativoEntity;
import br.gov.caixa.ctrarq.domain.entity.StatusSistemaEntity;
import br.gov.caixa.ctrarq.infrastructure.handler.exceptions.RegistroEmConflitoException;
import br.gov.caixa.ctrarq.infrastructure.handler.exceptions.RegistroNaoEncontradoException;
import br.gov.caixa.ctrarq.infrastructure.repository.CriticidadeRepository;
import br.gov.caixa.ctrarq.infrastructure.repository.SistemaCorporativoRepository;
import br.gov.caixa.ctrarq.infrastructure.repository.StatusSistemaRepository;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class CadastrarSistemaCorporativoUseCaseTest {

    @Test
    void deveCadastrarSistemaQuandoDadosForemValidos() {
        CadastrarSistemaCorporativoUseCase useCase = new CadastrarSistemaCorporativoUseCase();
        SistemaRepositoryMock sistemaRepository = new SistemaRepositoryMock();
        CriticidadeRepositoryMock criticidadeRepository = new CriticidadeRepositoryMock();
        StatusSistemaRepositoryMock statusRepository = new StatusSistemaRepositoryMock();

        CriticidadeEntity criticidade = new CriticidadeEntity();
        criticidade.setId(1);
        criticidade.setDescricao("Alta");
        criticidadeRepository.value = Optional.of(criticidade);

        StatusSistemaEntity status = new StatusSistemaEntity();
        status.setId(1);
        status.setDescricao("Ativo");
        statusRepository.value = Optional.of(status);

        useCase.sistemaRepository = sistemaRepository;
        useCase.criticidadeRepository = criticidadeRepository;
        useCase.statusSistemaRepository = statusRepository;

        SistemaCorporativoRequest request = new SistemaCorporativoRequest();
        request.nome = "Sistema de Crédito";
        request.sigla = "SISCR";
        request.areaResponsavel = "SISCR";
        request.idCriticidade = 1;
        request.idStatus = 1;

        useCase.cadastrar(request);

        assertNotNull(sistemaRepository.incluido);
        assertEquals("SISCR", sistemaRepository.incluido.getSigla());
        assertEquals("Sistema de Crédito", sistemaRepository.incluido.getNome());
        assertEquals("Alta", sistemaRepository.incluido.getCriticidade().getDescricao());
        assertEquals("Ativo", sistemaRepository.incluido.getStatus().getDescricao());
    }

    @Test
    void deveLancarConflitoQuandoSiglaJaExistir() {
        CadastrarSistemaCorporativoUseCase useCase = new CadastrarSistemaCorporativoUseCase();
        SistemaRepositoryMock sistemaRepository = new SistemaRepositoryMock();
        sistemaRepository.existeSigla = true;

        useCase.sistemaRepository = sistemaRepository;
        useCase.criticidadeRepository = new CriticidadeRepositoryMock();
        useCase.statusSistemaRepository = new StatusSistemaRepositoryMock();

        SistemaCorporativoRequest sistemaRequest = new SistemaCorporativoRequest();
        sistemaRequest.sigla = "SISCO";

        assertThrows(RegistroEmConflitoException.class, () -> useCase.cadastrar(sistemaRequest));
    }

    @Test
    void deveLancarNaoEncontradoQuandoCriticidadeNaoExistir() {
        CadastrarSistemaCorporativoUseCase useCase = new CadastrarSistemaCorporativoUseCase();
        SistemaRepositoryMock sistemaRepository = new SistemaRepositoryMock();
        CriticidadeRepositoryMock criticidadeRepository = new CriticidadeRepositoryMock();
        StatusSistemaRepositoryMock statusRepository = new StatusSistemaRepositoryMock();
        statusRepository.value = Optional.of(new StatusSistemaEntity("Ativo"));

        useCase.sistemaRepository = sistemaRepository;
        useCase.criticidadeRepository = criticidadeRepository;
        useCase.statusSistemaRepository = statusRepository;

        SistemaCorporativoRequest sistemaRequest = new SistemaCorporativoRequest();
        sistemaRequest.sigla = "SISAR";
        sistemaRequest.idCriticidade = 4;
        sistemaRequest.idStatus = 1;

        assertThrows(RegistroNaoEncontradoException.class, () -> useCase.cadastrar(sistemaRequest));
    }

    @Test
    void deveLancarNaoEncontradoQuandoStatusNaoExistir() {
        CadastrarSistemaCorporativoUseCase useCase = new CadastrarSistemaCorporativoUseCase();
        SistemaRepositoryMock sistemaRepository = new SistemaRepositoryMock();
        CriticidadeRepositoryMock criticidadeRepository = new CriticidadeRepositoryMock();
        StatusSistemaRepositoryMock statusRepository = new StatusSistemaRepositoryMock();

        CriticidadeEntity criticidade = new CriticidadeEntity();
        criticidade.setId(1);
        criticidadeRepository.value = Optional.of(criticidade);

        useCase.sistemaRepository = sistemaRepository;
        useCase.criticidadeRepository = criticidadeRepository;
        useCase.statusSistemaRepository = statusRepository;

        SistemaCorporativoRequest sistemaRequest = new SistemaCorporativoRequest();
        sistemaRequest.sigla = "SISAR";
        sistemaRequest.idCriticidade = 1;
        sistemaRequest.idStatus = 99;

        assertThrows(RegistroNaoEncontradoException.class, () -> useCase.cadastrar(sistemaRequest));
    }

    static class SistemaRepositoryMock extends SistemaCorporativoRepository {
        boolean existeSigla;
        SistemaCorporativoEntity incluido;

        @Override
        public boolean existeSistemaPorSigla(String sigla) {
            return existeSigla;
        }

        @Override
        public void incluir(SistemaCorporativoEntity sistemaCorporativo) {
            this.incluido = sistemaCorporativo;
        }
    }

    static class CriticidadeRepositoryMock extends CriticidadeRepository {
        Optional<CriticidadeEntity> value = Optional.empty();

        @Override
        public Optional<CriticidadeEntity> recuperarPorId(Integer id) {
            return value;
        }
    }

    static class StatusSistemaRepositoryMock extends StatusSistemaRepository {
        Optional<StatusSistemaEntity> value = Optional.empty();

        @Override
        public Optional<StatusSistemaEntity> recuperarPorId(Integer id) {
            return value;
        }
    }
}