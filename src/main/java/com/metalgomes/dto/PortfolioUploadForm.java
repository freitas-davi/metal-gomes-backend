package com.metalgomes.dto;

import com.metalgomes.model.PortfolioCategorias;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import org.jboss.resteasy.reactive.PartType;
import org.jboss.resteasy.reactive.RestForm;
import org.jboss.resteasy.reactive.multipart.FileUpload;

import jakarta.ws.rs.core.MediaType;

public class PortfolioUploadForm {

    @RestForm
    @PartType(MediaType.TEXT_PLAIN)
    @NotBlank(message = "label é obrigatório")
    @Size(max = 150, message = "label deve ter no máximo 150 caracteres")
    public String label;

    @RestForm
    @PartType(MediaType.TEXT_PLAIN)
    @NotBlank(message = "category é obrigatório")
    @Pattern(regexp = PortfolioCategorias.REGEX, message = "category inválida")
    public String category;

    @RestForm("imagem")
    @NotNull(message = "imagem é obrigatória")
    public FileUpload imagem;
}
