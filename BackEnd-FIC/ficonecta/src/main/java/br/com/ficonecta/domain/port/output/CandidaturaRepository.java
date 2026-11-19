package br.com.ficonecta.domain.port.output;

import br.com.ficonecta.domain.model.Candidatura;

import java.util.UUID;

public interface CandidaturaRepository {
    Candidatura save(Candidatura candidatura);

    boolean existsByVagaIdAndPrestadorId(UUID vagaId, UUID prestadorId);
}