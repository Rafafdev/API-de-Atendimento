package com.projeto.atendimento_api.controller;

import com.projeto.atendimento_api.model.Paciente;
import com.projeto.atendimento_api.dto.PacienteDTO;
import com.projeto.atendimento_api.dto.CondicaoDTO;
import com.projeto.atendimento_api.repository.PacienteRepository;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {

    private final PacienteRepository pacienteRepository;

    public PacienteController(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }

    @GetMapping
    public List<PacienteDTO> getAllPacientes() {
        return pacienteRepository.findAll()
                .stream()
                .map(p -> new PacienteDTO(p.getId(), p.getNome(), p.getCpf(), p.getTelefone()))
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PacienteDTO> getPacienteById(@PathVariable Long id) {
        Optional<Paciente> pacienteOpt = pacienteRepository.findById(id);
        if (pacienteOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Paciente p = pacienteOpt.get();
        return ResponseEntity.ok(new PacienteDTO(p.getId(), p.getNome(), p.getCpf(), p.getTelefone()));
    }

    @PostMapping
    public ResponseEntity<PacienteDTO> createPaciente(@RequestBody PacienteDTO dto) {
        Paciente p = new Paciente();
        p.setNome(dto.getNome());
        p.setCpf(dto.getCpf());
        p.setTelefone(dto.getTelefone());

        p = pacienteRepository.save(p);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new PacienteDTO(p.getId(), p.getNome(), p.getCpf(), p.getTelefone()));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PacienteDTO> updatePaciente(@PathVariable Long id, @RequestBody PacienteDTO dto) {
        Optional<Paciente> pacienteOpt = pacienteRepository.findById(id);
        if (pacienteOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Paciente p = pacienteOpt.get();
        p.setNome(dto.getNome());
        p.setCpf(dto.getCpf());
        p.setTelefone(dto.getTelefone());

        pacienteRepository.save(p);
        return ResponseEntity.ok(new PacienteDTO(p.getId(), p.getNome(), p.getCpf(), p.getTelefone()));
    }

    @GetMapping("/{id}/condicoes")
    public ResponseEntity<List<CondicaoDTO>> getCondicoesByPaciente(@PathVariable Long id) {
        Optional<Paciente> pacienteOpt = pacienteRepository.findById(id);
        if (pacienteOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Paciente paciente = pacienteOpt.get();

        List<CondicaoDTO> condicoes = paciente.getAtendimentos()
                .stream()
                .map(a -> new CondicaoDTO(
                        a.getDescricao(),
                        a.getCid10() != null ? a.getCid10().getCodigo() : "Sem CID",
                        a.getCid10() != null ? a.getCid10().getDescricao() : "Sem CID"))
                .collect(Collectors.toList());

        return ResponseEntity.ok(condicoes);
    }

}
