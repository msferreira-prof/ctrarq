package br.gov.caixa.ctrarq.infrastructure.repository;

import br.gov.caixa.ctrarq.domain.entity.StatusSistemaEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Optional;

@ApplicationScoped
public class StatusSistemaRepository implements PanacheRepository<StatusSistemaEntity> {

    public Optional<StatusSistemaEntity> recuperarPorId(Integer id) {
        return find("id", id).firstResultOptional();
    }

}

