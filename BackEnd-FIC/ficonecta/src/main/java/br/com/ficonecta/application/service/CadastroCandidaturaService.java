package br.com.ficonecta.application.service;


import br.com.ficonecta.adapter.output.persistence.mapper.CandidaturaMapper;
import br.com.ficonecta.application.dto.response.CandidaturaResponse;
import br.com.ficonecta.domain.model.Candidatura;
import br.com.ficonecta.domain.model.Prestador;
import br.com.ficonecta.domain.model.Vaga;
import br.com.ficonecta.domain.model.enums.StatusCandidatura;
import br.com.ficonecta.domain.model.enums.StatusVaga;
import br.com.ficonecta.domain.port.output.CandidaturaRepository;
import br.com.ficonecta.domain.port.output.PrestadorRepository;
import br.com.ficonecta.domain.port.output.VagaRepository;
import br.com.ficonecta.infrastructure.exception.JaCandidatouException;
import br.com.ficonecta.infrastructure.exception.PerfilNaoEncontradoException;
import br.com.ficonecta.infrastructure.exception.VagaIndisponivelException;
import br.com.ficonecta.infrastructure.exception.VagaNaoEncontradaException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.LocalDate;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class CadastroCandidaturaService {

    private final PrestadorRepository prestadorRepository;
    private final VagaRepository vagaRepository;
    private final CandidaturaRepository candidaturaRepository;
    private final CandidaturaMapper candidaturaMapper;
    private final Clock clock;

    @Transactional
    public CandidaturaResponse candidatar(UUID usuarioId, UUID vagaId) {

        Prestador prestador = prestadorRepository.findByUsuarioId(usuarioId)
                .orElseThrow(PerfilNaoEncontradoException::new);

        Vaga vaga = vagaRepository.findById(vagaId)
                .orElseThrow(() -> {
                    log.warn("Candidatura recusada: vaga não encontrada (vagaId={}, prestadorId={})",
                            vagaId, prestador.getId());
                    return new VagaNaoEncontradaException();
                });

        LocalDate hoje = LocalDate.now(clock);
        if (vaga.getStatus() != StatusVaga.ABERTA || vaga.getDataVaga().isBefore(hoje)) {
            log.warn("Candidatura recusada: vaga indisponível (vagaId={}, status={}, prestadorId={})",
                    vagaId, vaga.getStatus(), prestador.getId());
            throw new VagaIndisponivelException();
        }

        if (candidaturaRepository.existsByVagaIdAndPrestadorId(vagaId, prestador.getId())) {
            log.warn("Candidatura recusada: já existe (vagaId={}, prestadorId={})",
                    vagaId, prestador.getId());
            throw new JaCandidatouException();
        }

        Candidatura candidatura = Candidatura.builder()
                .vaga(vaga)
                .prestador(prestador)
                .status(StatusCandidatura.PENDENTE)
                .build();

        Candidatura salva = candidaturaRepository.save(candidatura);

        log.info("Candidatura criada (candidaturaId={}, vagaId={}, prestadorId={})",
                salva.getId(), vagaId, prestador.getId());

        return candidaturaMapper.toResponse(salva);
    }
}