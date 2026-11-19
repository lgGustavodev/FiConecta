package br.com.ficonecta.application.dto.response;

import br.com.ficonecta.domain.model.enums.StatusCandidatura;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CandidaturaResponse {

    private UUID id;
    private UUID vagaId;
    private StatusCandidatura status;
    private LocalDateTime createdAt;
}
