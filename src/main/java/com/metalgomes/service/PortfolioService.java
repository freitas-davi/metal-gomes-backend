package com.metalgomes.service;

import com.metalgomes.dto.PortfolioItemResponse;
import com.metalgomes.dto.PortfolioUpdateRequest;
import com.metalgomes.dto.PortfolioUploadForm;
import com.metalgomes.model.PortfolioItem;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;

import java.util.List;

@ApplicationScoped
public class PortfolioService {

    private final FileStorageService fileStorageService;

    public PortfolioService(FileStorageService fileStorageService) {
        this.fileStorageService = fileStorageService;
    }

    @Transactional
    public PortfolioItemResponse criar(PortfolioUploadForm form) {
        PortfolioItem item = new PortfolioItem();
        item.id = java.util.UUID.randomUUID().toString();
        item.label = form.label;
        item.category = form.category;

        // Salva o arquivo e só então persiste — o registro nunca fica
        // meio-pronto no banco (image_url é NOT NULL).
        String nomeArquivo = fileStorageService.salvar(item.id, form.imagem);
        item.imageUrl = "/portfolio/imagens/" + nomeArquivo;

        item.persist();

        return PortfolioItemResponse.from(item);
    }

    @Transactional
    public PortfolioItemResponse atualizar(String id, PortfolioUpdateRequest request) {
        PortfolioItem item = buscarOuLancar(id);
        item.label = request.label;
        item.category = request.category;
        return PortfolioItemResponse.from(item);
    }

    @Transactional
    public void remover(String id) {
        PortfolioItem item = buscarOuLancar(id);
        String nomeArquivo = item.imageUrl.substring(item.imageUrl.lastIndexOf('/') + 1);
        item.delete();
        fileStorageService.remover(nomeArquivo);
    }

    public List<PortfolioItemResponse> listar(String category) {
        List<PortfolioItem> lista = category != null
                ? PortfolioItem.listarPorCategoria(category)
                : PortfolioItem.listarOrdenado();

        return lista.stream().map(PortfolioItemResponse::from).toList();
    }

    private PortfolioItem buscarOuLancar(String id) {
        PortfolioItem item = PortfolioItem.findById(id);
        if (item == null) {
            throw new NotFoundException("Item de portfólio não encontrado: " + id);
        }
        return item;
    }
}
