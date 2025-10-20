package com.projeto.atendimento_api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDate;

@Schema(description = "Dados de um atendimento médico")
public class AtendimentoDTO {

    @Schema(description = "ID do atendimento (gerado automaticamente)", accessMode = Schema.AccessMode.READ_ONLY)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;

    @Schema(description = "Descrição do atendimento", example = "Consulta de rotina")
    private String descricao;

    @Schema(description = "Observações adicionais do atendimento", example = "Paciente apresenta sintomas leves")
    private String observacoes;

    @Schema(description = "ID do paciente vinculado ao atendimento", example = "1")
    private Long pacienteId;

    @Schema(description = "ID do CID-10 vinculado", example = "1")
    private Long cid10Id;

    @Schema(description = "Data do atendimento (formato: yyyy-MM-dd)", example = "2025-10-20")
    private LocalDate dataAtendimento;

    public AtendimentoDTO() {
    }

    public AtendimentoDTO(Long id, String descricao, String observacoes, Long pacienteId, Long cid10Id,
            LocalDate dataAtendimento) {
        this.id = id;
        this.descricao = descricao;
        this.observacoes = observacoes;
        this.pacienteId = pacienteId;
        this.cid10Id = cid10Id;
        this.dataAtendimento = dataAtendimento;
    }

    // Getters e setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public LocalDate getDataAtendimento() {
        return dataAtendimento;
    }

    public void setDataAtendimento(LocalDate dataAtendimento) {
        this.dataAtendimento = dataAtendimento;
    }
}
