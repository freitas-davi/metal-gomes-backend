package com.metalgomes.dto;

import jakarta.validation.constraints.NotBlank;

public class SolicitacaoRequest {

    @NotBlank(message = "nomeCliente é obrigatório")
    public String nomeCliente;

    @NotBlank(message = "numeroCliente é obrigatório")
    public String numeroCliente;

    @NotBlank(message = "tipoServico é obrigatório")
    public String tipoServico;

    public String observacoes;
}
