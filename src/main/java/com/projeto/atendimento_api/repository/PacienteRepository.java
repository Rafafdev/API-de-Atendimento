package com.projeto.atendimento_api.repository;

import com.projeto.atendimento_api.model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {
}
