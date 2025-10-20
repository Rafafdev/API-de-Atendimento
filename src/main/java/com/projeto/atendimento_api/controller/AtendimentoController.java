package com.projeto.atendimento_api.controller;

import com.projeto.atendimento_api.model.Atendimento;
import com.projeto.atendimento_api.model.Paciente;
import com.projeto.atendimento_api.model.Cid10;
import com.projeto.atendimento_api.dto.AtendimentoDTO;
import com.projeto.atendimento_api.repository.AtendimentoRepository;
import com.projeto.atendimento_api.repository.PacienteRepository;
import com.projeto.atendimento_api.repository.Cid10Repository;
import com.projeto.atendimento_api.service.EmailService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/atendimentos")
public class AtendimentoController {

        private final AtendimentoRepository atendimentoRepository;
        private final PacienteRepository pacienteRepository;
        private final Cid10Repository cid10Repository;
        private final EmailService emailService;

        public AtendimentoController(
                        AtendimentoRepository atendimentoRepository,
                        PacienteRepository pacienteRepository,
                        Cid10Repository cid10Repository,
                        EmailService emailService) {
                this.atendimentoRepository = atendimentoRepository;
                this.pacienteRepository = pacienteRepository;
                this.cid10Repository = cid10Repository;
                this.emailService = emailService;
        }

        @GetMapping
        public List<AtendimentoDTO> getAllAtendimentos() {
                return atendimentoRepository.findAll().stream()
                                .map(a -> new AtendimentoDTO(
                                                a.getId(),
                                                a.getDescricao(),
                                                a.getObservacoes(),
                                                a.getPaciente().getId(),
                                                a.getCid10().getId(),
                                                a.getDataAtendimento().toLocalDate()))
                                .collect(Collectors.toList());
        }

        @PostMapping
        public ResponseEntity<?> createAtendimento(@RequestBody AtendimentoDTO dto) {
                Optional<Paciente> pacienteOpt = pacienteRepository.findById(dto.getPacienteId());
                if (pacienteOpt.isEmpty()) {
                        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Paciente não encontrado");
                }

                Optional<Cid10> cidOpt = cid10Repository.findById(dto.getCid10Id());
                if (cidOpt.isEmpty()) {
                        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("CID-10 não encontrado");
                }

                Atendimento atendimento = new Atendimento();
                atendimento.setDescricao(dto.getDescricao());
                atendimento.setObservacoes(dto.getObservacoes());
                atendimento.setPaciente(pacienteOpt.get());
                atendimento.setCid10(cidOpt.get());
                atendimento.setDataAtendimento(dto.getDataAtendimento() != null
                                ? dto.getDataAtendimento().atStartOfDay()
                                : LocalDateTime.now());

                atendimento = atendimentoRepository.save(atendimento);

                emailService.enviarEmail(
                                "rdoni.ekan@iamspe.sp.gov.br",
                                "Novo Atendimento Registrado",
                                "Paciente: " + pacienteOpt.get().getNome() +
                                                "\nDescrição: " + atendimento.getDescricao() +
                                                "\nData: " + atendimento.getDataAtendimento().toLocalDate());

                AtendimentoDTO responseDTO = new AtendimentoDTO(
                                atendimento.getId(),
                                atendimento.getDescricao(),
                                atendimento.getObservacoes(),
                                atendimento.getPaciente().getId(),
                                atendimento.getCid10().getId(),
                                atendimento.getDataAtendimento().toLocalDate());

                return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
        }

        @PutMapping("/{id}")
        public ResponseEntity<?> updateAtendimento(@PathVariable Long id, @RequestBody AtendimentoDTO dto) {
                Optional<Atendimento> atendimentoOpt = atendimentoRepository.findById(id);
                if (atendimentoOpt.isEmpty()) {
                        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Atendimento não encontrado");
                }

                Atendimento atendimento = atendimentoOpt.get();
                atendimento.setDescricao(dto.getDescricao());
                atendimento.setObservacoes(dto.getObservacoes());

                pacienteRepository.findById(dto.getPacienteId()).ifPresent(atendimento::setPaciente);
                cid10Repository.findById(dto.getCid10Id()).ifPresent(atendimento::setCid10);

                if (dto.getDataAtendimento() != null) {
                        atendimento.setDataAtendimento(dto.getDataAtendimento().atStartOfDay());
                }

                atendimentoRepository.save(atendimento);

                AtendimentoDTO responseDTO = new AtendimentoDTO(
                                atendimento.getId(),
                                atendimento.getDescricao(),
                                atendimento.getObservacoes(),
                                atendimento.getPaciente().getId(),
                                atendimento.getCid10().getId(),
                                atendimento.getDataAtendimento().toLocalDate());

                return ResponseEntity.ok(responseDTO);
        }
}
