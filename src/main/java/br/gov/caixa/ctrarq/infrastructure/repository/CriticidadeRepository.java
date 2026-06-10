package br.gov.caixa.ctrarq.infrastructure.repository;

import br.gov.caixa.ctrarq.domain.entity.CriticidadeEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Optional;

@ApplicationScoped
public class CriticidadeRepository implements PanacheRepository<CriticidadeEntity> {

    public Optional<CriticidadeEntity> recuperarPorId(Integer id) {
        return find("id", id).firstResultOptional();
    }

}
