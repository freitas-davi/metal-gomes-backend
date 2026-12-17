package com.metalgomes.service;

import com.metalgomes.dto.OrcamentoResponse;
import com.metalgomes.dto.RespostaRequest;
import com.metalgomes.dto.SolicitacaoRequest;
import com.metalgomes.model.Orcamento;
import com.metalgomes.model.OrcamentoStatus;
import com.metalgomes.model.TelefoneUtils;
import io.quarkus.panache.common.Sort;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;

import java.time.LocalDateTime;
import java.util.List;

@ApplicationScoped
public class OrcamentoService {

    private final NotificationService notificationService;

    public OrcamentoService(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @Transactional
    public OrcamentoResponse criar(SolicitacaoRequest request) {
        Orcamento orcamento = new Orcamento();
        orcamento.nomeCliente = request.nomeCliente;
        orcamento.numeroCliente = TelefoneUtils.normalizar(request.numeroCliente);
        orcamento.tipoServico = request.tipoServico;
        orcamento.comprimento = request.comprimento;
        orcamento.observacoes = request.observacoes;
        orcamento.persist();

        notificationService.notificarDonoPorEmail(orcamento);
        notificationService.notificarDonoPorWhatsApp(orcamento);

        return OrcamentoResponse.from(orcamento);
    }

    @Transactional
    public OrcamentoResponse responder(String id, RespostaRequest request) {
        Orcamento orcamento = buscarOuLancar(id);
        orcamento.valorOrcamento = request.valorOrcamento;
        orcamento.observacoesDono = request.observacoesDono;
        orcamento.status = OrcamentoStatus.RESPONDIDO;
        orcamento.dataResposta = LocalDateTime.now();

        notificationService.notificarClientePorWhatsApp(orcamento);

        return OrcamentoResponse.from(orcamento);
    }

    public OrcamentoResponse buscarPorId(String id) {
        return OrcamentoResponse.from(buscarOuLancar(id));
    }

    public List<OrcamentoResponse> listar(OrcamentoStatus status) {
        List<Orcamento> lista = status != null
                ? Orcamento.findByStatus(status)
                : Orcamento.listAll(Sort.descending("dataSolicitacao"));

        return lista.stream().map(OrcamentoResponse::from).toList();
    }

    private Orcamento buscarOuLancar(String id) {
        Orcamento orcamento = Orcamento.findById(id);
        if (orcamento == null) {
            throw new NotFoundException("Orçamento não encontrado: " + id);
        }
        return orcamento;
    }
}
