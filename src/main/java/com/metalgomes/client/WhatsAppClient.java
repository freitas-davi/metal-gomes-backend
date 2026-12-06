package com.metalgomes.client;

import com.metalgomes.dto.WhatsAppMessageRequest;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.annotation.ClientHeaderParam;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@RegisterRestClient(configKey = "whatsapp-api")
@Path("/message/sendText/{instanceName}")
@ClientHeaderParam(name = "apikey", value = "${whatsapp.apikey}")
public interface WhatsAppClient {

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    void sendText(
            @PathParam("instanceName") String instanceName,
            WhatsAppMessageRequest request
    );
}
