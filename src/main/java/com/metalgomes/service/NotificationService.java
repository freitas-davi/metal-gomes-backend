package com.metalgomes.service;

import com.metalgomes.client.WhatsAppClient;
import com.metalgomes.dto.WhatsAppMessageRequest;
import com.metalgomes.model.Orcamento;
import io.quarkus.mailer.Mail;
import io.quarkus.mailer.Mailer;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.jboss.logging.Logger;

@ApplicationScoped
public class NotificationService {

    private static final Logger LOG = Logger.getLogger(NotificationService.class);

    @ConfigProperty(name = "whatsapp.instance")
    String whatsAppInstance;

    @ConfigProperty(name = "admin.email")
    String adminEmail;

    @ConfigProperty(name = "admin.whatsapp")
    String adminWhatsApp;

    private final Mailer mailer;
    private final WhatsAppClient whatsAppClient;

    public NotificationService(Mailer mailer,
                               @RestClient WhatsAppClient whatsAppClient
    ) {
        this.mailer = mailer;
        this.whatsAppClient = whatsAppClient;
    }

    public void notificarDonoPorEmail(Orcamento o) {
        try {
            String corpo = String.format("""
                    Novo pedido de orçamento recebido!

                    Cliente: %s
                    Contato: %s
                    Serviço: %s
                    Comprimento: %s
                    Observações: %s

                    Acesse o painel admin para responder.
                    """,
                    o.nomeCliente,
                    o.numeroCliente,
                    o.tipoServico,
                    o.comprimento,
                    o.observacoes != null
                            ? o.observacoes
                            : "Nenhuma"
            );
            mailer.send(Mail.withText(adminEmail, "Novo Orçamento - " + o.tipoServico, corpo));
        } catch (Exception e) {
            LOG.errorf("Falha ao enviar email ao dono [orcamento=%s]: %s", o.id, e.getMessage());
        }
    }

    public void notificarDonoPorWhatsApp(Orcamento o) {
        try {
            String mensagem = String.format("""
                    🔧 *Novo Orçamento - Metal Gomes*

                    👤 Cliente: %s
                    📱 Contato: %s
                    🛠️ Serviço: %s
                    📏 Comprimento: %s
                    📝 Obs: %s

                    Acesse o painel para responder.
                    """,
                    o.nomeCliente,
                    o.numeroCliente,
                    o.tipoServico,
                    o.comprimento,
                    o.observacoes != null
                            ? o.observacoes
                            : "—"
            );
            whatsAppClient.sendText(whatsAppInstance, new WhatsAppMessageRequest(adminWhatsApp, mensagem));
        } catch (Exception e) {
            LOG.errorf("Falha ao enviar WhatsApp ao dono [orcamento=%s]: %s", o.id, e.getMessage());
        }
    }

    public void notificarClientePorWhatsApp(Orcamento o) {
        try {
            String mensagem = String.format("""
                    Olá, *%s*! 👋

                    Seu orçamento da *Metal Gomes Serralheria* está pronto!

                    🛠️ Serviço: %s
                    💰 Valor: R$ %.2f
                    %s

                    Entre em contato para confirmar. Aguardamos você!
                    """,
                    o.nomeCliente, o.tipoServico, o.valorOrcamento,
                    o.observacoesDono != null ? "📝 " + o.observacoesDono : "");

            whatsAppClient.sendText(whatsAppInstance, new WhatsAppMessageRequest(o.numeroCliente, mensagem));
        } catch (Exception e) {
            LOG.errorf("Falha ao enviar WhatsApp ao cliente [orcamento=%s]: %s", o.id, e.getMessage());
        }
    }
}
