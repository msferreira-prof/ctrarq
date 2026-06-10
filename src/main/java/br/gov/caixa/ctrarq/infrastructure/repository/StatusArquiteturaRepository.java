package br.gov.caixa.ctrarq.infrastructure.repository;

import br.gov.caixa.ctrarq.domain.entity.StatusArquiteturaEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Optional;

@ApplicationScoped
public class StatusArquiteturaRepository implements PanacheRepository<StatusArquiteturaEntity> {

    public Optional<StatusArquiteturaEntity> riecuperarPorId(Integer id) {
        return find("id", id).firstResultOptional();
    }

}
