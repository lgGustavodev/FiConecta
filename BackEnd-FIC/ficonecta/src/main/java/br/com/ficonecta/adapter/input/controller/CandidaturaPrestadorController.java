package br.com.ficonecta.adapter.input.controller;


import br.com.ficonecta.adapter.input.controller.swagger.CandidaturaPrestadorControllerSwagger;
import br.com.ficonecta.application.dto.response.CandidaturaResponse;
import br.com.ficonecta.application.service.CadastroCandidaturaService;
import br.com.ficonecta.infrastructure.security.AutenticacaoUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/prestadores")
@RequiredArgsConstructor
public class CandidaturaPrestadorController implements CandidaturaPrestadorControllerSwagger {

    private final CadastroCandidaturaService cadastroCandidaturaService;
    private final AutenticacaoUtil autenticacaoUtil;

    @PostMapping("/vagas/{vagaId}/candidaturas")
    @Override
    public ResponseEntity<CandidaturaResponse> candidatar(@PathVariable UUID vagaId) {
        UUID usuarioId = autenticacaoUtil.getUsuarioIdAutenticado();
        CandidaturaResponse response = cadastroCandidaturaService.candidatar(usuarioId, vagaId);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}