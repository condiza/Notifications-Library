package com.jefferson.notifications.providers;

import com.jefferson.notifications.core.NotificationRequest;
import com.jefferson.notifications.core.NotificationResponse;

//emula el envío de correos electrónicos utilizando SendGrid
public class MockSendGridProvider implements Provider {
    private final String apiKey;

    // crea un nueva instancia del proveedor simulado de SendGrid
    public MockSendGridProvider(String apiKey) {
        this.apiKey = apiKey;
    }

    // emula el envio de un correo electronico con un leve retraso
    @Override
    public NotificationResponse dispatch(NotificationRequest request) {
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("[SendGrid MOCK] Usando API Key: " + apiKey.substring(0, 4) + "****");
        System.out.println("[SendGrid MOCK] Enviando email a: " + request.getRecipient());
        System.out.println("[SendGrid MOCK] Asunto: " + request.getTitle());

        return new NotificationResponse(
                true,
                "Email enviado exitosamente vía SendGrid (Mock)",
                "sg-trans-" + System.currentTimeMillis()
        );
    }
}