package com.metalgomes.dto;

import com.metalgomes.model.PortfolioCategorias;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class PortfolioUpdateRequest {

    @NotBlank(message = "label é obrigatório")
    @Size(max = 150, message = "label deve ter no máximo 150 caracteres")
    public String label;

    @NotBlank(message = "category é obrigatório")
    @Pattern(regexp = PortfolioCategorias.REGEX, message = "category inválida")
    public String category;
}
