package com.metalgomes.model;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import io.quarkus.panache.common.Sort;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "portfolio_itens")
public class PortfolioItem extends PanacheEntityBase {

    @Id
    @Column(updatable = false, nullable = false)
    public String id;

    @Column(nullable = false)
    public String label;

    @Column(nullable = false)
    public String category;

    @Column(name = "image_url", nullable = false)
    public String imageUrl;

    @Column(name = "criado_em", nullable = false)
    public LocalDateTime criadoEm;

    @PrePersist
    public void prePersist() {
        if (this.id == null) {
            this.id = UUID.randomUUID().toString();
        }
        this.criadoEm = LocalDateTime.now();
    }

    public static List<PortfolioItem> listarOrdenado() {
        return listAll(Sort.ascending("criadoEm"));
    }

    public static List<PortfolioItem> listarPorCategoria(String category) {
        return list("category", Sort.ascending("criadoEm"), category);
    }
}
