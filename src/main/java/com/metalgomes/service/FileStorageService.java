package com.metalgomes.service;

import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.jboss.logging.Logger;
import org.jboss.resteasy.reactive.multipart.FileUpload;

import jakarta.enterprise.context.ApplicationScoped;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Set;

/**
 * Guarda os arquivos de imagem em disco (fora do banco) e expõe o nome
 * gerado para montar a URL pública servida por PortfolioResource.
 */
@ApplicationScoped
public class FileStorageService {

    private static final Logger LOG = Logger.getLogger(FileStorageService.class);
    private static final Set<String> EXTENSOES_PERMITIDAS = Set.of(".jpg", ".jpeg", ".png", ".webp", ".gif");

    @ConfigProperty(name = "portfolio.storage.path")
    String storagePath;

    /**
     * Salva o upload com um nome baseado no id do item (já gerado pelo
     * @PrePersist) e devolve só o nome do arquivo gravado.
     */
    public String salvar(String id, FileUpload imagem) {
        String extensao = extensaoDe(imagem.fileName());
        if (!EXTENSOES_PERMITIDAS.contains(extensao)) {
            throw new IllegalArgumentException("Formato de imagem não suportado: " + extensao);
        }

        try {
            Path diretorio = Path.of(storagePath);
            Files.createDirectories(diretorio);

            String nomeArquivo = id + extensao;
            Path destino = diretorio.resolve(nomeArquivo);

            Files.copy(imagem.uploadedFile(), destino, StandardCopyOption.REPLACE_EXISTING);

            return nomeArquivo;
        } catch (IOException e) {
            throw new RuntimeException("Falha ao salvar imagem do portfólio", e);
        }
    }

    public void remover(String nomeArquivo) {
        if (nomeArquivo == null || nomeArquivo.isBlank()) {
            return;
        }
        try {
            Files.deleteIfExists(Path.of(storagePath, nomeArquivo));
        } catch (IOException e) {
            LOG.warnf("Falha ao remover arquivo de imagem [arquivo=%s]: %s", nomeArquivo, e.getMessage());
        }
    }

    public Path caminhoDe(String nomeArquivo) {
        return Path.of(storagePath, nomeArquivo);
    }

    private String extensaoDe(String nomeOriginal) {
        if (nomeOriginal == null) {
            return "";
        }
        int i = nomeOriginal.lastIndexOf('.');
        return i >= 0 ? nomeOriginal.substring(i).toLowerCase() : "";
    }
}
