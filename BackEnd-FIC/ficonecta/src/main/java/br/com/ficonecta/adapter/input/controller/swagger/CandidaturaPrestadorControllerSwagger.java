package br.com.ficonecta.adapter.input.controller.swagger;


import br.com.ficonecta.application.dto.response.CandidaturaResponse;
import br.com.ficonecta.infrastructure.exception.ErrorResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

import java.util.UUID;

@Tag(name = "Candidaturas do prestador", description = "Candidaturas do prestador às vagas.")
public interface CandidaturaPrestadorControllerSwagger {

    @Operation(summary = "Candidata-se a uma vaga",
            description = "Registra o interesse do prestador autenticado em uma vaga ABERTA, de hoje em diante. "
                    + "A candidatura nasce PENDENTE e cada prestador só pode se candidatar uma vez por vaga.")
    @SecurityRequirement(name = "bearerAuth")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Candidatura registrada",
                    content = @Content(schema = @Schema(implementation = CandidaturaResponse.class))),
            @ApiResponse(responseCode = "401", description = "Token ausente, inválido ou expirado"),
            @ApiResponse(responseCode = "403", description = "Usuário não possui o perfil PRESTADOR"),
            @ApiResponse(responseCode = "404", description = "Vaga ou perfil do prestador não encontrado",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Vaga indisponível ou candidatura já existente",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    ResponseEntity<CandidaturaResponse> candidatar(@Parameter(description = "Id da vaga") UUID vagaId);
}