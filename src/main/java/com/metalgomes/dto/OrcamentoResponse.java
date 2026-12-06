package com.metalgomes.dto;

import com.metalgomes.model.Orcamento;
import com.metalgomes.model.OrcamentoStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class OrcamentoResponse {

    public String id;
    public String nomeCliente;
    public String numeroCliente;
    public String tipoServico;
    public String observacoes;
    public OrcamentoStatus status;
    public LocalDateTime dataSolicitacao;
    public BigDecimal valorOrcamento;
    public String observacoesDono;
    public LocalDateTime dataResposta;

    public static OrcamentoResponse from(Orcamento o) {
        OrcamentoResponse r = new OrcamentoResponse();
        r.id = o.id;
        r.nomeCliente = o.nomeCliente;
        r.numeroCliente = o.numeroCliente;
        r.tipoServico = o.tipoServico;
        r.observacoes = o.observacoes;
        r.status = o.status;
        r.dataSolicitacao = o.dataSolicitacao;
        r.valorOrcamento = o.valorOrcamento;
        r.observacoesDono = o.observacoesDono;
        r.dataResposta = o.dataResposta;
        return r;
    }
}
