package br.gov.caixa.ctrarq.infrastructure.repository;

import br.gov.caixa.ctrarq.domain.entity.NivelAderenciaEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.Optional;

@ApplicationScoped
public class NivelAderenciaRepository implements PanacheRepository<NivelAderenciaEntity> {

    public Optional<NivelAderenciaEntity> recuperarPorId(Integer id) {
        return find("id", id).firstResultOptional();
    }

}
