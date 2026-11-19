package br.com.ficonecta.adapter.output.persistence.repository;

import br.com.ficonecta.domain.model.Candidatura;
import br.com.ficonecta.domain.port.output.CandidaturaRepository;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CandidaturaJpaRepository extends CandidaturaRepository, JpaRepository<Candidatura, UUID> {

}