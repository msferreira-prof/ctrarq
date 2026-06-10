package br.gov.caixa.ctrarq.infrastructure.repository;

import br.gov.caixa.ctrarq.domain.entity.TecnologiaEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import java.util.Optional;


@ApplicationScoped
public class TecnologiaRepository implements PanacheRepository<TecnologiaEntity> {

    public Optional<TecnologiaEntity> recuperarPorId(Integer id) {
        return find("id", id).firstResultOptional();
    }
}
