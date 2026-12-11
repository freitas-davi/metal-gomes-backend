package com.metalgomes.model;

/**
 * Categorias válidas de portfólio — mantidas em sincronia com
 * `PortfolioCategory` no site (metal-gomes-projeto/src/types/portfolio.ts).
 */
public final class PortfolioCategorias {

    public static final String REGEX =
            "escadas|grades|barras-corrimao|moveis-decorativos|estruturas|outros";

    private PortfolioCategorias() {
    }
}
