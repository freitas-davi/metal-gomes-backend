package com.metalgomes.model;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "orcamentos")
public class Orcamento extends PanacheEntityBase {

    @Id
    @Column(updatable = false, nullable = false)
    public String id;

    @Column(name = "nome_cliente", nullable = false)
    public String nomeCliente;

    @Column(name = "numero_cliente", nullable = false)
    public String numeroCliente;

    @Column(name = "tipo_servico", nullable = false)
    public String tipoServico;

    @Column(name = "comprimento", nullable = false)
    public String comprimento;

    @Column(length = 2000)
    public String observacoes;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    public OrcamentoStatus status;

    @Column(name = "data_solicitacao", nullable = false)
    public LocalDateTime dataSolicitacao;

    @Column(name = "valor_orcamento", precision = 10, scale = 2)
    public BigDecimal valorOrcamento;

    @Column(name = "observacoes_dono", length = 2000)
    public String observacoesDono;

    @Column(name = "data_resposta")
    public LocalDateTime dataResposta;

    @PrePersist
    public void prePersist() {
        this.id = UUID.randomUUID().toString();
        this.dataSolicitacao = LocalDateTime.now();
        this.status = OrcamentoStatus.PENDENTE;
    }

    public static List<Orcamento> findByStatus(OrcamentoStatus status) {
        return list("status", status);
    }
}
