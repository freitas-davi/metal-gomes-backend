package com.metalgomes.dto;

import com.metalgomes.model.PortfolioItem;

import java.time.LocalDateTime;

public class PortfolioItemResponse {

    public String id;
    public String label;
    public String category;
    public String imageUrl;
    public LocalDateTime criadoEm;

    public static PortfolioItemResponse from(PortfolioItem i) {
        PortfolioItemResponse r = new PortfolioItemResponse();
        r.id = i.id;
        r.label = i.label;
        r.category = i.category;
        r.imageUrl = i.imageUrl;
        r.criadoEm = i.criadoEm;
        return r;
    }
}
