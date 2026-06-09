package br.gov.caixa.ctrarq.application.usecase.sistema;

import br.gov.caixa.ctrarq.infrastructure.repository.SistemaCorporativoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class CadastrarSistemaCorporativoUseCase {

    @Inject
    SistemaCorporativoRepository sitemaRepository;




}
