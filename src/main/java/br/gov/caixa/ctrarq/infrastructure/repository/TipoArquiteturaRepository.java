package br.gov.caixa.ctrarq.infrastructure.repository;

import br.gov.caixa.ctrarq.domain.entity.TipoArquiteturaEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Optional;

@ApplicationScoped
public class TipoArquiteturaRepository implements PanacheRepository<TipoArquiteturaEntity> {

    public Optional<TipoArquiteturaEntity> recuperarPorId(Integer id) {
        return find("id", id).firstResultOptional();
    }
}
