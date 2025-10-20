package com.projeto.atendimento_api.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Atendimento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String descricao;

    @ManyToOne
    private Paciente paciente;

    @ManyToOne
    private Cid10 cid10;

    private LocalDateTime dataAtendimento;

    private String observacoes;

    public Atendimento() {}

    public Atendimento(Paciente paciente, Cid10 cid10, LocalDateTime dataAtendimento, String observacoes) {
        this.paciente = paciente;
        this.cid10 = cid10;
        this.dataAtendimento = dataAtendimento;
        this.observacoes = observacoes;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Paciente getPaciente() { return paciente; }
    public void setPaciente(Paciente paciente) { this.paciente = paciente; }

    public Cid10 getCid10() { return cid10; }
    public void setCid10(Cid10 cid10) { this.cid10 = cid10; }

    public LocalDateTime getDataAtendimento() { return dataAtendimento; }
    public void setDataAtendimento(LocalDateTime dataAtendimento) { this.dataAtendimento = dataAtendimento; }

    public String getObservacoes() { return observacoes; }
    public void setObservacoes(String observacoes) { this.observacoes = observacoes; }

    public String getDescricao() {return descricao;}

    public void setDescricao(String descricao) {this.descricao = descricao;}
}

