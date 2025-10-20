package com.projeto.atendimento_api.repository;

import com.projeto.atendimento_api.model.Cid10;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface Cid10Repository extends JpaRepository<Cid10, Long> {
    Optional<Cid10> findByCodigo(String codigo);
}
