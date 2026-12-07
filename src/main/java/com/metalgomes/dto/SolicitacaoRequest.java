package com.metalgomes.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class SolicitacaoRequest {

    @NotBlank(message = "nomeCliente é obrigatório")
    @Size(max = 100, message = "nomeCliente deve ter no máximo 100 caracteres")
    public String nomeCliente;

    @NotBlank(message = "numeroCliente é obrigatório")
    @Size(max = 20, message = "numeroCliente deve ter no máximo 20 caracteres")
    public String numeroCliente;

    @NotBlank(message = "tipoServico é obrigatório")
    @Size(max = 100, message = "tipoServico deve ter no máximo 100 caracteres")
    public String tipoServico;

    @Size(max = 100, message = "comprimento deve ter no máximo 100 caracteres")
    public String comprimento;

    @Size(max = 2000, message = "observacoes deve ter no máximo 2000 caracteres")
    public String observacoes;
}
