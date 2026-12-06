package com.metalgomes.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public class RespostaRequest {

    @NotNull(message = "valorOrcamento é obrigatório")
    @DecimalMin(value = "0.01", message = "valorOrcamento deve ser maior que zero")
    public BigDecimal valorOrcamento;

    public String observacoesDono;
}
