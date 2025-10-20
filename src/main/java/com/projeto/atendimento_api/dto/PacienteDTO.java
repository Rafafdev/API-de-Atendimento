package com.projeto.atendimento_api.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Dados do paciente")
public class PacienteDTO {

    @Schema(description = "ID do paciente (gerado automaticamente)", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;

    @Schema(description = "Nome completo do paciente", example = "Rafaella Brunorio")
    private String nome;

    @Schema(description = "CPF do paciente", example = "12345678900")
    private String cpf;

    @Schema(description = "Telefone do paciente", example = "11999999999")
    private String telefone;

    public PacienteDTO() {
    }

    public PacienteDTO(Long id, String nome, String cpf, String telefone) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.telefone = telefone;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
}
