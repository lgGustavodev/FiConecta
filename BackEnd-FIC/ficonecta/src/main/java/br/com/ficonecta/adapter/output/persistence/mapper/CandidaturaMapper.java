package br.com.ficonecta.adapter.output.persistence.mapper;

import br.com.ficonecta.application.dto.response.CandidaturaResponse;
import br.com.ficonecta.domain.model.Candidatura;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CandidaturaMapper {

    @Mapping(target = "vagaId", source = "vaga.id")
    CandidaturaResponse toResponse(Candidatura candidatura);
}
