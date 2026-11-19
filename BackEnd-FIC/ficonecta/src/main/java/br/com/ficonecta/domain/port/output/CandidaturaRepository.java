package br.com.ficonecta.domain.port.output;

import br.com.ficonecta.domain.model.Candidatura;

public interface CandidaturaRepository {
    Candidatura save(Candidatura candidatura);
}