package com.projeto.atendimento_api.dto;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Condição médica do paciente em um atendimento")
public class CondicaoDTO {

    @Schema(description = "Anotação feita pelo médico", example = "Paciente testa positivo para gripe suína")
    private String anotacao;

    @Schema(description = "Código CID-10 da doença", example = "J09")
    private String cidCodigo;

    @Schema(description = "Descrição do CID-10", example = "Influenza due to identified zoonotic or pandemic influenza virus")
    private String cidDescricao;

    public CondicaoDTO() {
    }

    public CondicaoDTO(String anotacao, String cidCodigo, String cidDescricao) {
        this.anotacao = anotacao;
        this.cidCodigo = cidCodigo;
        this.cidDescricao = cidDescricao;
    }

    public String getAnotacao() {
        return anotacao;
    }

    public void setAnotacao(String anotacao) {
        this.anotacao = anotacao;
    }

    public String getCidCodigo() {
        return cidCodigo;
    }

    public void setCidCodigo(String cidCodigo) {
        this.cidCodigo = cidCodigo;
    }

    public String getCidDescricao() {
        return cidDescricao;
    }

    public void setCidDescricao(String cidDescricao) {
        this.cidDescricao = cidDescricao;
    }
}
