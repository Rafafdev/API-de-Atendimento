package com.projeto.atendimento_api.dto;

public class AtendimentoCreateDTO {
    private String descricao;
    private String observacoes;
    private Long pacienteId;
    private Long cid10Id;

    public AtendimentoCreateDTO() {
    }

    // Getters e Setters
    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public Long getPacienteId() {
        return pacienteId;
    }

    public void setPacienteId(Long pacienteId) {
        this.pacienteId = pacienteId;
    }

    public Long getCid10Id() {
        return cid10Id;
    }

    public void setCid10Id(Long cid10Id) {
        this.cid10Id = cid10Id;
    }
}
